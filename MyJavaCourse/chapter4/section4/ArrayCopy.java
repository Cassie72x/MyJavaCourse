package chapter4.section4;

/**
 * 程序4-4：数组复制
 *
 * @author 邓采幸 20245080902073
 */
public class ArrayCopy {
    public static void main(String[] args) {
        //原始数组
        int myArray[] = {1, 2, 3, 4, 5, 6};
        //一个更大的数组
        int hold[] = {10, 9, 8, 7, 6, 5, 4, 3, 2, 1};
        //复制myArray数组的所有元素到hold数组，放在hold数组下标0开始的位置
        System.arraycopy(myArray, 0, hold, 0, myArray.length);
    }
}
