/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import business.Guests;
import business.Rooms;
import tool.Acceptable;
import tool.Inputter;

/**
 *
 * @author dat
 */
public class Controller {

    private final Inputter ip;
    private final Guests guests;
    private final Rooms rooms;

    public Controller() {
        this.ip = new Inputter();
        this.rooms = new Rooms();
        this.guests = new Guests("./guestInfor.dat", false, rooms);
    }

    /**
     * nhập lựa chọn 
     * @param mess hướng dẫn người dùng nhập
     * @return trả về số int đã nhập
     */
    private int choice(String mess) {
        return Integer.parseInt(ip.inputAndLoop(mess, Acceptable.POSITIVE_INT_VALID));
    }

    /**
     * hàm gọi readfromfile từ class Rooms
     */
    private void loadRooms() {
        rooms.readFromFile();
    }

    /**
     * xuất ra màng hình toàn bộ room chứa trong List
     */
    private void displayRooms() {
        if (rooms.isEmpty()) {
            System.out.println("\nData is not loaded yet\n");
        } else {
            System.out.print(String.format(Acceptable.ROOM_FORMAT, "RoomID", "RoomName", "RoomType", "RoomRate", "RoomCapacity", "RoomFuniture"));
            System.out.print(Acceptable.TABLE_ROW);
            rooms.showAll();
            System.out.println(Acceptable.TABLE_ROW);
        }
    }

    /**
     * hàm gọi inputGus từ Guests
     */
    private void inputGus() {
        if (rooms.isEmpty()) {
            System.out.println("The List of Room is not loaded yet so can not find Room ID");
        } else {
            guests.inputGusID();
        }
    }

    /**
     * hàm gọi updateGuest từ Guest 
     * nếu tìm không thấy Natinal ID cần update sẽ chuyển qua tạo 1 Guest mới
     */
    private void updateGuest() {
        if (rooms.isEmpty()) {
            System.out.println("The List of Room is not loaded yet so can not find Room ID");
            return;
        }
        String ID = ip.inputAndLoop("Input Guest ID you want to update ", Acceptable.NATINAL_ID_NUMBER);
        if (guests.searchByID(ID) != null) {
            guests.updateGuest(ID);
        } else {
            switch (Integer.parseInt(ip.inputAndLoop("""
                                                            Do you want to create a new Guest with inputted ID ?
                                                            1. Create
                                                            2. Quit to menu
                                                            Input your choice: """, Acceptable.POSITIVE_INT_VALID))) {
                case 1:
                    guests.inputGuest(ID);
                    break;
                default:
                    break;
            }
        }
    }

    /**
     * hàm gọi searchGuestByID từ Guest tìm và xuất ra toàn bộ thông tin của Guest đã nhập
     */
    private void searchGuestByID() {
        if (rooms.isEmpty()) {
            System.out.println("The List of Room is not loaded yet so can not find Room ID");
            return;
        }
        String ID = ip.inputAndLoop("Input Guest ID you want to update ", Acceptable.NATINAL_ID_NUMBER);
        if (guests.searchByID(ID) == null) {
            System.out.println("No guest found with the requested ID '" + ID + "'");
        } else {
            System.out.println(guests.displayFullInfor(guests.searchByID(ID)));
        }
    }

    /**
     * Hàm gọi deleteGuest từ Guest để xóa Guest mang NatinalID đã nhập
     */
    private void deleteGuest() {
        if (rooms.isEmpty()) {
            System.out.println("The List of Room is not loaded yet so can not find Room ID");
            return;
        }
        guests.deleteGuest();
    }

    /**
     * hàm gọi listVacantRoom từ Guest đề list ra toàn bộ VacantRoom còn trống ở hiện tại
     */
    private void listVacantRoom() {
        if (rooms.isEmpty()) {
            System.out.println("The List of Room is not loaded yet so can not find Room ID");
            return;
        }
        System.out.print(String.format(Acceptable.ROOM_FORMAT, "RoomID", " RoomName", " RoomType", " RoomRate", " RoomCapacity", " RoomFuniture"));
        System.out.print(Acceptable.TABLE_ROW);
        guests.listVacantRoom();
    }

