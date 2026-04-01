package chapter5.homework;

/**
 * 作业3： 使用 static 演示静态变量和静态方法（类方法），计算回声测距的程序。
 *
 * @author 邓采幸 20245080902073
 */
public class EchoRangingDemo {
    public static void main(String[] args) {
        //直接访问常量
        System.out.println("当前使用的标准声速：" + EchoRanging.SPEED_OF_SOUND + "m/s");
        //示例：回声测距
        double echoTime = 73.0;
        double distance = EchoRanging.calcDistance(echoTime);
        System.out.printf("声音传播 %.1f 秒，距离：%.2f 米\n", echoTime, distance);
    }
}
