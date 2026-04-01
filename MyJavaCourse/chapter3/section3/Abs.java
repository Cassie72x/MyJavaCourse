package chapter3.section3;

/**
 * 程序3-2：单分支结构
 *
 * @author 邓采幸 20245080902073
 */
public class Abs {
    public static void main(String[] args) {
        int a = -10;
        if (a < 0)
            a = -a;
        System.out.println("a=" + a);
    }
}