    /**
     * hàm gọi MonthlyRevenueReport từ Guest để xuất ra màng hình các room được thuê trong tháng đã nhập
     */
    private void MonthlyRevenueReport() {
        guests.displayMonthRevenueReport(guests.MonthlyRevenueReport());
    }

    /**
     * hàm gọi RevenueReportByRoomType từ Guest và xuất ra màng hình doanh thu của Room Type đã nhập
     */
    private void RevenueReportByRoomType() {
        if (rooms.isEmpty()) {
            System.out.println("The List of Room is not loaded yet so can not find Room ID");
            return;
        }
        String type = guests.inputRoomType();
        guests.DisplayRevenueReportByRoomType(type, guests.RevenueReportByRoomType(type));
    }

    /**
     * vòng lặp lại để lựa chọn tiếp tục làm tiếp function được đưa vào hay không
     * @param mess1 thông báo cho người dùng biết lựa chọn 1 có tác dụng gì 
     * @param mess2 thông báo cho người dùng biết lựa chọn 2 có tác dụng gì
     * @param action function muốn lặp lại
     */
    private void loop(String mess1, String mess2, Runnable action) {
        action.run();
        int choice;
        do {
            System.out.println("");
            System.out.print("1. " + mess1 + "\n");
            System.out.print("Other. " + mess2 + "\n");
            choice = choice("Input your choice ");
            switch (choice) {
                case 1:
                    action.run();
                    break;
                default:
                    break;
            }
        } while (choice ==1);
    }

    /**
     * show ra màng hình các lựa chọn và chức năng của lựa chọn đó
     * @return String có đẩy đủ các lựa chọn
     */
    private String GetMainMenu() {
        return """
               1. Import Room Data from Text File
               2. Display Available Room List
               3. Enter Guest Information
               4. Update Guest Stay Information
               5. Search Guest by National ID
               6. Delete Guest Reservation Before Arrival
               7. List Vacant Rooms
               8. Monthly Revenue Report
               9. Revenue Report by Room Type
               10. Save Guest Information
               Others- Quit.
               Input your choice : """;
    }

    private void handleChoice(int choice) {
        switch (choice) {
            case 1:
                loadRooms();
                break;
            case 2:
                displayRooms();
                break;
            case 3:
                loop("Continue to input", "Return to menu", () -> inputGus());
                break;
            case 4:
                loop("Continue to update ", "Return to menu", () -> updateGuest());
                break;
            case 5:
                loop("Continue search another Guest", "Return to menu", () -> searchGuestByID());
                break;
            case 6:
                loop("Continue delete another Guest", "Return to menu ", () -> deleteGuest());
                break;
            case 7:
                listVacantRoom();
                break;
            case 8:
                loop("Continue input another Month to check Revenue", "Return to menu", () -> MonthlyRevenueReport());
                break;
            case 9:
                loop("Continue input another Type to check Revenue", "Return to menu", () -> RevenueReportByRoomType());
                break;
            case 10:
                guests.saveToFile();
                break;
        }
    }

    /**
     * xét xem Guest có được lưu hay chưa nếu chưa thì cần phải đưa ra yêu cầu có cần lưu hay không
     */
    private void handleExitSavePrompt() {
        int choice;
        if (!guests.isSaved()) {
            choice = choice("""
                            1. Save to file 
                            Other. Exit program without save
                            Input your choice: """);
            switch (choice) {
                case 1:
                    guests.saveToFile();
                    break;
                default:
                    break;
            }
        }
    }

    public void run() {
        int choice;
        do {
            choice = choice(GetMainMenu());
            handleChoice(choice);
        } while (choice < 11);
        handleExitSavePrompt();
    }
}
