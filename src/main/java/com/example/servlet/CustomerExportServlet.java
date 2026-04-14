package com.example.servlet;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.Normalizer;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import dao.CustomerDAO;
import model.Customer;

@WebServlet("/khach-hang/export")
public class CustomerExportServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final DateTimeFormatter FILE_TIME_FORMAT =
            DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");
    private static final int PDF_ROWS_PER_PAGE = 8;
    private static final DecimalFormat HOURS_FORMAT =
        new DecimalFormat("0.##", DecimalFormatSymbols.getInstance(Locale.US));
    private static final DecimalFormat MONEY_FORMAT =
        new DecimalFormat("#,##0", DecimalFormatSymbols.getInstance(Locale.US));

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("username") == null) {
            response.sendRedirect(request.getContextPath() + "/dangnhap.jsp");
            return;
        }

        if (!Boolean.TRUE.equals(session.getAttribute("canManageCustomers"))) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN,
                    "Ban khong co quyen xuat danh sach khach hang.");
            return;
        }

        request.setCharacterEncoding("UTF-8");

        String keyword = request.getParameter("keyword");
        String format = normalizeFormat(request.getParameter("format"));
        List<Customer> customers = CustomerDAO.getCustomers(keyword);

        switch (format) {
            case "csv":
                exportCsv(response, customers);
                break;
            case "pdf":
                exportPdf(response, customers, keyword);
                break;
            case "xlsx":
            default:
                exportXlsx(response, customers);
                break;
        }
    }

    private void exportXlsx(HttpServletResponse response, List<Customer> customers) throws IOException {
        String fileName = "danh_sach_khach_hang_" + LocalDateTime.now().format(FILE_TIME_FORMAT) + ".xlsx";
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setHeader("Content-Disposition", "attachment; filename=\"" + fileName + "\"");

        try (XSSFWorkbook workbook = new XSSFWorkbook();
             OutputStream outputStream = response.getOutputStream()) {
            Sheet sheet = workbook.createSheet("Danh sach khach hang");

            CellStyle headerStyle = workbook.createCellStyle();
            org.apache.poi.ss.usermodel.Font headerFont = workbook.createFont();
            headerFont.setBold(true);
            headerStyle.setFont(headerFont);

            Row headerRow = sheet.createRow(0);
            String[] headers = {
                "Ma khach hang",
                "Ten khach hang",
                "So dien thoai",
                "Email",
                "So gio choi",
                "So du",
                "Loai khach hang"
            };

            for (int i = 0; i < headers.length; i++) {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(headers[i]);
                cell.setCellStyle(headerStyle);
            }

            int rowIndex = 1;
            for (Customer customer : customers) {
                Row row = sheet.createRow(rowIndex++);
                row.createCell(0).setCellValue(safe(customer.getMaKhachHang()));
                row.createCell(1).setCellValue(safe(customer.getTenKhachHang()));
                row.createCell(2).setCellValue(safe(customer.getSdt()));
                row.createCell(3).setCellValue(safe(customer.getEmail()));
                row.createCell(4).setCellValue(customer.getSoGioChoi());
                row.createCell(5).setCellValue(customer.getSoDu());
                row.createCell(6).setCellValue(safe(customer.getTenLoaiKhachHang()));
            }

            for (int i = 0; i < headers.length; i++) {
                sheet.autoSizeColumn(i);
            }

            workbook.write(outputStream);
            outputStream.flush();
        }
    }

    private void exportCsv(HttpServletResponse response, List<Customer> customers) throws IOException {
        String fileName = "danh_sach_khach_hang_" + LocalDateTime.now().format(FILE_TIME_FORMAT) + ".csv";
        response.setCharacterEncoding("UTF-8");
        response.setContentType("text/csv;charset=UTF-8");
        response.setHeader("Content-Disposition", "attachment; filename=\"" + fileName + "\"");

        StringBuilder csv = new StringBuilder();
        csv.append("Ma khach hang,Ten khach hang,So dien thoai,Email,So gio choi,So du,Loai khach hang\n");

        for (Customer customer : customers) {
            csv.append(csvCell(customer.getMaKhachHang())).append(',')
               .append(csvCell(customer.getTenKhachHang())).append(',')
               .append(csvCell(customer.getSdt())).append(',')
               .append(csvCell(customer.getEmail())).append(',')
               .append(csvCell(HOURS_FORMAT.format(customer.getSoGioChoi()))).append(',')
               .append(csvCell(MONEY_FORMAT.format(customer.getSoDu()))).append(',')
               .append(csvCell(customer.getTenLoaiKhachHang()))
               .append('\n');
        }

        try (OutputStream outputStream = response.getOutputStream()) {
            outputStream.write(0xEF);
            outputStream.write(0xBB);
            outputStream.write(0xBF);
            outputStream.write(csv.toString().getBytes(StandardCharsets.UTF_8));
            outputStream.flush();
        }
    }

    private void exportPdf(HttpServletResponse response, List<Customer> customers, String keyword) throws IOException {
        String fileName = "danh_sach_khach_hang_" + LocalDateTime.now().format(FILE_TIME_FORMAT) + ".pdf";
        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition", "attachment; filename=\"" + fileName + "\"");

        byte[] pdfBytes = buildReportPdf(customers, keyword);
        try (OutputStream outputStream = response.getOutputStream()) {
            outputStream.write(pdfBytes);
            outputStream.flush();
        }
    }

    private byte[] buildReportPdf(List<Customer> customers, String keyword) throws IOException {
        final int pageWidth = 842;
        final int pageHeight = 595;
        final int renderScale = 2;
        final int imageWidth = pageWidth * renderScale;
        final int imageHeight = pageHeight * renderScale;
        List<BufferedImage> pages = new ArrayList<>();
        int totalCustomers = customers.size();
        int vipCustomers = 0;
        for (Customer customer : customers) {
            if (isMemberCustomer(customer.getTenLoaiKhachHang())) {
                vipCustomers++;
            }
        }

        int pageCount = Math.max(1, (customers.size() + PDF_ROWS_PER_PAGE - 1) / PDF_ROWS_PER_PAGE);
        for (int pageIndex = 0; pageIndex < pageCount; pageIndex++) {
            int start = pageIndex * PDF_ROWS_PER_PAGE;
            int end = Math.min(customers.size(), start + PDF_ROWS_PER_PAGE);
            List<Customer> pageCustomers = customers.subList(start, end);
            pages.add(renderReportPage(pageCustomers, pageIndex + 1, pageCount, totalCustomers, vipCustomers, keyword, imageWidth, imageHeight));
        }

        return buildPdfFromImages(pages, pageWidth, pageHeight);
    }

    private BufferedImage renderReportPage(List<Customer> pageCustomers, int pageNumber, int pageCount,
            int totalCustomers, int vipCustomers, String keyword,
            int imageWidth, int imageHeight) {
        BufferedImage image = new BufferedImage(imageWidth, imageHeight, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = image.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g.setColor(Color.WHITE);
        g.fillRect(0, 0, imageWidth, imageHeight);

        int scale = 2;
        int margin = 28 * scale;
        int innerWidth = imageWidth - margin * 2;

        Color navy = new Color(18, 26, 38);
        Color orange = new Color(255, 106, 61);
        Color blue = new Color(45, 140, 255);
        Color textMain = new Color(17, 24, 39);
        Color textSoft = new Color(100, 116, 139);
        Color border = new Color(216, 225, 235);
        Color rowAlt = new Color(247, 250, 252);
        Color rowPlain = new Color(236, 242, 248);

        // Top banner (light style, centered content).
        g.setColor(new Color(245, 248, 252));
        g.fillRoundRect(margin, margin, innerWidth, 104 * scale / 2, 18 * scale, 18 * scale);
        g.setColor(border);
        g.drawRoundRect(margin, margin, innerWidth, 104 * scale / 2, 18 * scale, 18 * scale);

        g.setColor(navy);
        g.setFont(new Font("SansSerif", Font.BOLD, 40 * scale / 2));
        String title = "BAO CAO DANH SACH KHACH HANG";
        g.drawString(title, margin + (innerWidth - textWidth(g, title)) / 2, margin + 44 * scale / 2);

        g.setColor(textSoft);
        g.setFont(new Font("SansSerif", Font.PLAIN, 13 * scale / 2));
        String exportTime = "Ngay xuat: " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
        g.drawString(exportTime, margin + (innerWidth - textWidth(g, exportTime)) / 2, margin + 92 * scale / 2);
        // Summary cards (2 cards, removed total balance).
        int cardsTop = margin + 148 * scale / 2;
        int cardGap = 12 * scale / 2;
        int cardWidth = (innerWidth - cardGap) / 2;
        int cardHeight = 90 * scale / 2;
        drawSummaryCard(g, margin, cardsTop, cardWidth, cardHeight, orange, "Tong khach hang", String.valueOf(totalCustomers));
        drawSummaryCard(g, margin + cardWidth + cardGap, cardsTop, cardWidth, cardHeight, blue, "Khach thanh vien", String.valueOf(vipCustomers));

        // Table area.
        int tableTop = cardsTop + cardHeight + 20 * scale / 2;
        int headerHeight = 46 * scale / 2;
        int rowHeight = 52 * scale / 2;
        int[] widths = {70, 190, 300, 210, 360, 180, 262};
        String[] headers = {"#", "Ma KH", "Ten khach hang", "So dien thoai", "Email", "So du", "Loai KH"};

        g.setColor(navy);
        g.fillRect(margin, tableTop, innerWidth, headerHeight);
        g.setColor(border);
        g.drawRect(margin, tableTop, innerWidth, headerHeight + pageCustomers.size() * rowHeight);

        int x = margin;
        g.setFont(new Font("SansSerif", Font.BOLD, 18 * scale / 2));
        for (int i = 0; i < headers.length; i++) {
            g.setColor(Color.WHITE);
            g.drawString(headers[i], x + 12 * scale / 2, tableTop + 30 * scale / 2);
            if (i < headers.length - 1) {
                g.setColor(new Color(51, 65, 85));
                g.drawLine(x + widths[i], tableTop, x + widths[i], tableTop + headerHeight + pageCustomers.size() * rowHeight);
            }
            x += widths[i];
        }

        int rowY = tableTop + headerHeight;
        g.setFont(new Font("SansSerif", Font.PLAIN, 16 * scale / 2));
        for (int i = 0; i < pageCustomers.size(); i++) {
            Customer customer = pageCustomers.get(i);
            Color rowColor = (i % 2 == 0) ? rowAlt : rowPlain;
            g.setColor(rowColor);
            g.fillRect(margin, rowY, innerWidth, rowHeight);
            g.setColor(border);
            g.drawLine(margin, rowY + rowHeight, margin + innerWidth, rowY + rowHeight);

            x = margin;
            String[] values = {
                String.valueOf((pageNumber - 1) * PDF_ROWS_PER_PAGE + i + 1),
                safe(customer.getMaKhachHang()),
                safe(customer.getTenKhachHang()),
                safe(customer.getSdt()),
                emptyLabel(customer.getEmail(), "Chua cap nhat"),
                MONEY_FORMAT.format(customer.getSoDu()) + " VND",
                emptyLabel(customer.getTenLoaiKhachHang(), "Chua phan loai")
            };

            for (int col = 0; col < values.length; col++) {
                g.setColor(textMain);
                drawClippedString(g, values[col], x + 12 * scale / 2, rowY + 34 * scale / 2, widths[col] - 24 * scale / 2);
                x += widths[col];
                if (col < values.length - 1) {
                    g.setColor(border);
                    g.drawLine(x, rowY, x, rowY + rowHeight);
                }
            }

            rowY += rowHeight;
        }

        // Footer.
        int footerY = imageHeight - margin - 36 * scale / 2;
        g.setColor(textSoft);
        g.setFont(new Font("SansSerif", Font.PLAIN, 11 * scale / 2));
        g.drawString("BCCK JavanC NetGamer - Bao cao noi bo", margin, footerY);
        String footerRight = "Trang " + pageNumber + "/" + pageCount;
        g.drawString(footerRight, imageWidth - margin - textWidth(g, footerRight), footerY);

        g.setColor(new Color(148, 163, 184));
        g.drawLine(margin, imageHeight - margin - 28 * scale / 2, imageWidth - margin, imageHeight - margin - 28 * scale / 2);

        g.dispose();
        return image;
    }

    private void drawSummaryCard(Graphics2D g, int x, int y, int width, int height, Color accent, String label, String value) {
        Color cardBg = Color.WHITE;
        Color cardBorder = new Color(217, 225, 235);
        g.setColor(cardBg);
        g.fillRoundRect(x, y, width, height, 16, 16);
        g.setColor(cardBorder);
        g.drawRoundRect(x, y, width, height, 16, 16);
        g.setColor(accent);
        g.fillRoundRect(x, y, 8, height, 8, 8);

        g.setColor(new Color(100, 116, 139));
        g.setFont(new Font("SansSerif", Font.PLAIN, 15));
        g.drawString(label, x + 18, y + 32);

        g.setColor(new Color(15, 23, 42));
        g.setFont(new Font("SansSerif", Font.BOLD, value.length() > 14 ? 24 : 34));
        g.drawString(value, x + 18, y + 80);
    }

    private int textWidth(Graphics2D g, String value) {
        FontMetrics metrics = g.getFontMetrics();
        return metrics.stringWidth(value);
    }

    private void drawClippedString(Graphics2D g, String value, int x, int y, int maxWidth) {
        String text = safe(value);
        FontMetrics metrics = g.getFontMetrics();
        while (metrics.stringWidth(text) > maxWidth && text.length() > 1) {
            text = text.substring(0, text.length() - 1);
        }
        if (!text.equals(value) && text.length() > 1) {
            while (metrics.stringWidth(text + "...") > maxWidth && text.length() > 1) {
                text = text.substring(0, text.length() - 1);
            }
            text = text + "...";
        }
        g.drawString(text, x, y);
    }

    private byte[] buildPdfFromImages(List<BufferedImage> pageImages, int pageWidth, int pageHeight) throws IOException {
        List<PdfObject> objects = new ArrayList<>();
        List<Integer> pageObjectNumbers = new ArrayList<>();
        int nextObjectNumber = 3;

        for (int i = 0; i < pageImages.size(); i++) {
            pageObjectNumbers.add(nextObjectNumber + 2);
            nextObjectNumber += 3;
        }

        objects.add(PdfObject.text(1, "<< /Type /Catalog /Pages 2 0 R >>"));

        StringBuilder pagesBody = new StringBuilder();
        pagesBody.append("<< /Type /Pages /Count ").append(pageImages.size()).append(" /Kids [");
        for (Integer pageObjectNumber : pageObjectNumbers) {
            pagesBody.append(pageObjectNumber).append(" 0 R ");
        }
        pagesBody.append("] >>");
        objects.add(PdfObject.text(2, pagesBody.toString()));

        for (int i = 0; i < pageImages.size(); i++) {
            int imageObjectNumber = 3 + (i * 3);
            int contentObjectNumber = imageObjectNumber + 1;
            int pageObjectNumber = imageObjectNumber + 2;
            String imageAlias = "Im" + (i + 1);

            byte[] jpegBytes = toJpegBytes(pageImages.get(i));
            String imageHeader = "<< /Type /XObject /Subtype /Image /Width " + pageImages.get(i).getWidth()
                    + " /Height " + pageImages.get(i).getHeight()
                    + " /ColorSpace /DeviceRGB /BitsPerComponent 8 /Filter /DCTDecode /Length " + jpegBytes.length + " >>";
            objects.add(PdfObject.stream(imageObjectNumber, imageHeader, jpegBytes, "\nendstream"));

            String contentStream = "q\n" + pageWidth + " 0 0 " + pageHeight + " 0 0 cm\n/" + imageAlias + " Do\nQ\n";
            objects.add(PdfObject.text(contentObjectNumber, "<< /Length " + contentStream.getBytes(StandardCharsets.US_ASCII).length + " >>\nstream\n" + contentStream + "endstream"));

            String pageBody = "<< /Type /Page /Parent 2 0 R /MediaBox [0 0 " + pageWidth + " " + pageHeight + "] "
                    + "/Resources << /XObject << /" + imageAlias + " " + imageObjectNumber + " 0 R >> >> "
                    + "/Contents " + contentObjectNumber + " 0 R >>";
            objects.add(PdfObject.text(pageObjectNumber, pageBody));
        }

        objects.sort((left, right) -> Integer.compare(left.number, right.number));

        ByteArrayOutputStream pdf = new ByteArrayOutputStream();
        List<Integer> offsets = new ArrayList<>();
        pdf.write("%PDF-1.4\n".getBytes(StandardCharsets.US_ASCII));

        for (PdfObject object : objects) {
            offsets.add(pdf.size());
            pdf.write((object.number + " 0 obj\n").getBytes(StandardCharsets.US_ASCII));
            pdf.write(object.prefix);
            if (object.binary != null) {
                pdf.write(object.binary);
            }
            pdf.write(object.suffix);
            pdf.write("\nendobj\n".getBytes(StandardCharsets.US_ASCII));
        }

        int xrefStart = pdf.size();
        pdf.write(("xref\n0 " + (objects.size() + 1) + "\n").getBytes(StandardCharsets.US_ASCII));
        pdf.write("0000000000 65535 f \n".getBytes(StandardCharsets.US_ASCII));
        for (Integer offset : offsets) {
            pdf.write(String.format(Locale.US, "%010d 00000 n \n", offset).getBytes(StandardCharsets.US_ASCII));
        }
        pdf.write(("trailer\n<< /Size " + (objects.size() + 1) + " /Root 1 0 R >>\nstartxref\n" + xrefStart + "\n%%EOF")
                .getBytes(StandardCharsets.US_ASCII));

        return pdf.toByteArray();
    }

    private byte[] toJpegBytes(BufferedImage image) throws IOException {
        try (ByteArrayOutputStream output = new ByteArrayOutputStream()) {
            javax.imageio.ImageIO.write(image, "jpg", output);
            return output.toByteArray();
        }
    }

    private static class PdfObject {
        final int number;
        final byte[] prefix;
        final byte[] binary;
        final byte[] suffix;

        private PdfObject(int number, byte[] prefix, byte[] binary, byte[] suffix) {
            this.number = number;
            this.prefix = prefix;
            this.binary = binary;
            this.suffix = suffix;
        }

        static PdfObject text(int number, String body) {
            return new PdfObject(number, body.getBytes(StandardCharsets.US_ASCII), null, new byte[0]);
        }

        static PdfObject stream(int number, String header, byte[] binary, String suffix) {
            return new PdfObject(number, (header + "\nstream\n").getBytes(StandardCharsets.US_ASCII), binary, suffix.getBytes(StandardCharsets.US_ASCII));
        }
    }

    private String csvCell(String value) {
        String normalized = safe(value).replace('"', '\'');
        return '"' + normalized + '"';
    }

    private String emptyLabel(String value, String defaultValue) {
        return safe(value).isEmpty() ? defaultValue : value;
    }

    private String normalizeFormat(String format) {
        if (format == null) {
            return "xlsx";
        }
        String normalized = format.trim().toLowerCase(Locale.ROOT);
        if ("csv".equals(normalized) || "pdf".equals(normalized)) {
            return normalized;
        }
        return "xlsx";
    }

    private boolean isMemberCustomer(String customerType) {
        if (customerType == null) {
            return false;
        }

        String normalized = Normalizer.normalize(customerType, Normalizer.Form.NFD)
                .replaceAll("\\p{M}+", "")
                .toLowerCase(Locale.ROOT)
                .trim();

        return normalized.contains("vip")
                || normalized.contains("thanh vien")
                || normalized.contains("member");
    }

    private String safe(String value) {
        return value == null ? "" : value;
    }
}
