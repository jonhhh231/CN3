/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package tool;

/**
 *
 * @author dat
 */
public interface Acceptable {

    public final String KOL_ID = "^(?i)((bt)|(fs)|(bc)|(gm)|(tl))[0-9]{6}$";
    public final String NAME_VALID = "^[a-zA-Z]{1}[a-zA-Z0-9\\s]{5,30}$";
    public final String VIETNAMOBILE_VALID = "^(092|056|058)\\d{7}$";
    public final String MOBIFONE_VALID = "^(089|090|093|07[0|6-9])\\d{7}$";
    public final String VINAPHONE_VALID = "^(088|091|094|08[1-5])\\d{7}$";
    public final String VIETTEL_VALID = "^(086|096|097|098|039|038|037|036|035|034|033|032)\\d{7}$";
    public final String PHONE_VALID = "^0[3-9]\\d{8}$";
    public final String POSITIVE_INT_VALID = "^[0-9]+$";
    public final String DOUBLE_VALID = "^\\d+(\\.\\d+)?$";
    public final String POSITIVE_DOUBLE_VALID = "^[+]?(\\d*\\.\\d+|\\d+)$";
    public final String TABLE_ROW = "---------------------------------------------------------------------------------------------------------------------------\n";
    public final String POSITIVE_NOT_ZERO_INT_VALID = "^[0-9]+$";
    public final String EMAIL_VALID = "^[a-zA-Z0-9]+((?!.*\\.\\.)[._+-a-zA-Z0-9]+)*[a-zA-Z0-9]+@[a-zA-Z0-9]+(-[a-zA-Z0-9]+)*(\\.[a-zA-Z]{2,})+$";
    public final String PL_VALID = "^[a-zA-Z]{1}[a-zA-Z0-9\\s]{3,30}$";
    public final String CHOICE_YES_NO = "^(y|n|Y|N|YES|NO|yes|no)$";

    public static boolean isValid(String data, String pattern) {
        if (data == null || pattern == null) {
            return false;
        }
        return data.matches(pattern);
    }
}
