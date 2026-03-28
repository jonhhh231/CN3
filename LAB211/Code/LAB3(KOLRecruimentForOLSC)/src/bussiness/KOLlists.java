/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bussiness;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.text.DecimalFormat;
import java.util.HashMap;
import model.KOL;
import model.KOLlist;

/**
 *
 * @author dat
 */
public class KOLlists extends HashMap<String, KOLlist> {

    private String pathfile;

    public KOLlists() {
        this.pathfile = "./KOLList.csv";
        readFromFile();
    }

    public String getPathfile() {
        return pathfile;
    }

    public void setPathfile(String pathfile) {
        this.pathfile = pathfile;
    }

    public boolean isValidKOLlist(String code) {
        return this.containsKey(code);
    }

    public void readFromFile() {
        File file = new File(pathfile);
        if (!file.exists()) {
            System.out.println("File is not found");
            return;
        }
        try (FileReader fr = new FileReader(file); BufferedReader br = new BufferedReader(fr)) {
            String line = br.readLine();
            while ((line = br.readLine()) != null) {
                this.put(dataToObject(line).getCode(), dataToObject(line));
            }
        } catch (Exception e) {
            System.out.println("Cannot read data from file " + pathfile);
            e.printStackTrace();
        }
    }

    public KOLlist dataToObject(String string) {
        KOLlist x = null;
        String[] tmp = string.split(",", -1);
        x = new KOLlist(tmp[0].trim(), tmp[1].trim(), tmp[2].trim());
        return x;
    }

    public KOLlist searchByCode(String code) {
        if (this.isEmpty()) {
            System.out.println("Data is not loaded yet");
            return null;
        }
        if (this.containsKey(code.toUpperCase())) {
            return this.get(code);
        } else {
            return null;
        }
    }
    
}
