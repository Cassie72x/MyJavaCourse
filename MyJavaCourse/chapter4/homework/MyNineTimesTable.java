package chapter4.homework;

/**
 * MyNineTimesTable类用于生成倒置的九九乘法表
 *
 * @auther 邓采幸 20245080902073
 */
public class MyNineTimesTable {
    public static void main(String[] args) {
        int[][] ntt = new int[9][];        //因为可以先确定有9个一维数组
        //第一个双重循环初始化二维数组的每个元素
        for (int row = 9; row >= 1; row--) {       //row控制输出行数
            ntt[9 - row] = new int[row];        //根据行号确定每个一维数组的长度，分配空间
            for (int col = 1; col <= row; col++) {      //内循环初始化当前一堆数组的每个元素
                ntt[9 - row][col - 1] = row * col;
            }
        }
        //第二个双重循环输出九九乘法表
        for (int row = 0; row < ntt.length; row++) {        //row控制输出行数
            for (int col = 0; col < ntt[row].length; col++) {       //每行输出元素数
                System.out.print((9 - row) + "*" + (col + 1) + "=" + ntt[row][col] + "\t");
            }
            System.out.println();
        }
    }
}
