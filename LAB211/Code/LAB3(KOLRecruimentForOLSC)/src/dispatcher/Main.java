/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dispatcher;

import bussiness.KOLlists;
import bussiness.KOLs;
import tool.Acceptable;
import tool.Inputter;

/**
 *
 * @author dat
 */
public class Main {

    public static void main(String[] args) {
        KOLlists kolists = new KOLlists();
        KOLs kols= new KOLs("path", kolists);
        kols.inputKOL();
        kols.displayAll();
    }

}
