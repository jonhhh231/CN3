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
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import model.Order;
import tool.Acceptable;
import tool.Inputter;

/**
 *
 * @author dat
 */
public class Orders extends HashSet<Order> implements Workable<Order> {

    private String pathFile;
    private boolean isSaved;
    private Customers customers;
    private SetMenus setmenus;

    Inputter ip = new Inputter();

    public SetMenus getSetmenus() {
        return setmenus;
    }

    /**
     * readFromFile để khi nào mở chương trình lên thì tự động load thông tin từ
     * file vào program khai báo 2 mảng customers và setmenus là để khi nào nhập
     * ID lấy ID đó tìm thông tin chi tiết
     *
     * @param customers
     * @param setmenus
     */
    public Orders(Customers customers, SetMenus setmenus) {
        this.pathFile = "./orders.dat";
        this.customers = customers;
        this.setmenus = setmenus;
        this.isSaved = true;
        readFromFile();
    }

    public Orders() {
    }

    public boolean isSaved() {
        return isSaved;
    }

    /**
     * hàm này dùng hashcode và equals ở class order để check xem trong mảng có
     * phần tử nào trùng cả 3 field IDcus IDsetmenu và eventDate thì nó là
     * duplicate
     *
     * @param newOrder
     * @return true nếu duplicate false nếu không
     */
    public boolean isDuplicate(Order newOrder) {
        return this.contains(newOrder);
    }

    /**
     * Dùng để update order được truyền vào input blank để giữ nguyên thông tin
     * cũ
     *
     * @param x order muốn update
     */
    @Override
    public void update(Order x) {
        String mID;
        int nTable;
        Date eDate;
        if (x == null) {
            System.out.println("This Order does not exist");
        } else {
            do {
                mID = ip.inputAndLoop("Input SetMenu ID (Enter blank to keep old information): ", Acceptable.MENUID_VALID, x.getMenuId());
            } while (!existSet(mID));
            do {
                nTable = Integer.parseInt(ip.inputAndLoop("Input number of table (Enter blank to keep old information): ", Acceptable.INTERGER_VALID, String.valueOf(x.getNumOfTable())));
            } while (nTable <= 0);
            do {
                eDate = ip.inputDate("Input Date with format dd//MM//yyyy (Enter blank to keep old information): ", x.getEventDate());
            } while (!validDate(eDate));
            if (search(mID, nTable, eDate)) {
                System.out.println("Order is exist");
            } else {
                x.setNumOfTable(nTable);
                x.setMenuId(mID);
                x.setEventDate(eDate);
                System.out.println("Order update successfully");
                this.isSaved = false;
            }
        }
    }

    /**
     * Hàm này dùng để đọc thông tin từ file binary đánh dấu là đã lưu thông tin
     */
    public void readFromFile() {
        File file = new File(pathFile);
        if (!file.exists()) {
            System.out.println("Cannot find the file : " + pathFile);
            return;
        }
        try (FileInputStream fis = new FileInputStream(file); ObjectInputStream ois = new ObjectInputStream(fis)) {
            this.clear();
            while (fis.available() > 0) {
                Order order = (Order) ois.readObject();
                this.add(order);
            }
            this.isSaved = true;
        } catch (Exception e) {

        }
    }

    /**
     * hàm này dùng để lưu thông tin khách hàng vào file đánh dấu là file đã lưu
     */
    public void saveToFile() {
        try (FileOutputStream fos = new FileOutputStream(pathFile); ObjectOutputStream oos = new ObjectOutputStream(fos)) {
            for (Order order : this) {
                oos.writeObject(order);
            }
            this.isSaved = true;
            System.out.println("Customer data has been successfully saved to \"orders.dat\"");
        } catch (IOException e) {
            System.err.println("Error saving order data: " + e.getMessage());
        }
    }

    /**
     * check xem order x có bị trùng lặp hay không không trùng thì add add thành
     * công thì đánh dấu là file chưa lưu
     *
     * @param x muốn add
     */
    @Override
    public void addNew(Order x) {
        if (!this.isDuplicate(x)) {
            this.add(x);
            this.isSaved = false;
        } else {
            System.out.println("Order is duplicate");
        }
    }

    /**
     * show toàn bộ list
     *
     * @param list order muốn xuất
     */
    @Override
    public void showAll(ArrayList<Order> list) {
        for (Order order : list) {
            System.out.println(outputOrder(order));
        }
    }

    /**
     * tìm order với orderCode được nhập vào trả về order nếu tìm thấy ngược lại
     * thì null
     *
     * @param id
     * @return obj order nếu tìm được null nếu không tìm được
     */
    @Override
    public Order searchById(String id) {
        for (Order o : this) {
            if (o.getOrderCode().trim().equals(id)) {
                return o;
            }
        }
        return null;
    }

    /**
     * hàm nhập CusID
     *
     * @return cusID đã nhập
     */
    public String inputCus() {
        String cusID = ip.inputString("Input Customer ID ");
        return cusID;
    }

    /**
     * hàm nhập setID
     *
     * @return setID đã nhập
     */
    public String inputSetID() {
        String setID = ip.inputString("Input SetMenu ID ");
        return setID;
    }

    /**
     * hàm nhập Date
     *
     * @return Date đã nhập
     */
    public Date inputDate() {
        Date date = ip.inputDate("Input Date (dd/MM/yyyy)");
        return date;
    }

    /**
     * hàm kiểm tra xem CusID có tồn tại hay không
     *
     * @param temp
     * @return
     */
    public boolean existCus(String temp) {
        return customers.searchById(temp) != null;
    }

