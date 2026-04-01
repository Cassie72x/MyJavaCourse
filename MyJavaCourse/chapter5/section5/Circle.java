package chapter5.section5;

/**
 * 程序5-10：static成员变量的应用
 *
 * @author 邓采幸 20245080902073
 */
public class Circle {
    public static final double PI = 3.1415926;    //类成员变量
    private double r;

    //构造方法
    public Circle(double r) {
        super();
        this.r = r;
    }

    public double getArea() {
        return PI * r * r;
    }

    public static void main(String[] args) {
        Circle cl = new Circle(10);
        System.out.println("cl的面积是" + cl.getArea());
        Circle c2 = new Circle(8);
        System.out.println("c2的面积是" + c2.getArea());
    }
}
