package chapter3.homework;

/**
 * 乘法表，使用双重循环结构打印一个 从多到少 的九九乘法表
 *
 * @author 作者姓名 邓采幸 20245080902073
 */
public class MultiplicationTable {
    public static void main(String[] args) {
        for (int row = 9; row >= 1; row--) {      //row控制输出行数
            for (int col = 1; col <= row; col++) {  //每行输出的个数等于所在的行数
                System.out.print(col + "*" + row + "=" + col * row + "\t");
            }
            System.out.println();
        }
    }
}
