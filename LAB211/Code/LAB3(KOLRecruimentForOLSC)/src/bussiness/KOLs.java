/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bussiness;

import java.text.DecimalFormat;
import java.util.HashMap;
import model.KOL;
import tool.Acceptable;
import tool.Inputter;

/**
 *
 * @author dat
 */
public class KOLs extends HashMap<String, KOL> {

    private String pathfile;
    private KOLlists KOLlists;
    Inputter ip = new Inputter();

    public KOLs(String pathfile, KOLlists KOLlists) {
        this.pathfile = pathfile;
        this.KOLlists = KOLlists;
    }

    public String getPathfile() {
        return pathfile;
    }

    public void setPathfile(String pathfile) {
        this.pathfile = pathfile;
    }

    public KOLlists getKOLlists() {
        return KOLlists;
    }

    public void setKOLlists(KOLlists KOLlists) {
        this.KOLlists = KOLlists;
    }

    public void inputKOL() {
        boolean loop = true;
        String kolid = ip.inputAndLoop("Input KOL ID with 2 character and following by 6 digits ", Acceptable.KOL_ID);
        String name = ip.inputAndLoop("Input KOL name (contain from 5 - 30 chacracter include space) ", Acceptable.NAME_VALID);
        String phone = ip.inputAndLoop("Input phone number ", Acceptable.PHONE_VALID);
        String email = ip.inputAndLoop("Input email ", Acceptable.EMAIL_VALID);
        String platform = "";
        while (loop) {
            platform = ip.inputAndLoop("Input platform ", Acceptable.PL_VALID);
            if (KOLlists.containsKey(platform.toUpperCase())) {
                loop = false;
            } else {
                System.out.println("Platfrom code is not exists ");
                loop = true;
            }
        }
        int follower = Integer.parseInt(ip.inputAndLoop("Input follower count must be positive number ", Acceptable.POSITIVE_NOT_ZERO_INT_VALID));
        int rate = 0;
        if (follower < 1000000) {
            rate = 20;
        } else {
            rate = 25;
        }
        KOL x = new KOL(kolid.toUpperCase(), name, phone, email, platform.toUpperCase(), follower, follower);
        this.put(x.getKOLID(), x);
        System.out.println("Adding successfully");
    }

    public void displayAll() {
        for (KOL value : this.values()) {
            System.out.println(value.toString());
        }
    }

    public void updateKOL(KOL kol) {
        boolean loop = true;
        String name = ip.inputAndLoop("Input KOL name (contain from 5 - 30 chacracter include space) ", Acceptable.NAME_VALID, kol.getName());
        String phone = ip.inputAndLoop("Input phone number ", Acceptable.PHONE_VALID, kol.getPhoneNum());
        String email = ip.inputAndLoop("Input email ", Acceptable.EMAIL_VALID, kol.getEmail());
        String platform = "";
        while (loop) {
            platform = ip.inputAndLoop("Input platform ", Acceptable.PL_VALID, kol.getPlatformCode());
            if (KOLlists.containsKey(platform.toUpperCase())) {
                loop = false;
            } else {
                System.out.println("Platfrom code is not exists ");
                loop = true;
            }
        }
        int follower = Integer.parseInt(ip.inputAndLoop("Input follower count must be positive number ", Acceptable.POSITIVE_NOT_ZERO_INT_VALID, String.valueOf(kol.getFollower())));
        int rate = 0;
        if (follower < 1000000) {
            rate = 20;
        } else {
            rate = 25;
        }
        kol.setEmail(email);
        kol.setFollower(follower);
        kol.setName(name);
        kol.setPlatformCode(platform);
        kol.setPhoneNum(phone);
        kol.setCRR(rate);
        this.put(kol.getKOLID(), kol);
        System.out.println("Update successfully");
    }

    public KOL searKol(String code) {
        if (this.isEmpty()) {
            System.out.println("List is empty");
            return null;
        }
        if (this.containsKey(code)) {
            return this.get(code);
        } else {
            System.out.println("This KOL has not registered yet");
            return null;
        }
    }

    public String toString(KOL kol) {
        DecimalFormat df = new DecimalFormat("#,##0");
        return String.format("%-10s | %-30s | %-12s | %-10s | %10s | %-10d%s", kol.getKOLID(), kol.getName(), kol.getPhoneNum(), KOLlists.searchByCode(kol.getPlatformCode()).getPlastform(), df.format(kol.getFollower()), kol.getCRR(), "%");
    }

    public String stringDelete(KOL kol) {
        StringBuilder sb = new StringBuilder();
        DecimalFormat df = new DecimalFormat("#,##0");
        sb.append("KOL detail:");
        sb.append("-------------------------------------------------");
        sb.append(String.format("%-15s : %s", "KOL ID", kol.getKOLID()));
        sb.append(String.format("%-15s : %s", "Name", kol.getName()));
        sb.append(String.format("%-15s : %s", "Phone", kol.getPhoneNum()));
        sb.append(String.format("%-15s : %s", "Platform", KOLlists.searchByCode(kol.getPlatformCode()).getPlastform()));
        sb.append(String.format("%-15s : %s", "Followers", df.format(kol.getFollower())));
        sb.append(String.format("%-15s : %d%s", "Commission", kol.getCRR(), "%"));
        sb.append("-------------------------------------------------");
        return sb.toString();
    }
    
    public void deleteKOL(String code){
        System.out.println(stringDelete(this.searKol(code)));
        System.out.print("Are you sure to delete this KOL ? [Y/N]: ");
        String choice =ip.inputAndLoop("", Acceptable.CHOICE_YES_NO);
        if(choice.equalsIgnoreCase("y") || choice.equalsIgnoreCase("yes")){
            this.remove(code);
            System.out.println("The KOL has been successfully deleted");
        }
    }
    
}
