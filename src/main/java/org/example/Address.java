package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@EqualsAndHashCode
public class Address {
    private int streetNo;
    private String street;
    private String city;
    private Province province;
    private String postalCode;

    public enum Province {
        AB, BC, MB, NB, NL, NS, ON, PE, QC, SK
    }

    /**
     * reduces the postal code to a simple string of uppercase letters and numbers
     * Even if we are not supposed to make it, it feels like it makes more sense to add it as a way of speeding up the code
     * @param postalCode the postal code that needs to be reduced
     * @return a slimmed down version of the postal code, it becomes a simple string of capital letters and numbers
     */
    private static String slimDownPostalCode(String postalCode) {
        String slimmedPostalCode = "";
        for (int i = 0; i < postalCode.length(); i++) {
            if (Character.isDigit(postalCode.charAt(i)) || Character.isLetter(postalCode.charAt(i))) {
                slimmedPostalCode += postalCode.charAt(i);
            }
        }
        return slimmedPostalCode.toUpperCase();
    }
    /**
     * checks if a postal code is valid or not
     * @param postalCode the postal code being checked
     * @return if the postal code is valid or not
     */
    public static boolean isPostalCodeValid(String postalCode) {
        postalCode = slimDownPostalCode(postalCode);
        if (postalCode.length() != 6) {
            return false;
        }

        for (int i = 0; i < postalCode.length(); i++) {
            if (i % 2 == 0 && !Character.isLetter(postalCode.charAt(i))) {
                return false;
            }
            if (i % 2 == 1 && !Character.isDigit(postalCode.charAt(i))) {
                return false;
            }
        }
        return true;
    }
    
    public Address(int streetNo, String street, String city, Province province, String postalCode) {
        postalCode = slimDownPostalCode(postalCode);
        if (isPostalCodeValid(postalCode)) {
            this.streetNo = streetNo;
            this.street = street;
            this.city = city;
            this.province = province;
            this.postalCode = postalCode;
        }
        else {
            this.streetNo = -1;
            this.street = null;
            this.city = null;
            this.province = null;
            this.postalCode = null;

        }
    }
}
