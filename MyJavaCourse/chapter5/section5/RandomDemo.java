package chapter5.section5;
/**
 * 程序5-12：一个使用import static 的程序
 *
 * @author 邓采幸 20245080902073
 */

import static java.lang.Math.random;

public class RandomDemo {
    public static void main(String[] args) {
        for (int i = 0; i < 10; i++) {
            //利用random方法产生一个0.0~1.0的随机数
            double r = random();
            System.out.println("本次产生的随机数是：" + r);
        }
    }
}
