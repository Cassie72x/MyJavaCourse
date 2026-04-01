package chapter5.homework;

/**
 * 作业2： 演示 this 局部变量的程序。
 *
 * @author 邓采幸 20245080902073
 */
public class Student {
    private String name;
    private int age;
    private double score;
    private double previousScore;

    public Student(String name, int age, double score) {
        this.name = name;
        this.age = age;
        this.score = score;
        this.previousScore = score;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    // 设置成绩的方法，并记录之前的分数
    public void setScoreWithHistory(double score) {
        this.previousScore = this.score;
        this.score = score;
    }

    public void printInfo() {
        System.out.println("姓名：" + this.name + " 年龄：" + this.age + " 分数：" + this.score);
    }

    public void printScoreChangeInfo() {
        System.out.println("分数已从原来的 " + this.previousScore + " 修改为现在的 " + this.score);
    }
}
