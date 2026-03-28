/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package business;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import model.SetMenu;

/**
 *
 * @author dat
 */
public class SetMenus extends HashMap<String, SetMenu> {

    private final String pathFile;

    public SetMenus() {
        super();
        this.pathFile = "./FeastMenu.csv";
        readFromFile();
    }

    /**
     * kiểm tra xem menuId có tồn tại
     *
     * @param menuId cần tìm
     * @return obj chứa menuId
     */
    public boolean isValidMenuId(String menuId) {
        return this.containsKey(menuId);
    }

    /**
     * show ra màng hình toàn bộ menuList
     */
    public void showMenuList() {
        for (SetMenu i : this.values()) {
            System.out.println(i);
        }
    }

    /**
     * chuyển từ chuỗi thông tin thành object menu
     *
     * @param tam thông tin của menu dưới dạng 1 chuỗi
     * @return obj chưa toàn bộ thông tin của menu
     */
    public SetMenu dataToObject(String tam) {
        SetMenu x = null;
        String[] temp = tam.split(",", -1);
        x = new SetMenu(temp[0], temp[1], Double.parseDouble(temp[2]), temp[3].replaceAll("^\"|\"$", ""));
        return x;
    }

    /**
     * dùng để đọc thông tin từ file và đưa thông tin vào các object
     */
    public void readFromFile() {
        File file = new File(pathFile);
        if(!file.exists()){
            System.out.println("File \"FeastMenu.csv\" is not exist!");
            return;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line = br.readLine();
            while ((line = br.readLine()) != null) {
                this.put(dataToObject(line).getMenuId(), dataToObject(line)); // Nếu bạn dùng Map, hoặc add vào List
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Cannot read data from \"feastMenu.csv\".Please check it.");
            e.printStackTrace();
        }
    }

    /**
     * tìm thông tin của menuID nếu có trả về setmenu tương ứng
     *
     * @param id
     * @return trả về object tìm đươc hoặc null nếu không tìm được
     */
    public SetMenu searchBySetId(String id) {
        if (this.containsKey(id.toUpperCase())) {
            return this.get(id.toUpperCase());
        } else {
            return null;
        }
    }
}
