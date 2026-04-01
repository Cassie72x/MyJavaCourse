package chapter5.section5;
/**
 * 程序5-11：static成员方法的应用
 *
 * @author 邓采幸 20245080902073
 */
public class Circle511 {
    public static final double PI=3.1415926;    //类成员变量

    //构造方法，之所以定义为私有，是因为不希望用new运算符创建实例
    private Circle511(){
        super();
    }
    public static double getArea(double r){
        return PI*r*r;
    }
    public static void main(String[] args){
        System.out.println("半径为10的圆面积是"+Circle511.getArea(10));
        System.out.println("半径为8的圆面积是"+Circle511.getArea(8));
    }
}
