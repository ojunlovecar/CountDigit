/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.countdigit;

import static com.mycompany.countdigit.CountDigit.*;
import java.util.Scanner;

/**
 *
 * @author okjun
 */
public class CountDigitMain {

    public static void main(String[] args) 
    {
        try (Scanner sc = new Scanner(System.in)) {
            long n = readLong(sc, "整数を入力してください: ");
            System.out.println(n + " の桁数は " + countDigits(n) + " です。");
        }
    }
}
