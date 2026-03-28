/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package business;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import model.Guest;
import model.Room;
import tool.Acceptable;
import tool.Inputter;

/**
 *
 * @author dat
 */
public class Guests extends HashMap<String, Guest> 
implements Workable<Guest>{

    private String pathFile;
    private boolean isSaved;
    private final Rooms rooms;

    /*
    Khởi tạo inputter toàn cục để xử dụng trong cả bài
     */
    Inputter ip = new Inputter();

    /**
     * hàm constructor dùng để khai báo các field và dữ liệu dùng trong bài
     *
     * @param pathFile địa chỉ file lưu Rooms
     * @param isSaved biến flad dùng để xác định file có được lưu hay chưa
     * @param rooms danh sách rooms được đọc từ file cho trước
     */
    public Guests(String pathFile, boolean isSaved, Rooms rooms) {
        this.pathFile = pathFile;
        this.isSaved = isSaved;
        this.rooms = rooms;
        readFromFile();
    }

    public String getPathFile() {
        return pathFile;
    }

    public void setPathFile(String pathFile) {
        this.pathFile = pathFile;
    }

    public boolean isSaved() {
        return isSaved;
    }

    public void setIsSaved(boolean isSaved) {
        this.isSaved = isSaved;
    }

    /**
     * Nhận giá trị ID từ hàm inputID guest để bắt đầu tạo đối tượng Guest
     *
     * @param ID ID này là NatinalID cùa Guest
     */
    public void inputGuest(String ID) {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        Date startday = null;
        Date cusdate = null;
        String cusname = ip.inputAndLoop("Input Name (include 2-25 character) ", Acceptable.NAME_VALID);
        // dùng hàm Validate để kiểm tra xem ngày sinh có hợp lệ
        do {
            cusdate = ip.inputDate("Input Guest BirthDay must be before current day with format (dd/MM/yyyy) ",Acceptable.DATE);
            if (ValidDate(cusdate)) {
                System.out.println("Birth day must be before current day");
            }
        } while (ValidDate(cusdate));
        String cusgender = ip.gender(ip.inputAndLoop("Input Gender(male\"m\", female\"f\" or other\"o\") ", Acceptable.GENDER_VALID));
        String cusphone = ip.inputAndLoop("Input Guest Phone (include 10 digits) ", Acceptable.PHONE_VALID);
        String cusroomid = inputRoomID();
        int numrentaldate = Integer.parseInt(ip.inputAndLoop("Input Number Rental Day must be integer and larger than 0 ", Acceptable.POSITIVE_NOT_ZERO_INT_VALID));
        // dùng hàm Validate để kiểm tra xem ngày nhận phòng có hợp lệ
        do {
            startday = ip.inputDate("Input Start Day (With format \"dd/MM/yyyy\" and must be after current day) ",Acceptable.DATE);
            if (!ValidDate(startday)) {
                System.out.println("Start day must be after the current day");
            }
        } while (!ValidDate(startday));
        String cus_tenant = ip.inputAndLoop("Input Name of Co-tenant(optional) ", Acceptable.NAME_VALID, "None");
        if (!roomAvailable(ID, cusroomid, startday, ip.addDate(startday, numrentaldate))) {
            System.out.println("Room is hired at that time. Please create another placement ");
            return;
        }
        Guest guest = new Guest(ID, cusname, cusdate, cusgender, cusphone, cusroomid.toUpperCase(), numrentaldate, startday, cus_tenant);
        this.put(ID, guest); // xem xét để thêm workable 
        String date = sdf.format(startday);
        isSaved = false;
        System.out.println("\nGuest registered successfully for Room " + cusroomid.toUpperCase());
        System.out.println("Rental from " + date + " for " + numrentaldate + " days\n");
    }

    /**
     * Hàm kiểm tra ngày có sau ngày hiện tại hay không
     *
     * @param date date cần kiểm tra
     * @return trả về giá trị true false
     */
    public boolean ValidDate(Date date) {
        Date now = new Date();
        return now.before(date);
    }

    /**
     * Dùng để xác nhận xem RoomID có tồn tại hay không
     *
     * @return trả về String RoomID nếu tồn tại
     */
    public String inputRoomID() {
        String cusroomid = "";
        while (rooms.searchByID(cusroomid) == null) {
            cusroomid = ip.inputAndLoop("Input Room ID number (include 1 character and follow by 4 digits) ", Acceptable.ROOM_ID_VALID);
            if (rooms.searchByID(cusroomid) == null) {
                System.out.println("ID room is not exist in room list ");
            }
        }
        return cusroomid;
    }

    /**
     * tìm guest bằng NationalID
     * @param ID Natinal ID cần tìm
     * @return trả về null nếu không tìm thấy trả về object Guest nếu tìm thấy
     */
    @Override
    public Guest searchByID(String ID) {
        if (this.containsKey(ID) && !this.isEmpty()) {
            return this.get(ID);
        } else {
            return null;
        }
    }

    /**
     * hàm này dùng để khi nhập dữ liệu nếu mà id trùng thì sẽ chuyển qua hàm
     * update còn không thì dể nguyên hàm input
     */
    public void inputGusID() {
        String cusid = ip.inputAndLoop("Input Natinal ID number (include 12 digits) ", Acceptable.NATINAL_ID_NUMBER);
        if (searchByID(cusid) == null) {
            inputGuest(cusid);
        } else {
            switch (Integer.parseInt(ip.inputAndLoop("""
                                                     Guest ID was created before do you want to update ?
                                                     1. Update
                                                     2. Quit to menu
                                                     Input your choice: """, Acceptable.POSITIVE_INT_VALID))) {
                case 1:
                    updateGuest(cusid);
                    break;
                default:
                    break;
            }
        }
    }

    /**
     * Hàm nhận giá trị từ InputGusID để update Guest
     *
     * @param ID Natinal Id cần cập nhật
     */
    public void updateGuest(String ID) {
        if (searchByID(ID) != null) {
            String update = "";
            Date startdate = null;
            Date birth = null;
            Guest gu = searchByID(ID);
            String guName = ip.inputAndLoop("Input Name include 2-25 character(Enter blank to keep old data) ", Acceptable.NAME_VALID, gu.getGusName());
            // check xem birth cập nhật có hợp lệ
            do {
                birth = (ip.inputDate("Input Guest BirthDay with format \"dd/MM/yyyy\" (Enter blank to keep old data) ", gu.getGusBirthDate()));
                if (ValidDate(birth)) {
                    System.out.println("Birth day must be before current day");
                }
            } while (ValidDate(birth));

            String gender = ip.gender(ip.inputAndLoop("Input Gender(male \"m\", female \"f\" or other \"o\")(Enter blank to keep old data) ", Acceptable.GENDER_VALID, gu.getGusGender()));
            String phone = ip.inputAndLoop("Input Guest Phone include 10 digits (Enter blank to keep old data) ", Acceptable.PHONE_VALID, gu.getGusPhone());
            // check xem RoomID có tồn tại
            do {
                update = ip.inputAndLoop("Input Room ID (Enter blank to keep old data) ", Acceptable.ROOM_ID_VALID, gu.getGusRoomID());
                if (rooms.searchByID(update) == null) {
                    System.out.println("Room ID must be exist in Room list");
                }
            } while (rooms.searchByID(update) == null);

            int numUpdate = Integer.parseInt(ip.inputAndLoop("Input Number Rental Day must be integer and larger than 0 (Enter blank to keep old data) ", Acceptable.POSITIVE_NOT_ZERO_INT_VALID, String.valueOf(gu.getNumOfRentalDate())));
            // check xem start day có hợp lệ
            do {
                startdate = ip.inputDate("Input Start Day With format \"dd/MM/yyyy\" and must be after current day(Enter blank to keep old data) ", gu.getStartDate());
                if (!ValidDate(startdate)) {
                    System.out.println("Start day must be after the current day");
                }
            } while (!ValidDate(startdate));
            if (!roomAvailable(ID, update, startdate, ip.addDate(startdate, numUpdate))) {
                System.out.println("Room is hired at that time. Please update again with another room or another time");
                return;
            }
            gu.setGusName(guName);
            gu.setGusPhone(phone);
            gu.setGusGender(gender);
            gu.setGusBirthDate(birth);
            gu.setNumOfRentalDate(numUpdate);
            gu.setGusRoomID(update.toUpperCase());
            gu.setStartDate(startdate);
            gu.setGusCo_tenant(ip.inputAndLoop("Input Name of Co-tenant(optional)(Enter blank to keep old data)", Acceptable.NAME_VALID, gu.getGusCo_tenant()));
            isSaved = false;
            System.out.println("Guest information updated for ID: " + gu.getGusID());
        }
    }

    /**
     * ý tường là check trong guest xem có ai thuê phòng đó hay không trường hợp
     * luôn đúng cho phòng luôn trống là ngày check out NEW sẽ trước ngày
     * checkin OLD của các phòng khác ---hoặc--- ngày checkin NEW sẽ sau ngày
     * check out OLD của tất cả các phòng khác thì các khoản thời gian sẽ không
     * bao giờ bị giao nhau lúc này chỉ cần lấy phủ định của biểu thức trên là
     * có thể suy ra được khoảng nào trùng để loại bỏ
     *
     * @param natinalId dùng để check xem là có check trùng GuestID khi update
     * hay không nếu trùng thì loại bỏ
     * @param roomID dùng để check xem là có phải phòng đó ngày đó hay không
     * @param checkin dùng để check xem có giao với khoảng nào trong danh sách
     * đã được đăng kí hay không
     * @param checkout dùng để check xem có giao với khoảng nào trong danh sách
     * đã được đăng kí hay không
     * @return
     */
    public boolean roomAvailable(String natinalId, String roomID, Date checkin, Date checkout) {
        for (Guest value : this.values()) {
            if (!value.getGusID().trim().equalsIgnoreCase(natinalId.trim()) && value.getGusRoomID().equalsIgnoreCase(roomID) && !(checkout.before(value.getStartDate()) || checkin.after(ip.addDate(value.getStartDate(), value.getNumOfRentalDate())))) {
                // có giao với nhau
                return false;
            }
        }
        return true;
    }

    /**
     * nhận Object Guest và tạo 1 chuổi cho thông tin của Object Guest
     *
     * @param gu Object cần tạo chuổi String
     * @return Return String chứa toàn bộ thông tin cùa Guest
     */
    public String displayFullInfor(Guest gu) {
        String rID = gu.getGusRoomID();
        StringBuilder sb = new StringBuilder();
        Date checkout = ip.addDate(gu.getStartDate(), gu.getNumOfRentalDate());
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        sb.append(Acceptable.TABLE_ROW);
        sb.append(String.format("%s %s]\n", "Guest information [National ID:", gu.getGusID()));
        sb.append(Acceptable.TABLE_ROW);
        sb.append(String.format("%-15s: %s, %s\n", "Full name", ip.layTen(gu.getGusName()), ip.layHo(gu.getGusName())));
        sb.append(String.format("%-15s: %s\n", "Phone number", gu.getGusPhone()));
        sb.append(String.format("%-15s: %s\n", "Birthday", sdf.format(gu.getGusBirthDate())));
        sb.append(String.format("%-15s: %s\n", "Gender", ip.gender(gu.getGusGender())));
        sb.append(Acceptable.TABLE_ROW);
        sb.append(String.format("%-15s: %s\n", "Rental room", gu.getGusRoomID()));
        sb.append(String.format("%-15s: %s\n", "Check in", sdf.format(gu.getStartDate())));
        sb.append(String.format("%-15s: %s\n", "Rental day", gu.getNumOfRentalDate()));
        sb.append(String.format("%-15s: %s\n", "Check out", sdf.format(checkout)));
        sb.append(Acceptable.TABLE_ROW);
        sb.append(String.format("%s:\n", "Room information"));
        sb.append(String.format("%-15s: %s\n", "ID", gu.getGusID()));
        sb.append(String.format("%-15s: %s\n", "Room", rooms.get(rID.toUpperCase()).getRoomName().trim()));
        sb.append(String.format("%-15s: %s\n", "Type", rooms.get(rID.toUpperCase()).getRoomType().trim()));
        sb.append(String.format("%-15s: %s\n", "Daily rate", rooms.get(rID.toUpperCase()).getRoomRate()));
        sb.append(String.format("%-15s: %s\n", "Capacity", rooms.get(rID.toUpperCase()).getRoomCapacity()));
        sb.append(String.format("%-15s: %s\n", "Furniture", rooms.get(rID.toUpperCase()).getRoomFuniture().trim()));
        return sb.toString();
    }

    /**
     * Nhập Natinal ID cùa Guest cần xóa Guest Thực hiện xóa Guest mang Natinal
     * ID đã nhập và lưu vào File Trả về thông báo nếu không tìm thấy NatinalID
     * cần xóa
     */
    public void deleteGuest() {
        String id = ip.inputAndLoop("Input natinal ID you want to delete (ID must be have 12 digits)", Acceptable.NATINAL_ID_NUMBER);
        String choice;
        if (this.searchByID(id) == null) {
            System.out.println("Booking detail for ID " + id + " could not be found");
        } else {
            if (ValidDate(this.searchByID(id).getStartDate())) {
                System.out.println(displayFullInfor(this.searchByID(id)));
                choice = ip.inputAndLoop("Do you really want to cancel this guest's room booking ? [Y/N] : ", Acceptable.CHOICE_YES_NO);
                switch (choice.toUpperCase()) {
                    case "Y":
                        this.remove(id);
                        this.saveToFile();
                        System.out.println("...System message...");
                        System.out.println("The booking associated with ID " + id + " has been successfully canceled");
                        isSaved = false;
                        break;
                    case "YES":
                        this.remove(id);
                        this.saveToFile();
                        System.out.println("...System message...");
                        System.out.println("The booking associated with ID " + id + " has been successfully canceled");
                        isSaved = false;
                        break;
                    case "N":
                        break;
                    case "NO":
                        break;
                }
            } else {
                System.out.println("The room booking this guest cannot be cancelled");
            }
        }
    }

    /**
     * hàm kiểm tra xem Room nào còn trống trong thời gian hiện tại
     *
     * @param room room cần kiểm tra
     * @return true nếu room trống false nếu room đã được đặt chỗ
     */
    public boolean vacantRoom(Room room) {
        for (Guest value : this.values()) {
            if (value.getGusRoomID().equalsIgnoreCase(room.getRoomID()) && !ValidDate(value.getStartDate()) && ValidDate(ip.addDate(value.getStartDate(), value.getNumOfRentalDate()))) {
                return false;
            }
        }
        return true;
    }

    /**
     * show các room còn trống ở thời gian hiện tại
     */
    public void listVacantRoom() {
        System.out.println("Danh Sach phong dang cho thue la");
        HashMap<String,Room> list = new HashMap<>();
        for (Guest value : this.values()) {
            list.put(value.getGusRoomID(),rooms.searchByID(value.getGusRoomID()));
        }
        for (Room value : list.values()) {
            System.out.println(value);
        }
    }

    /**
     * tạo 1 hashmap mới chứa key là RoomID value là doanh thu cùa room đó 
     * duyệt qua hashmap chứa Guest lọc ra các Room nào được thuê trong thời gian đã cho
     * nếu Room đã được thêm trước đó thì lấy ra doanh thu và cộng thêm doanh thu mới và thêm vào lại map
     * nếu chưa có thì tính doanh thu và đưa vào map
     * @return 
     */
    public HashMap<String, Double> MonthlyRevenueReport() {
        Date month = ip.inputDate("Input month you want to check (With format M/yyyy) ",Acceptable.DATE_WITHOUT_DAY);
        HashMap<String, Double> report = new HashMap<>();
        report.clear();
        double total = 0;
        if (this.isEmpty()) {
            System.out.println("Do not have any placement in that time ");
            return null;
        }
        if (rooms.isEmpty()) {
            System.out.println("Rooms is not loaded yet you must load the Room before check Month Revenue");
            return null;
        }
        if (!this.isEmpty()) {
            for (Guest value : this.values()) {
                if (checkMonth(month, value.getStartDate())) {
                    if (report.containsKey(value.getGusRoomID())) {
                        total = total + value.getNumOfRentalDate() * rooms.searchByID(value.getGusRoomID().trim()).getRoomRate();
                        report.put(value.getGusRoomID(), total);
                    } else {
                        report.put(value.getGusRoomID(), value.getNumOfRentalDate() * rooms.searchByID(value.getGusRoomID()).getRoomRate());
                    }
                }
            }
        }
        return report;
    }

    /**
     * dùng hàm entry của map để tạo thành 1 cặp giá trị 
     * từ cặp giá trị đó lấy ra roomId và total đã tạo ở trên
     * dùng roomId tìm thông tin phòng từ rooms và xuất ra màng hình theo yêu cầu
     * @param revenue đây là danh sách đã được lọc từ hàm MonthlyRevenueReport
     */
    public void displayMonthRevenueReport(HashMap<String, Double> revenue) {
        if (revenue == null) {
            return;
        }
        if (revenue.isEmpty()) {
            System.out.println("There is not any placement in month inputted");
            return;
        }
        if (!revenue.isEmpty()) {
            System.out.printf("%-10s | %-15s | %-10s | %-9s | %-9S\n", "RoomID", "RoomName", "Room Type", "DailyRate", "Amount");
            System.out.println("------------------------------------------------------------------");
            for (Map.Entry<String, Double> entry : revenue.entrySet()) {
                String roomId = entry.getKey();
                double amount = entry.getValue();
                // Giả sử bạn có thể lấy room info từ ID nếu cần
                Room room = rooms.searchByID(roomId); // ví dụ rooms là danh sách phòng
                if (room != null) {
                    System.out.printf("%-10s | %-15s | %-10s | %9.2f | %9.2f\n",
                            roomId,
                            room.getRoomName().trim(),
                            room.getRoomType().trim(),
                            room.getRoomRate(),
                            amount);
                }
            }
        }
    }

    /**
     * hàm này dùng để check xem placement nào nằm trong tháng cần check
     * so sánh startDate nếu sau ngày 1 tháng cần check và nằm trước ngày 1 tháng cần check +1 thì hợp lệ
     * @param dateCheckRevenue tháng tạo report 
     * @param startDate tháng cần check
     * @return true nếu startDate nằm trong tháng cần check false nếu ngược lại
     */
    public boolean checkMonth(Date dateCheckRevenue, Date startDate) {
        return startDate.after(dateCheckRevenue) && startDate.before(ip.addMonth(dateCheckRevenue));
    }

    /**
     * hàm này dùng để định hình format cho số double dưới dạng $100,000
     * @param dou số cần định dạng
     * @return String đã được định dạng từ dou
     */
    public String DoubleFormat(Double dou) {
        DecimalFormat df = new DecimalFormat("$#,##0.00");
        return df.format(dou);
    }

    /**
     * hàm này dùng để check xem RoomType có tồn tại hay không
     * @return trả về null nếu không tồn tại trả về type nếu tồn tại
     */
    public String inputRoomType() {
        String type = null;
        do {
            type = ip.inputAndLoop("Input Room Type : ", Acceptable.NAME_VALID);
            if (!type.trim().equalsIgnoreCase("deluxe") && !type.trim().equalsIgnoreCase("standard") && !type.trim().equalsIgnoreCase("suite") && !type.trim().equalsIgnoreCase("superior")) {
                type = null;
                System.out.println("Invalid Room Type!.");
            }
        } while (type == null);
        return type;
    }

    /**
     * hàm này dùng để tính Revenue của loại phòng đã được nhập
     * @param type loại phòng cần tính Revenue
     * @return total revenue của loại phòng đã input
     */
    public Double RevenueReportByRoomType(String type) {
        double total = 0;
        if (this.isEmpty()) {
            return 0.0;
        }
        for (Guest value : this.values()) {
            if (rooms.searchByID(value.getGusRoomID()).getRoomType().trim().equalsIgnoreCase(type)) {
                total = total + rooms.searchByID(value.getGusRoomID()).getRoomRate() * value.getNumOfRentalDate();
            }
        }
        return total;
    }

    /**
     * hàm này dùng để lên hoa chữ cái đầu của loại phòng
     * @param type loại phòng cần lên hoa chữ cái đầu
     * @return type đã được lên hoa chữ cái đầu
     */
    public String UppercaseFirstChar(String type) {
        StringBuilder sb = new StringBuilder();
        String[] a = type.toLowerCase().split("");
        a[0] = a[0].toUpperCase();
        for (String string : a) {
            sb.append(string);
        }
        return sb.toString();
    }

    /**
     * hàm dùng để tạo chuỗi từ cho output RevenueRoomType
     * @param type loại phòng
     * @param amount tổng doanh thu 
     */
    public void DisplayRevenueReportByRoomType(String type, Double amount) {
        System.out.println("Revenue Report by Room Type");
        System.out.println("---------------------------");
        System.out.printf("%-12s|%-17s\n", "Room Type", "Amount");
        System.out.println("---------------------------");
        System.out.printf("%-12s|%-17s\n", UppercaseFirstChar(type), DoubleFormat(amount));
    }

    /**
     * hàm dùng để lưu dữ liệu của Guest vào file
     */
    public void saveToFile() {
        try (FileOutputStream fos = new FileOutputStream(pathFile); ObjectOutputStream oos = new ObjectOutputStream(fos);) {
            for (Guest value : this.values()) {
                oos.writeObject(value);
            }
            this.isSaved = true;
            System.out.println("Data is saved successfully to \"guestInfor.dat\"");
        } catch (Exception e) {
            System.out.println("Error savings Guest data : " + e.getMessage());
        }
    }

    /**
     * hàm dùng để đọc dữ liệu của Guest ra file
     */
    public void readFromFile() {
        File file = new File(pathFile);
        if (!file.exists()) {
            System.out.println("Cannot find the file " + pathFile);
            return;
        }
        try (FileInputStream fis = new FileInputStream(pathFile); ObjectInputStream ois = new ObjectInputStream(fis);) {
            this.clear();
            while (fis.available() > 0) {
                Guest guest = (Guest) ois.readObject();
                this.put(guest.getGusID(), guest);
            }
        } catch (Exception e) {
        }
    }
    
}
