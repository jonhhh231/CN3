/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tool;

/**
 *
 * @author dat
 */
public interface Acceptable {

    public final String CUS_ID_VALID = "^[CKGckg]\\d{4}$";
    public final String NAME_VALID = "^[a-zA-Z\\s]{2,25}$";
    public final String VIETNAMOBILE_VALID = "^(092|056|058)\\d{7}$";
    public final String MOBIFONE_VALID = "^(089|090|093|07[0|6-9])\\d{7}$";
    public final String VINAPHONE_VALID = "^(088|091|094|08[1-5])\\d{7}$";
    public final String VIETTEL_VALID = "^(086|096|097|098|039|038|037|036|035|034|033|032)\\d{7}$";
    public final String PHONE_VALID = "^0[3-9]\\d{8}$";
    public final String INTERGER_VALID = "^[1-9]+$";
    public final String POSITIVE_INT_VALID = "^[1-9]\\d";
    public final String DOUBLE_VALID = "^\\d+(\\.\\d+)?$";
    public final String POSITIVE_DOUBLE_VALID = "^[+]?(\\d*\\.\\d+|\\d+)$";
    public final String EMAIL_VALID = "^[a-zA-Z0-9]+((?!.*\\.\\.)[._+-a-zA-Z0-9]+)*[a-zA-Z0-9]+@[a-zA-Z0-9]+(-[a-zA-Z0-9]+)*(\\.[a-zA-Z]{2,})+$";
    public final String TABLE_FORMAT="%-8s | %-25s | %-12s | %-25s\n";
    public final String TABLE_ROW="------------------------------------------------------------------------------------\n";
    public final String ORDER_ID_VALID="^[0-9]{14}";
    public final String MENUID_VALID="^[A-Z0-9]{5}$";
    
    public static boolean isValid(String data, String pattern) {
        if(data==null || pattern == null){
            return false;
        }
        return data.matches(pattern);
    }

}
