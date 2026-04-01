package chapter2.section4;

/**
 * 程序2-6：字符串的比较
 *
 * @author 邓采幸 20245080902073
 */
public class StringDemo {
    public static void main(String[] args) {
        String s1 = "Moring!";
        String s2 = "moring!";
        boolean eq = s1.equals(s2);
        System.out.println("\"Moring\".equals(\"moring\")结果是" + eq);
        int res = s1.compareTo(s2);
        System.out.println("\"Moring\".compareTo(\"moring\")结果是" + res);
    }
}
