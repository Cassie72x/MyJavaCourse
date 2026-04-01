package chapter5.homework;

/**
 * 作业3： 使用 static 演示静态变量和静态方法（类方法），计算回声测距的程序。
 *
 * @author 邓采幸 20245080902073
 */
public class EchoRanging {
    public static final double SPEED_OF_SOUND = 343.0;

    public static double calcDistance(double echoTime) {
        return echoTime * SPEED_OF_SOUND / 2;
    }
}
