package chapter2.section2;

/**
 * 程序2-3：转义字符的应用
 *
 * @author 邓采幸 20245080902073
 */
public class EscapeDemo {
    public static void main(String[] args) {
        System.out.println("这是\u03c0");
        System.out.println("下面的数据输出是按照制表位控制的，每行两个。");
        System.out.println(10 + "\t" + 20 + "\n" + 30 + "\t" + 40 + "\n");
    }
}
