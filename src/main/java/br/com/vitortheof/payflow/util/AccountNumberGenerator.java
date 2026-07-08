package br.com.vitortheof.payflow.util;

import java.util.Random;

public class AccountNumberGenerator {

    public static String generate(){
        Random random = new Random();

        int number = 100000 + random.nextInt(900000);
        int digit = random.nextInt(10);
        return String.format("%d-%d", number, digit);
    }
}
