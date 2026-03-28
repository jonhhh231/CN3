package controller;

import business.Customers;
import business.Orders;
import business.SetMenus;
import model.Customer;
import model.Order;
import tool.Inputter;
import tool.Acceptable;
import java.util.ArrayList;

public class AppController {

    private Inputter inputter;
    private Customers customers;
    private SetMenus setMenus;
    private Orders orders;

    public AppController() {
        inputter = new Inputter();
        customers = new Customers();
        setMenus = new SetMenus();
        orders = new Orders(customers, setMenus);
    }

    public void run() {
        int choice;
        do {
            choice = Integer.parseInt(inputter.inputAndLoop(getMainMenu(), Acceptable.INTERGER_VALID));
            handleChoice(choice);
        } while (choice > 0 && choice < 9);

        handleExitSavePrompt();
    }

    private String getMainMenu() {
        return """
               1. Register customers.
               2. Update customer information.
               3. Search for customer information by name.
               4. Display feast menus.
               5. Place a feast order.
               6. Update order information.
               7. Save data to file.
               8. Display Customer or Order lists.
               Others- Quit.
               Xin mời nhập lựa chọn: """;
    }

    private void handleChoice(int choice) {
        switch (choice) {
            case 1 ->
                registerCustomer();
            case 2 ->
                updateCustomer();
            case 3 ->
                searchCustomer();
            case 4 ->
                displayMenus();
            case 5 ->
                placeOrder();
            case 6 ->
                updateOrder();
            case 7 ->
                saveDataMenu();
            case 8 ->
                displayLists();
        }
    }

    // Các hàm xử lý riêng cho từng chức năng
    private void registerCustomer() {
        /* ... */ }

    private void updateCustomer() {
        /* ... */ }

    private void searchCustomer() {
        /* ... */ }

    private void displayMenus() {
        /* ... */ }

    private void placeOrder() {
        /* ... */ }

    private void updateOrder() {
        /* ... */ }

    private void saveDataMenu() {
        /* ... */ }

    private void displayLists() {
        /* ... */ }

    private void handleExitSavePrompt() {
        // giống đoạn cuối trong Main
    }

    private void loop(Runnable action) {
        action.run();
    }

    private int choice2() {
        return Integer.parseInt(inputter.inputAndLoop("nhap so nguyen", Acceptable.INTERGER_VALID));
    }
}
