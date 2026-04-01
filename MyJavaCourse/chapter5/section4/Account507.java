package chapter5.section4;

/**
 * 程序5-7：演示this作用的实例
 *
 * @author 邓采幸 20245080902073
 */
public class Account507 {
    private String id;
    private String name;

    //定义构造方法
    public Account507(String id, String name) {
        this.id = id;
        this.name = name;
    }

    //返回对象的姓名
    public String getName() {
        return this.name;
    }

    public static void main(String[] args) {
        Account507 act = new Account507("0701101", "张华");
        System.out.println(act.getName());
    }
}
