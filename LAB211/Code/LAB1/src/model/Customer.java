/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.io.Serializable;
import java.util.Objects;
import tool.Inputter;

/**
 *
 * @author dat
 */
public class Customer implements Serializable {

    private String id;
    private String name;
    private String phone;
    private String email;

    public Customer() {
    }

    public Customer(String id, String name, String phone, String email) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.email = email;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * nối thông tin trong obj thành 1 chuỗi
     *
     * @return chuỗi thông tin của obj
     */
    @Override
    public String toString() {
        Inputter nl = new Inputter();
        StringBuilder sb = new StringBuilder();
        String newname = nl.layTuCuoi(name) + ", " + nl.layHo(name);
        sb.append(String.format("%-8s | %-25s | %-12s | %-25s", id, newname, phone, email));
        return sb.toString();
    }

    /**
     * tạo mã hashcode cho từng obj
     *
     * @return mã hashcode
     */
    @Override
    public int hashCode() {
        int hash = 7;
        hash = 71 * hash + Objects.hashCode(this.id);
        return hash;
    }

    /**
     * truyền vào giá trị của obj và so sánh các giá trị đó
     *
     * @param obj obj cần kiểm tra
     * @return true nếu trùng thông tin
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Customer other = (Customer) obj;
        return Objects.equals(this.id, other.id) || Objects.equals(this.phone, other.phone);
    }

}
