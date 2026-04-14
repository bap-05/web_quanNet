package nhom.bll;

import java.sql.SQLException;
import java.util.Date;
import java.util.List;

import nhom.dal.InvoiceDal;
import nhom.dal.impl.InvoiceDalImpl;
import model.Invoice;

public class InvoiceBll {
    private InvoiceDal invoiceDal;

    public InvoiceBll() {
        invoiceDal = new InvoiceDalImpl();
    }

    public List<Invoice> getInvoices(Date startDate, Date endDate, String customerName) throws SQLException {
        // Có thể thêm logic kiểm tra dữ liệu hoặc xử lý nghiệp vụ tại đây trước khi gọi DAL
        return invoiceDal.getInvoices(startDate, endDate, customerName);
    }
    
    // Có thể thêm các phương thức BLL khác nếu cần
} 