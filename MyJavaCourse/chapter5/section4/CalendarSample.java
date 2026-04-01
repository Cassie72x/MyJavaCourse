package chapter5.section4;
/**
 * 程序5-6：Calendar对象的创建方法
 *
 * @author 邓采幸 20245080902073
 */

import java.util.Calendar;          //引用Calendar这个类

public class CalendarSample {
    public static void main(String[] args) {
        Calendar today = Calendar.getInstance();
        System.out.println(today);
    }
}
