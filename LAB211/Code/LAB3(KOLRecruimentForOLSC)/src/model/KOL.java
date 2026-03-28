/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.io.Serializable;

/**
 *
 * @author dat
 */
public class KOL implements Serializable {

    private String KOLID;
    private String name;
    private String PhoneNum;
    private String Email;
    private String PlatformCode;
    private int follower;
    private int CRR;

    public String getKOLID() {
        return KOLID;
    }

    public void setKOLID(String KOLID) {
        this.KOLID = KOLID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhoneNum() {
        return PhoneNum;
    }

    public void setPhoneNum(String PhoneNum) {
        this.PhoneNum = PhoneNum;
    }

    public String getEmail() {
        return Email;
    }

    public void setEmail(String Email) {
        this.Email = Email;
    }

    public String getPlatformCode() {
        return PlatformCode;
    }

    public void setPlatformCode(String PlatformCode) {
        this.PlatformCode = PlatformCode;
    }

    public int getFollower() {
        return follower;
    }

    public void setFollower(int follower) {
        this.follower = follower;
    }

    public int getCRR() {
        return CRR;
    }

    public void setCRR(int CRR) {
        this.CRR = CRR;
    }

    public KOL(String KOLID, String name, String PhoneNum, String Email, String PlatformCode, int follower, int CRR) {
        this.KOLID = KOLID;
        this.name = name;
        this.PhoneNum = PhoneNum;
        this.Email = Email;
        this.PlatformCode = PlatformCode;
        this.follower = follower;
        this.CRR = CRR;
    }


    
}
