package chapter4.section4;
/**
 * 程序4-5：Arrays类的应用程序
 *
 * @author 邓采幸 20245080902073
 */

import java.util.Arrays;

public class ArrayDemo {
    public static void main(String[] args) {
        int[] a = {10, 7, 9, 2, 4, 5, 1, 3, 6, 8};
        Arrays.sort(a);                 //对数组a升序排列
        for (int element : a) {             //依次输出排序后的数组每个元素
            System.out.println(element);
        }
        int loc = Arrays.binarySearch(a, 5);
        System.out.println("数值5在下标" + loc + "的位置");
    }
}
