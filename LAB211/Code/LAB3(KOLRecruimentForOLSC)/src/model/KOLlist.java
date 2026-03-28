/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author dat
 */
public class KOLlist {
    private String code;
    private String plastform;
    private String Description;

    public KOLlist() {
    }

    public KOLlist(String code, String plastform, String Description) {
        this.code = code;
        this.plastform = plastform;
        this.Description = Description;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getPlastform() {
        return plastform;
    }

    public void setPlastform(String plastform) {
        this.plastform = plastform;
    }

    public String getDescription() {
        return Description;
    }

    public void setDescription(String Description) {
        this.Description = Description;
    }
    
    
}
