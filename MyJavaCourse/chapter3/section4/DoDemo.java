package chapter3.section4;

/**
 * 程序3-9：用do语句输出50个能被3整除的数
 *
 * @author 邓采幸 20245080902073
 */
public class DoDemo {
    public static void main(String[] args) {
        int count = 0;
        int i = 100;
        do {
            if (i % 3 == 0) {
                count++;
                System.out.print(i + "\t");
            }
            i++;                            //设置每次循环变量i增加1
        } while (count < 50);
        System.out.println("程序结束!");
    }
}
