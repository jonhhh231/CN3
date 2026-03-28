/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

/**
 *
 * @author dat
 */
public class Guest implements Serializable{
    private String gusID;
    private String gusName;
    private Date gusBirthDate;
    private String gusGender;
    private String gusPhone;
    private String gusRoomID;
    private int numOfRentalDate;
    private Date startDate;
    private String gusCo_tenant;

    public Guest(String gusID, String gusName, Date gusBirthDate, String gusGender, String gusPhone, String gusRoomID, int numOfRentalDate, Date startDate, String gusCo_tenant) {
        this.gusID = gusID;
        this.gusName = gusName;
        this.gusBirthDate = gusBirthDate;
        this.gusGender = gusGender;
        this.gusPhone = gusPhone;
        this.gusRoomID = gusRoomID;
        this.numOfRentalDate = numOfRentalDate;
        this.startDate = startDate;
        this.gusCo_tenant = gusCo_tenant;
    }

    public Guest() {
    }

    public String getGusID() {
        return gusID;
    }

    public void setGusID(String gusID) {
        this.gusID = gusID;
    }

    public String getGusName() {
        return gusName;
    }

    public void setGusName(String gusName) {
        this.gusName = gusName;
    }

    public Date getGusBirthDate() {
        return gusBirthDate;
    }

    public void setGusBirthDate(Date gusBirthDate) {
        this.gusBirthDate = gusBirthDate;
    }

    public String getGusGender() {
        return gusGender;
    }

    public void setGusGender(String gusGender) {
        this.gusGender = gusGender;
    }

    public String getGusPhone() {
        return gusPhone;
    }

    public void setGusPhone(String gusPhone) {
        this.gusPhone = gusPhone;
    }

    public String getGusRoomID() {
        return gusRoomID;
    }

    public void setGusRoomID(String gusRoomID) {
        this.gusRoomID = gusRoomID;
    }

    public int getNumOfRentalDate() {
        return numOfRentalDate;
    }

    public void setNumOfRentalDate(int numOfRentalDate) {
        this.numOfRentalDate = numOfRentalDate;
    }

    public Date getStartDate() {
        return startDate;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public String getGusCo_tenant() {
        return gusCo_tenant;
    }

    public void setGusCo_tenant(String gusCo_tenant) {
        this.gusCo_tenant = gusCo_tenant;
    }

    @Override
    public String toString() {
        return "Guest{" + "gusID=" + gusID + ", gusName=" + gusName + ", gusBirthDate=" + gusBirthDate + ", gusGender=" + gusGender + ", gusPhone=" + gusPhone + ", gusRoomID=" + gusRoomID + ", numOfRentalDate=" + numOfRentalDate + ", startDate=" + startDate + ", gusCo_tenant=" + gusCo_tenant + '}';
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 71 * hash + Objects.hashCode(this.gusID);
        hash = 71 * hash + Objects.hashCode(this.gusPhone);
        return hash;
    }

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
        final Guest other = (Guest) obj;
        return Objects.equals(this.gusPhone, other.gusPhone) || Objects.equals(this.gusID, other.gusID);
    }
    
    
}
