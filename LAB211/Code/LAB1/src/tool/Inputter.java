/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tool;

import java.text.ParseException;
import java.text.SimpleDateFormat;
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

    public Inputter(Scanner ndl) {
        this.ndl = ndl;
    }

    /**
     * xuất ra thông báo, hướng dẫn và yêu cầu nhập liệu
     *
     * @param mess thông báo và hướng dẫn
     * @return thông tin đã nhập
     */
    public String inputString(String mess) {
        System.out.print(mess);
        return this.ndl.nextLine();
    }

    /**
     * xuất ra thông báo, hướng dẫn nhập liệu và yêu cầu nhập liệu
     *
     * @param mess thông báo
     * @param pattern Điều kiện kiểm tra dữ liệu
     * @return kết quả đúng với điều kiện
     */
    public String inputAndLoop(String mess, String pattern) {
        boolean loop = true;
        String kq = "";
        do {
            kq = inputString(mess);
            loop = !Acceptable.isValid(kq, pattern);
            if (loop) {
                System.out.println("Data is invalid!. Re-enter ...");
            }
        } while (loop);
        return kq.trim();
    }

    /**
     * nhập giá trị muốn cập nhật nhập lại nếu khộng khớp, Enter blank nếu muốn
     * giữ dữ liệu cũ
     *
     * @param mess thông báo hướng dẫn nhập dữ liệu
     * @param pattern Điều kiện kiểm tra dữ liệu
     * @param oldData dữ liệu đã nhập trước đó
     * @return String kết quả đúng với điều kiện
     */
    public String inputAndLoop(String mess, String pattern, String oldData) {
        String kq;
        do {
            kq = inputString(mess);
            if (kq.isEmpty()) {
                return oldData.trim(); // Giữ nguyên nếu không nhập gì
            }
            if (!Acceptable.isValid(kq, pattern)) {
                System.out.println("Data is invalid! Re-enter ...");
            }
        } while (!Acceptable.isValid(kq, pattern));
        return kq.trim();
    }

    /**
     * Nhập giá trị là giá trị ngày tháng bởi người sử dụng nhập lại nếu không
     * khớp điều kiện
     *
     * @param mess thông báo hướng dẫn nhập dữ liệu
     * @return trả về giá trị ngày tháng nếu hợp lệ Null nếu không hợp lệ hoặc
     * giữ lại dữ liệu cũ
     */
    public Date inputDate(String mess) {
        Date r = null;
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        do {
            String temp = inputString(mess);
            try {
                sdf.setLenient(false);
                r = sdf.parse(temp);
            } catch (ParseException ex) {
                System.out.println("Must be input valid Date in format dd/MM/yyyy ");
            }
        } while (r == null);
        return r;
    }

    /**
     * Nhập giá trị là giá trị ngày tháng muốn cập nhật nhập lại nếu không khớp
     * Enter blank để giữ lại dữ liệu cũ
     *
     * @param mess hướng dẫn nhập liệu
     * @param oldData dữ liệu đã nhập trước đó
     * @return trả về dữ liệu hợp lệ hoặc giữ lại dữ liệu cũ
     */
    public Date inputDate(String mess, Date oldData) {
        Date r = null;
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        do {
            String temp = inputString(mess);
            if (temp.isEmpty()) {
                return oldData;
            }
            try {
                sdf.setLenient(false);
                r = sdf.parse(temp);
            } catch (ParseException ex) {
                System.out.println("Must be input valid Date with format dd/MM/yyyy ");
            }
        } while (r == null);
        return r;
    }

    /**
     * lấy tên trong chuỗi bao gồm tên và họ
     *
     * @param chuoi họ và tên
     * @return tên
     */
    public String layTuCuoi(String chuoi) {
        if (chuoi == null || chuoi.trim().isEmpty()) {
            return "";
        }
        String[] tu = chuoi.trim().split("\\s+"); // Tách theo khoảng trắng
        return tu[tu.length - 1]; // Trả về từ cuối cùng
    }

    /**
     * lấy họ trong chuỗi gồm tên và họ
     *
     * @param chuoi họ và tên
     * @return họ
     */
    public String layHo(String chuoi) {
        if (chuoi == null || chuoi.isEmpty()) {
            return "";
        }
        String[] tu = chuoi.trim().split("\\s+");
        if (tu.length <= 1) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < tu.length - 1; i++) {
            sb.append(tu[i]).append(" ");
        }
        return sb.toString().trim();
    }
}
