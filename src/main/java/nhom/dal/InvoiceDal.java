package nhom.dal;

import java.sql.SQLException;
import java.util.Date;
import java.util.List;
import model.Invoice;

public interface InvoiceDal {
    List<Invoice> getInvoices(Date startDate, Date endDate, String customerName) throws SQLException;
    // Có thể thêm các phương thức khác nếu cần (ví dụ: getInvoiceById, addInvoice, etc.)
} 