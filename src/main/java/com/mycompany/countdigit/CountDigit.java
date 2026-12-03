/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.countdigit;

import java.util.Scanner;

/**
 *
 * @author okjun
 */
public class CountDigit 
{
    /** 整数の桁数を返す(符号は数えない)。0 は 1 桁。 */
    public static int countDigits(long n) {
        if (n == 0) return 1;

        // 負数のまま処理する(Long.MIN_VALUE は符号反転するとオーバーフローするため)
        if (n > 0) n = -n;

        int count = 0;
        while (n != 0) {
            n /= 10;
            count++;
        }
        return count;
    }

    /** 整数が入力されるまで再入力を促し、入力された値を返す。 */
    public static long readLong(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);

            if (!sc.hasNextLine()) {
                throw new IllegalStateException("入力が終了しました。");
            }

            String line = sc.nextLine().trim();
            try 
            {
                return Long.parseLong(line);
            }
            catch (NumberFormatException e) 
            {
                System.out.println("整数を入力してください。(例: 12345, -987)");
            }
            catch (Exception e) 
            {
                System.out.println("入力処理でエラーが発生しました: " + e.getMessage());
            }
        }
    }
}
