/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tool;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Scanner;

/**
 *
 * @author dat
 */
public class Inputter {

    private Scanner ndl;

    public Inputter() {
        this.ndl = new Scanner(System.in);
    }

    /**
     * hàm dùng để nhập String và xuất ra câu thông báo
     * @param mess
     * @return 
     */
    private String inputString(String mess) {
        System.out.print(mess);
        return this.ndl.nextLine();
    }

    /**
     * phương thức xác định tính validate của thông tin nhập vào nhờ String pattern
     * @param mess thông báo cho người dùng cần nhập gì
     * @param pattern mẫu chuỗi dùng để xác định tính validation
     * @return chuỗi nếu nhập đúng yêu cầu
     */
    public String inputAndLoop(String mess, String pattern) {
        String kq = "";
        boolean loop = true;
        do {
            kq = inputString(mess);
            loop = !Acceptable.isValid(kq, pattern);
            if (loop) {
                System.out.println("Data is invalid! Re enter ...");
            }
        } while (loop);
        return kq.trim();
    }

    /**
     * phương thức validate thông tin nhập vào và cập nhật thông tin 
     * nếu input blank thì giữ lại dữ liệu cũ
     * @param mess câu thông báo yêu cầu nhập liệu
     * @param pattern mẫu chuỗi dùng để xác định tính validation
     * @param oldData thông tin đã nhập trước đó
     * @return trả về thông tin cũ nếu input blank trả về thông tin mới nếu input hợp lệ
     */
    public String inputAndLoop(String mess, String pattern, String oldData) {
        String kq = "";
        boolean loop;
        do {
            kq = inputString(mess);
            if (kq.isEmpty()) {
                return oldData;
            }
            loop = !Acceptable.isValid(kq, pattern);
            if (loop) {
                System.out.println("Data is invalid! Please re-enter ....");
            }
        } while (loop);
        return kq.trim();
    }

    /**
     * hàm dùng để nhập ngày tháng dưới format dd/MM/yyyy
     * @param mess thông báo cho người dùng cần nhập thông tin gì
     * @return trả về date được định dạng dd/MM/yyyy
     */
    public Date inputDate(String mess, String pattern) {
        Date kq = null;
        SimpleDateFormat spf = new SimpleDateFormat(pattern);
        do {
            String temp = inputString(mess);
            try {
                spf.setLenient(false);
                kq = spf.parse(temp);
            } catch (ParseException e) {
                System.out.println("Date is invalid! Please input Date in format\""+pattern+"\"");
            }
        } while (kq == null);
        return kq;
    }

    /**
     * hàm cập nhật date trả về date mới nếu input hợp lệ trả về oldDate nếu input blank
     * @param mess thông báo cho người dùng cần nhập gì
     * @param oldDate Date cũ đã nhập trước đó
     * @return trả về date mới đã validate hoặc oldDate đã được nhập trước đó
     */
    public Date inputDate(String mess, Date oldDate) {
        Date kq = null;
        SimpleDateFormat spf = new SimpleDateFormat("dd/MM/yyyy");
        do {
            String temp = inputString(mess);
            if (temp.isEmpty()) {
                return oldDate;
            }
            try {
                spf.setLenient(false);
                kq = spf.parse(temp);
            } catch (ParseException e) {
                System.out.println("Date is invalid! Please input Date in format\"dd/MM/yyyy\"");
            }
        } while (kq == null);
        return kq;
    }

    /**
     * hàm này dùng để tách Tên khỏi họ và tên
     * @param hoten chuỗi chứa cà họ và tên
     * @return trả về chuỗi chỉ chứa họ
     */
    public String layTen(String hoten) {
        if (hoten == null || hoten.trim().isEmpty()) {
            return "";
        }
        String[] a = hoten.split("\\s+");
        String ten = a[a.length - 1];
        return ten;
    }

    /**
     * hàm tách Họ ra khỏi họ và tên
     * @param hoten chuỗi chứa cả họ và tên
     * @return trả về Họ đã được tách
     */
    public String layHo(String hoten) {
        if (hoten == null || hoten.trim().isEmpty()) {
            return "";
        }
        String[] a = hoten.split("\\s+");
        if (a.length < 2) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < a.length - 1; i++) {
            sb.append(a[i]);
            sb.append(" ");
        }
        return sb.toString();
    }

    /**
     * hàm này dùng để cộng 1 số int vào date
     * @param date date cần cộng
     * @param add số lượng ngày cần cộng
     * @return trả về date đã được cộng
     */
    public Date addDate(Date date, int add) {
        Calendar cal = Calendar.getInstance(); // tạo 1 calendar để xử lí ngày tháng
        cal.setTime(date); // set cho thời gian mặc định trong calendar thành startDate
        cal.add(Calendar.DATE, add); // dùng calendar đề cộng thêm số ngày 
        return cal.getTime(); // lấy ra ngày tháng đang được chứa trong cal
    }

    /**
     * hàm này dùng để lấy ra Male Female hoặc Other từ input người dùng
     * @param gender input của người dùng
     * @return Female, Male hoặc Other 
     */
    public String gender(String gender) {
        if (gender.trim().equalsIgnoreCase("f") || gender.trim().equalsIgnoreCase("female")) {
            return "Female";
        } else if (gender.trim().equalsIgnoreCase("m") || gender.trim().equalsIgnoreCase("male")) {
            return "Male";
        } else {
            return "Other";
        }
    }
    
    /**
     * hàm này dùng để cộng thêm 1 vào tháng
     * @param date date cần cộng
     * @return date đã dược cộng 1 tháng
     */
    public Date addMonth(Date date) {
        Calendar cal = Calendar.getInstance(); // tạo 1 calendar để xử lí ngày tháng
        cal.setTime(date); // set cho thời gian mặc định trong calendar thành ngày bắt đầu
        cal.add(Calendar.MONTH, 1); // dùng calendar đề cộng thêm số ngày 
        return cal.getTime(); // lấy ra Date đang được chứa trong cal
    }
}
