package com.ht.feignapi.util;

public class DesensitizationUtils {


    // 姓名脱敏方法
    public static String desensitizeName(String name) {
        if (name == null || name.isEmpty()) {
            return name;
        }

        String surname = name.substring(0, 1);
        String endName = name.substring(name.length()-1);
        StringBuilder sb = new StringBuilder();
        sb.append(surname);
        if (name.length()>=2){
            for (int i = 1; i < name.length()-1; i++) {
                sb.append("*");
            }
            sb.append(endName);
        }else {
            sb.append("*");
        }

        return sb.toString();
    }

    // 卡号脱敏方法
    public static String desensitizeCardNumber(String cardNumber) {
        if (cardNumber == null || cardNumber.isEmpty()) {
            return cardNumber;
        }

        int length = cardNumber.length();
        if (length <= 10) {
            if (length<=4){
                return cardNumber;
            }
            String substring = cardNumber.substring(0, 4);
            for (int i = 0; i < cardNumber.length()-4; i++) {
                substring = substring + "*";
            }
            return substring;
        }

        String prefix = cardNumber.substring(0, 6);
        String suffix = cardNumber.substring(length - 4);
        StringBuilder sb = new StringBuilder();
        sb.append(prefix);

        for (int i = 0; i < length - 10; i++) {
            sb.append("*");
        }

        sb.append(suffix);
        return sb.toString();
    }

    public static void main(String[] args) {
        String name = "张阿达是的";
        String cardNumber = "1234";

        String desensitizedName = DesensitizationUtils.desensitizeName(name);
        String desensitizedCardNumber = DesensitizationUtils.desensitizeCardNumber(cardNumber);

        System.out.println("脱敏后的姓名： " + desensitizedName);
        System.out.println("脱敏后的卡号： " + desensitizedCardNumber);


    }
}
