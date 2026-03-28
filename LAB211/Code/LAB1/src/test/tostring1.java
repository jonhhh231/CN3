/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package test;

/**
 *
 * @author dat
 */
public class tostring1 {
    public int id;
    private static tostring1 instance= new tostring1();
    private tostring1(){
        id=0;
    }
   public static tostring1 getInstance(){
       return instance;
   }
   
}
