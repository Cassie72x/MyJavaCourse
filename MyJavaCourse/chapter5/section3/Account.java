package chapter5.section3;

/**
 * 程序5-4：一个添加了方法的类
 *
 * @author 邓采幸 20245080902073
 */
public class Account {
    private String id;
    private String name;
    private int balance;

    public Account(String id, String name, int balance) {
        super();
        this.id = id;
        this.name = name;
        this.balance = balance;
    }

    public void deposit(int amount) {
        this.balance += amount;
        saveToDB();
        return;
    }

    public void withdraw(int amount) {
        this.balance -= amount;
        saveToDB();
    }

    public int getBalance() {
        return this.balance;
    }

    private void saveToDB() {
        //省略保存操作到数据库的代码
    }

    public static void main(String[] args) {
        Account a = new Account("001", "鲁宁", 1000);
        a.withdraw(100);
        a.deposit(150);
        System.out.println(a.getBalance());
    }
}
