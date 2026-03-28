/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.io.Serializable;
import java.text.DecimalFormat;

/**
 *
 * @author dat
 */
public class SetMenu implements Serializable {

    private String menuId;
    private String menuName;
    private double price;
    private String ingredients;

    public SetMenu() {
    }

    public SetMenu(String menuId, String menuName, double price, String ingredients) {
        this.menuId = menuId;
        this.menuName = menuName;
        this.price = price;
        this.ingredients = ingredients;
    }

    public String getMenuId() {
        return menuId;
    }

    public void setMenuId(String menuId) {
        this.menuId = menuId;
    }

    public String getMenuName() {
        return menuName;
    }

    public void setMenuName(String menuName) {
        this.menuName = menuName;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getIngredients() {
        return ingredients;
    }

    public void setIngredients(String ingredients) {
        this.ingredients = ingredients;
    }

    /**
     * Dùng decimalFormat để định dạng dấu , ở hàng nghìn append là phương thức
     * để nối thêm 1 chuỗi vào cuối nội dung hiện tại của StringBuilder %-11s
     * (%s là chèn 1 chuỗi %-11s là chèn 1 chuỗi rồi căng trái cho tới khi nào
     * đủ 11 kí tự thì dừng) Ví dụ như "%-11s : %s\n" ,"Code" thì là sao khi
     * chèn chữ Code thì căng trái cho tới khi nào đủ 7 kí tự thì dừng và tiếp
     * sau đó là dấu :
     *
     * @return string
     */
    @Override
    public String toString() {
        DecimalFormat df = new DecimalFormat("#,##0");
        StringBuilder sb = new StringBuilder();
        sb.append("--------------------------------------------------\n");
        sb.append(String.format("%-11s :%s\n", "Code", menuId));
        sb.append(String.format("%-11s :%s\n", "Name", menuName));
        sb.append(String.format("%-11s : %s Vnd\n", "Price", df.format(price)));
        sb.append(String.format("%-11s :\n", "Ingredients"));

        // Split ingredients into lines using '#' and trim
        String[] parts = ingredients.split("#");
        for (String part : parts) {
            sb.append(part.trim()).append("\n");
        }

        return sb.toString();
    }

}
