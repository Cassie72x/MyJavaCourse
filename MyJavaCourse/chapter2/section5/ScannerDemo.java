package chapter2.section5;
/**
 * 程序2-7：利用Scanner类实现键盘输入
 *
 * @author 邓采幸 20245080902073
 */

import java.util.Scanner;

public class ScannerDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个整数，按Enter键结束");
        int num = sc.nextInt();
        System.out.println("你输入了一个：" + num);
        System.out.println("请输入一个字符串，按Enter键结束");
        String s = sc.next();
        System.out.println("你输入了字符串：" + s);
        sc.close();
    }
}
