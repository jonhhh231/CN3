/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package business;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import model.Customer;
import tool.Acceptable;
import tool.Inputter;

/**
 *
 * @author dat
 */
public class Customers extends ArrayList<Customer>
        implements Workable<Customer> {

    private String pathFile;
    private boolean isSaved;
    Inputter ip = new Inputter();

    public Customers() {
        super();
        this.pathFile = "./customers.dat";
        this.isSaved = true;
        readFromFile();
    }

    public boolean isSaved() {
        return isSaved;
    }

    /**
     * Trước khi thêm vào mảng phải check xem có bị trùng hay không Contain(x)
     * dùng hàm equals được khai báo ở class Cutomer để kiểm tra ID nhập vào và
     * phone gán trạng thái là chưa lưu vào file
     *
     * @param x customer muốn add
     */
    @Override
    public void addNew(Customer x) {
        if (this.contains(x)) {
            System.out.println("Customer ID or phone number is exist in system!");
            return;
        }
        this.add(x);
        this.isSaved = false;
        System.out.println("Add customer successfully!");
    }

    /**
     * Update các field của customer nếu không nhập gì sẽ giữ lại dữ liệu cũ và
     * đánh dấu là file chưa được lưu vào file
     *
     * @param x customer muốn update
     */
    @Override
    public void update(Customer x) {
        if (x == null) {
            System.out.println("Customer donot exist");
        } else {
            x.setName(ip.inputAndLoop("Input name at least 2 character and max is digit", Acceptable.NAME_VALID, x.getName()));
            x.setPhone(ip.inputAndLoop("Input Phone number exactly 10 digits", Acceptable.PHONE_VALID, x.getPhone()));
            x.setEmail(ip.inputAndLoop("Input email ", Acceptable.EMAIL_VALID, x.getEmail()));
            System.out.println("Update customer successfully");
        }
    }

    /**
     * tìm theo địa chỉ ID trả về đối tượng tìm được nếu không tìm được trả về
     * null
     *
     * @param id id muốn tìm
     * @return null, Customer
     */
    @Override
    public Customer searchById(String id) {
        for (Customer thi : this) {
            if(thi.getId().equalsIgnoreCase(id)){
                return thi;
            }
        }
        return null;
    }

    /**
     * Tìm theo tên đúng thì thêm vào mảng
     *
     * @param name name muốn tìm
     * @return List<customer>
     */
    public List<Customer> filterByName(String name) {
        List<Customer> r = new ArrayList<>();
        Inputter ip = new Inputter();
        String Ten = "";
        for (Customer cus : this) {
            Ten = ip.layTuCuoi(cus.getName()).toLowerCase();
            if (Ten.contains(name)) {
                r.add(cus);
            }
        }
        return r;
    }

    /**
     * In ra màng hình toàn bộ mảng
     *
     * @param list list muốn in ra màng hình
     */
    @Override
    public void showAll(ArrayList<Customer> list) {
        if (this.isEmpty()) {
            System.out.println("Customer list is empty.");
            return;
        }
        for (Customer c : list) {
            System.out.println(c); // sẽ gọi c.toString()
        }
    }

    /**
     * dùng FileInputStream để đọc file ghi dữ liệu là dạng nhị phân phải clear
     * mảng trước khi đọc dữ liệu tránh lỗi gán trạng thái cho biết là customers
     * là đã lưu vào file
     */
    public void readFromFile() {
        File file = new File(pathFile);
        if (!file.exists()) {
            System.out.println("Cannot find the file : \"customers.dat\"");
            return;
        }
        try (FileInputStream fis = new FileInputStream(file); ObjectInputStream ois = new ObjectInputStream(fis)) {
            this.clear(); // Xoá dữ liệu cũ (nếu có)
            while (fis.available() > 0) {
                Customer customer = (Customer) ois.readObject();
                this.add(customer);
            }
            this.isSaved = true;
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error reading customer data: " + e.getMessage());
        }
    }

    /**
     * dùng FileOutputStream để ghi dữ liệu vào file nhị phân gán trạng thái cho
     * customers là đã lưu vào file
     */
    public void saveToFile() {
        try (FileOutputStream fos = new FileOutputStream(pathFile); ObjectOutputStream oos = new ObjectOutputStream(fos)) {
            for (Customer customer : this) {
                oos.writeObject(customer);
            }
            this.isSaved = true;
            System.out.println("Customer data has been successfully saved to \"customers.dat\".");
        } catch (IOException e) {
            System.err.println("Error saving customer data: " + e.getMessage());
        }
    }

    /**
     * Gọi Inputter từ package tool nhập vào message cho khách hàng biết cần
     * nhập gì kiểm tra tính đúng sai của các field vừa mới nhập tạo customer và
     * gọi addNew check điều kiện thêm vào mảng
     *
     */
    public void inputCustomer() {
        Inputter ip = new Inputter();
        String id = ip.inputAndLoop("Input customer ID (Start with \"C\",\"K\" or \"G\" and follow by 4 digit): ", Acceptable.CUS_ID_VALID);
        if (searchById(id) != null) {
            System.out.println("ID was duplicate");
            return;
        }
        String name = ip.inputAndLoop("Input name (Name contain 2-25 character and not be blank): ", Acceptable.NAME_VALID);
        String phone = ip.inputAndLoop("Input phone (Phone conatain 10 digit and not be blank): ", Acceptable.PHONE_VALID);
        String email = ip.inputAndLoop("Input email(Email is not be blank): ", Acceptable.EMAIL_VALID);
        Customer c = new Customer(id, name, phone, email);
        this.addNew(c);
    }

    /**
     * So sánh tên của customer và sắp xếp theo thứ tự tăng dần Anonymous inner
     * class sort Cấu trúc bao gồm Collection.sort(mảng muốn sắp xếp,new
     * comparator<obj>)
     */
    public void sortByLastName() {
        Inputter ip = new Inputter();
        Collections.sort(this, new Comparator<Customer>() {

            @Override
            public int compare(Customer c1, Customer c2) {
                String lastName1 = ip.layTuCuoi(c1.getName()).toLowerCase();
                String lastName2 = ip.layTuCuoi(c2.getName()).toLowerCase();
                return lastName1.compareTo(lastName2);
            }
        });
    }

}
