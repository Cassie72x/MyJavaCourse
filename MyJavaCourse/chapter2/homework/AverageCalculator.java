package chapter2.homework;

import java.util.Scanner;

/**
 * 教材53页第8题，通过键盘输入两个整数，计算它们的平均值，保留两位精度并输出结果。
 *
 * @author 邓采幸 20245080902073
 */
public class AverageCalculator {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入第一个整数，按Enter键下一个");
        int x = sc.nextInt();
        System.out.println("请输入第二个整数，按Enter键结束");
        int y = sc.nextInt();
        double average = (double)(x+y)/2;
        System.out.println("平均数为："+String.format("%.2f",average));
        sc.close();
    }
}
