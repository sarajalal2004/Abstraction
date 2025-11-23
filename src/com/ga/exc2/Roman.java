package com.ga.exc2;

public class Roman {
    public static String intToRoman(int value) {
        // Here, we're returning an empty string, but you need to build your
        // algorithm and return a String data type accordingly.
        String stringValue =  String.valueOf(value);
        String newString = "";
        for(int i = 0; i < stringValue.length(); i++){
            newString += charToRoman(stringValue.charAt(i), stringValue.length() - i);
        }
        return newString;
    }

    public static String charToRoman(char c, int depth){
        int value = Character.getNumericValue(c);
        String charRoman = "";
        if(value == 4){
            if(depth == 1)
                charRoman = "IV";
            else if (depth == 2)
                charRoman = "XL";
            else if (depth == 3)
                charRoman = "CD";
        } else if (value == 9) {
            if(depth == 1)
                charRoman = "IX";
            else if (depth == 2)
                charRoman = "XC";
            else if (depth == 3)
                charRoman = "CM";
        } else {
            if (depth == 1) {
                while (value > 0) {
                    if (value >= 5) {
                        charRoman += "V";
                        value -= 5;
                    } else {
                        charRoman += "I";
                        value -= 1;
                    }
                }
            } else if (depth == 2) {
                while (value > 0) {
                    if (value >= 5) {
                        charRoman += "L";
                        value -= 5;
                    } else {
                        charRoman += "X";
                        value -= 1;
                    }
                }
            } else if (depth == 3) {
                while (value > 0) {
                    if (value >= 5) {
                        charRoman += "D";
                        value -= 5;
                    } else {
                        charRoman += "C";
                        value -= 1;
                    }
                }
            } else if (depth >= 4) {
                while (value > 0) {
                    charRoman += "M";
                    value -= 1;
                }
            }
        }
        return charRoman;
    }

    public static void main(String[] args) {
        System.out.println(intToRoman(3));
        System.out.println(intToRoman(4));
        System.out.println(intToRoman(9));
        System.out.println(intToRoman(58));
        System.out.println(intToRoman(1994));
    }
}
