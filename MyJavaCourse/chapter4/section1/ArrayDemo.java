package chapter4.section1;
/**
 * 程序4-1：访问数组元素
 *
 * @author 邓采幸 20245080902073
 */

import java.util.Scanner;

public class ArrayDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] score = new int[5];
        for (int i = 0; i < 5; i++) {
            System.out.printf("请输入第%d/5个整数：", i + 1);
            //这是格式化输出
            score[i] = sc.nextInt();                      //将输入的数值按顺序存放在数组中
        }
        sc.close();
        System.out.print("你输入的整数是：");
        for (int i = 0; i < score.length; i++) {
            System.out.print(score[i] + ",");
        }
    }
}
