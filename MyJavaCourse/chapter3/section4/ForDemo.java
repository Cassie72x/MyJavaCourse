package chapter3.section4;

/**
 * 程序3-6：一个简单的循环应用
 *
 * @author 邓采幸 20245080902073
 */
public class ForDemo {
    public static void main(String[] args) {
        for (int i = 100; i < 200; i++) {
            if (i % 3 == 0) {
                System.out.print(i + "\t");
            }
        }
        System.out.println("程序结束!");
    }
}
