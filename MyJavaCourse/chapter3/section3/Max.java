package chapter3.section3;

/**
 * 程序3-3：双分支结构
 *
 * @author 邓采幸 20245080902073
 */
public class Max {
    public static void main(String[] args) {
        int a = 10, b = 20;      // 准备两个变量，进行比较大小
        int max = 0;          //定义一个变量，保存两个变量的最大值
        if (a > b) {
            max = a;
        } else {
            max = b;
        }
        System.out.println("max=" + max);
    }
}
