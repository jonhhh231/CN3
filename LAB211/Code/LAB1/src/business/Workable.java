/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package business;

import java.util.ArrayList;

/**
 *
 * @author dat
 * @param <T> Kiểu object cần sử dụng các chức năng trong Workable 
 * @param <K>
 */
public interface Workable<T> {
    void addNew(T x);
    void update(T x);
    T searchById(String id);
    void showAll(ArrayList<T> list);
}