    /**
     * hàm kiểm tra xem SetID có tồn tại hay không
     *
     * @param temp
     * @return true or false
     */
    public boolean existSet(String temp) {
        return setmenus.searchBySetId(temp) != null;
    }

    /**
     * hàm kiểm tra xem Date có hợp lệ hay không
     *
     * @param temp là Date muốn check
     * @return true or false
     */
    public boolean validDate(Date temp) {
        Date now = new Date();
        return now.before(temp);
    }

    /**
     * hàm này dùng để tạo order trước khi tạo check xem là cusID, setID có tồn
     * tại hay không và Date có hợp lệ hay không nếu cả 3 đều đúng thì check xem
     * order có duplicate hay không nếu thỏa các điểu kiện thì order mới sẽ được
     * tạo
     *
     * @return
     */
    public Order createOrder() {
        String cus, set;
        Date date;
        int numOfTable;
        if (!existCus(cus = inputCus())) {
            System.out.println("Customer is not exist");
            return null;
        }
        if (!existSet(set = inputSetID())) {
            System.out.println("SetMenu is not exist");
            return null;
        }
        if (!validDate(date = inputDate())) {
            System.out.println("Date is not valid");
            return null;
        } else if (existCus(cus) && existSet(set) && validDate(date)) {
            numOfTable = Integer.parseInt(ip.inputAndLoop("Input number of table ", Acceptable.INTERGER_VALID));
            Order order = new Order(cus, set, numOfTable, date);
            if (this.isDuplicate(order)) {
                System.out.println("Order is duplicate");
                return null;
            }
            this.addNew(order);
            return order;
        }
        return null;
    }

    /**
     * thêm order vào mảng tạm để in ra màng hình
     *
     * @return 1 chuỗi chứa toàn bộ
     */
    public List<Order> addToList() {
        List<Order> r = new ArrayList<>();
        for (Order od : this) {
            r.add(od);
        }
        return r;
    }

    /**
     * nối dữ liệu của order thành 1 string bao gồm đầy đủ thông tin của
     * setMenu, customer và order
     *
     * @param x order cần xuất
     * @return 1 chuỗi chứa thông tin của cusID, setID và thông tin của order
     */
    public String outputFullOrder(Order x) {
        DecimalFormat df = new DecimalFormat("#,##0");
        StringBuilder sb = new StringBuilder();
        Inputter input = new Inputter();
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        String date = sdf.format(x.getEventDate());
        String Ho, Ten;
        Ten = input.layTuCuoi(customers.searchById(x.getCustomerId()).getName());
        Ho = input.layHo(customers.searchById(x.getCustomerId()).getName());
        double total = setmenus.searchBySetId(x.getMenuId()).getPrice() * x.getNumOfTable();
        sb.append(Acceptable.TABLE_ROW);
        sb.append(String.format("Customer order information [Order ID : %s]\n", x.getOrderCode()));
        sb.append(Acceptable.TABLE_ROW);
        sb.append(String.format("%-17s : %s\n", "Customer Code", x.getCustomerId()));
        sb.append(String.format("%-17s : %s, %s\n", "Customer Name", Ten, Ho));
        sb.append(String.format("%-17s : %s\n", "Phone number", customers.searchById(x.getCustomerId()).getPhone()));
        sb.append(String.format("%-17s : %s\n", "Email", customers.searchById(x.getCustomerId()).getEmail()));
        sb.append(Acceptable.TABLE_ROW);
        sb.append(String.format("%-20s : %s\n", "Code of set menu", x.getMenuId()));
        sb.append(String.format("%-20s : %s\n", "Set menu name", setmenus.searchBySetId(x.getMenuId()).getMenuName()));
        sb.append(String.format("%-20s : %s\n", "Event date", date));
        sb.append(String.format("%-20s : %s\n", "Number of table", x.getNumOfTable()));
        sb.append(String.format("%-20s : %s Vnd\n", "Price", df.format(setmenus.searchBySetId(x.getMenuId()).getPrice())));
        sb.append(String.format("%-20s : \n", "Ingredients"));
        String[] parts = setmenus.searchBySetId(x.getMenuId()).getIngredients().split("#");
        for (String part : parts) {
            sb.append(part.trim()).append("\n");
        }
        sb.append(Acceptable.TABLE_ROW);
        sb.append(String.format("%-20s : %s Vnd\n", "Total cost", df.format(total)));
        sb.append(Acceptable.TABLE_ROW);
        return sb.toString();
    }

    /**
     * nối dữ liệu của order thành 1 string chỉ bao gồm giá tiền và thông tin
     * của order
     *
     * @param x order muốn xuất ra
     * @return 1 chuỗi chứa toàn bộ thông tin của order
     */
    public String outputOrder(Order x) {
        DecimalFormat df = new DecimalFormat("#,##0");
        StringBuilder sb = new StringBuilder();
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        String date = sdf.format(x.getEventDate());
        double cost = setmenus.searchBySetId(x.getMenuId()).getPrice();
        double total = setmenus.searchBySetId(x.getMenuId()).getPrice() * x.getNumOfTable();
        sb.append(String.format("%-15s |%-14s |%-10s |%-8s |%-9s |%-6s |%-13s", x.getOrderCode(), x.getCustomerId(), date, x.getMenuId(), df.format(cost), x.getNumOfTable(), df.format(total)));
        return sb.toString();
    }

    public boolean search(String setid, int num, Date date) {
        for (Order or : this) {
            if (or.getMenuId().equalsIgnoreCase(setid) && or.getEventDate().equals(date) && or.getNumOfTable() == num) {
                return true;
            }
        }
        return false;
    }
}
