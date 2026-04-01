package chapter5.section2;

/**
 * 程序5-1：一个利用Math类产生随机数的程序
 *
 * @author 邓采幸 20245080902073
 */
public class RandomDemo {
    public static void main(String[] args) {
        for (int i = 0; i < 10; i++) {
            //利用random方法产生一个取值范围是0.0~1.0的随机数
            double r = Math.random();
            System.out.println("本次产生");
        }
    }
}
