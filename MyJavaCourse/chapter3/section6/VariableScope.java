package chapter3.section6;

/**
 * 程序3-13:变量的作用域范围
 *
 * @author 邓采幸 20245080902073
 */
public class VariableScope {
    public static void main(String[] args) {
        int i = 10;
        {
            //int i=0;               //错误，因为重复声明变量i
            int k = 10;
            System.out.println("i=" + i);
            System.out.println("k=" + k);
        }
        System.out.println("i=" + i);
    }
}
