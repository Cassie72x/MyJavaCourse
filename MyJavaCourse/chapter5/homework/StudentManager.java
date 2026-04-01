package chapter5.homework;

/**
 * 作业2： 演示 this 局部变量的程序。
 *
 * @author 邓采幸 20245080902073
 */
public class StudentManager {
    public static void main(String[] args) {
        //创建Student对象
        Student stu = new Student("邓采幸", 19, 99.9);
        System.out.println("--- 初始学生信息 ---");
        stu.printInfo();
        System.out.println("--- 修改学生年龄 ---");
        stu.setAge(20);
        stu.printInfo();
        System.out.println("--- 修改学生成绩 ---");
        stu.setScoreWithHistory(100); // 修改学生成绩并记录之前的分数
        stu.printScoreChangeInfo();
        stu.printInfo();
    }
}
