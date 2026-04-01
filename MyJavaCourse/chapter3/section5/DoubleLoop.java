package chapter3.section5;

/**
 * 程序3-12：双重循环结构
 *
 * @author 邓采幸 20245080902073
 */
public class DoubleLoop {
    public static void main(String[] args) {
        for (int row = 1; row <= 9; row++) {      //row控制输出行数
            for (int col = 1; col <= row; col++) {  //每行输出的个数等于所在的行数
                System.out.print(row + "*" + col + "=" + row * col + "\t");
            }
            System.out.println();
        }
    }
}
