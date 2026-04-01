package chapter3.homework;

/**
 * 斐波那契数列，求斐波那契数列中第n个元素的值是多少？
 *
 * @author 作者姓名 邓采幸 20245080902073
 */
public class Fibonacci {
    public static void main(String[] args) {
        int num = 2073;
        int n = num % 50;
        int F1 = 1;
        int F2 = 1;
        int last = 0;       //初始化变量last
        for (int i = 3;i <= n;i++) {
            last = F1 + F2;
            F1 = F2;
            F2 = last;
        }
        System.out.println("第"+n+"个元素是："+last);
    }
}
