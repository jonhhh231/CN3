/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dispatcher;

import business.Customers;
import business.Orders;
import business.SetMenus;
import java.util.ArrayList;
import model.Customer;
import model.Order;
import tool.Acceptable;
import tool.Inputter;

/**
 *
 * @author dat
 */
public class Main {

    public static void main(String[] args) {
        Inputter nl = new Inputter();
        int choice;
        SetMenus set = new SetMenus();
        Customers cus = new Customers();
        Orders od = new Orders(cus, set);
        do {
            choice = Integer.parseInt(nl.inputAndLoop("""
                                                      1. Register customers.
                                                      2. Update customer information.
                                                      3. Search for customer information by name.
                                                      4. Display feast menus.
                                                      5. Place a feast order.
                                                      6. Update order information.
                                                      7. Save data to file.
                                                      8. Display Customer or Order lists.
                                                      Others- Quit.
                                                      Xin m\u1eddi nh\u1eadp l\u1ef1a ch\u1ecdn: """, Acceptable.INTERGER_VALID));
            switch (choice) {
                case 1:
                    do {
                        cus.inputCustomer();
                        choice = Integer.parseInt(nl.inputAndLoop("""
                                                                  Do you want to continue with another creation
                                                                  1. Continue
                                                                  2. Back to menu
                                                                  """, Acceptable.INTERGER_VALID));
                    } while (choice < 2);
                    break;
                case 2:
                    do {
                        cus.update(cus.searchById(nl.inputAndLoop("Nhập mã khách hàng (Bao gồm 1 chữ cái và theo sao bởi 4 chữ số) ", Acceptable.CUS_ID_VALID)));
                        choice = Integer.parseInt(nl.inputAndLoop("""
                                                                  Do you want to continue with another update
                                                                  1. Continue
                                                                  2. Back to menu
                                                                  """, Acceptable.INTERGER_VALID));
                    } while (choice < 2);
                    break;
                case 3:
                    String name = nl.inputAndLoop("Input Name want to find ", Acceptable.NAME_VALID);
                    System.out.print(Acceptable.TABLE_ROW);
                    System.out.print(String.format(Acceptable.TABLE_FORMAT, "Code", "Customer Name", "Phone", "Email"));
                    System.out.print(Acceptable.TABLE_ROW);
                    ArrayList<Customer> filteredList = (ArrayList<Customer>) cus.filterByName(name.toLowerCase());
                    cus.showAll(filteredList);
                    System.out.print(Acceptable.TABLE_ROW);
                    break;
                case 4:
                    System.out.println("List of Set Menus for ordering party: ");
                    set.showMenuList();
                    break;
                case 5:
                    Order o;
                    do {
                        o = od.createOrder();
                        if (o != null) {
                            System.out.print(od.outputFullOrder(o));
                        } else {
                            break;
                        }
                        choice = Integer.parseInt(nl.inputAndLoop("""
                                                                  Do you want to continue with another creation ? 
                                                                  1. Continue
                                                                  2. Return the menu
                                                                  """, Acceptable.INTERGER_VALID));
                    } while (choice < 2);
                    break;
                case 6:
                    do {
                        od.update(od.searchById(nl.inputAndLoop("Input Id Order with exactly 14 digit : ", Acceptable.ORDER_ID_VALID)));
                        choice = Integer.parseInt(nl.inputAndLoop("""
                                                                  Do you want to with another update ?
                                                                  1. Continue
                                                                  2. Back to menu
                                                                  """, Acceptable.INTERGER_VALID));
                    } while (choice < 2);
                    break;
                case 7:
                    choice = Integer.parseInt(nl.inputAndLoop("""
                                                                  Input the choice 
                                                                  1. Save customer registered to file
                                                                  2. Save the created order to file
                                                                  3. Save both customer registered and order created
                                                                  4. Dont save anything
                                                                  Others - Quit.""", Acceptable.INTERGER_VALID));
                    switch (choice) {
                        case 1 ->
                            cus.saveToFile();
                        case 2 ->
                            od.saveToFile();
                        case 3 -> {
                            cus.saveToFile();
                            od.saveToFile();
                        }
                        default -> {
                        }
                    }
                    break;

                case 8:
                    choice = Integer.parseInt(nl.inputAndLoop("""
                                                          Input the choice 
                                                          1. Show all customer have been registered
                                                          2. Show all order have been created
                                                          Others - Quit.""", Acceptable.INTERGER_VALID));
                    switch (choice) {
                        case 1:
                            if (cus.isEmpty()) {
                                System.out.println("Does not have any Customer information.");
                            } else {
                                System.out.print(Acceptable.TABLE_ROW);
                                System.out.print(String.format(Acceptable.TABLE_FORMAT, "Code", "Customer Name", "Phone", "Email"));
                                System.out.print(Acceptable.TABLE_ROW);
                                cus.sortByLastName();
                                cus.showAll(cus);
                                System.out.print(Acceptable.TABLE_ROW);
                            }
                            break;
                        case 2:
                            if (od.isEmpty()) {
                                System.out.println("No date in system");
                            } else {
                                System.out.print(String.format("%-15s |%-14s |%-10s |%-8s |%-9s |%-6s |%-13s\n", "OrderCode", "Customer ID", "Date", "Set Menu", "Price", "Tables", "Cost"));
                                System.out.print(Acceptable.TABLE_ROW);
                                ArrayList<Order> odlist = (ArrayList<Order>) od.addToList();
                                od.showAll(odlist);
                                System.out.print(Acceptable.TABLE_ROW);
                            }
                            break;
                        default:
                            break;
                    }
            }
        } while (choice > 0 && choice < 9);
        // Phải thêm lựa chọn là có lưu file hay không khi nhập 1 cái gì đó vô chương trình và trong lần chạy tiếp theo sẽ đọc từ file đã lưu ra ngoài để thao tác dữ liệu đa nhập vào chương trình trước đó
        if (!cus.isSaved()) {
            choice = Integer.parseInt(nl.inputAndLoop("""
                                                  Customer is not save yet
                                                  Input the choice to save or not
                                                  1. Save customer to file
                                                  2. Not save 
                                                  Your choice : """, Acceptable.INTERGER_VALID));
            switch (choice) {
                case 1 ->
                    cus.saveToFile();
                case 2 -> {
                }
                default -> {
                }
            }
        }
        if (!od.isSaved()) {
            choice = Integer.parseInt(nl.inputAndLoop("""
                                                  Order is not save yet
                                                  Input the choice to save or not
                                                  1. Save order to file
                                                  2. Not save 
                                                  Your choice : """, Acceptable.INTERGER_VALID));
            switch (choice) {
                case 1 -> {
                    cus.saveToFile();
                    od.saveToFile();
                }
                case 2 -> {
                }
                default -> {
                }
            }
        }
    }
//    package dispatcher ;
//
//    import controller.AppController ;
//
//    public class Main {
//
//        public static void main(String[] args) {
//            new AppController().run();
//        }
//    }

}
