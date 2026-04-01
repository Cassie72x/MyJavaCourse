package chapter2.section1;

/**
 * 练习程序，计算长方形的面积和周长，并打印输出。
 *
 * @author 邓采幸 20245080902073
 */
public class ComputeRect {
    public static void main(String[] args) {
        int height = 20, width = 73, C, S;
        C = (height + width) * 2;
        S = height * width;
        System.out.println("C=" + C);
        System.out.println("S=" + S);
    }
}
