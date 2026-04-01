package chapter5.section2;
/**
 * 程序5-2：一个窗口程序
 *
 * @author 邓采幸 20245080902073
 */

import javax.swing.JFrame;

public class FrameDemo {
    public static void main(String[] args) {
        JFrame frm = new JFrame("我的窗口程序");
        frm.setSize(400, 300);
        frm.setVisible(true);
    }
}
