
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SimpleUI extends JFrame implements ActionListener {
    // declare component
    JLabel l1, l2, l3;
    JTextField t1, t2;
    JButton b1, b2, b3;

    // function to define component
    public SimpleUI() {
        // set component

        l1 = new JLabel("Enter String:");
        l2 = new JLabel("Result:");
        l3 = new JLabel("Simple GUI Using Swing");
        t1 = new JTextField(20);
        t2 = new JTextField(20);
        b1 = new JButton("Check Palindrome!");
        b2 = new JButton("Find Reverse!");
        b3 = new JButton("Find Vowels!");

        // set bounds
        setSize(800, 800);
        setVisible(true);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        l3.setBounds(300, 50, 200, 20);
        l1.setBounds(200, 100, 100, 20);
        l2.setBounds(200, 150, 100, 20);
        t1.setBounds(300, 100, 150, 20);
        t2.setBounds(300, 150, 150, 20);
        b1.setBounds(200, 200, 150, 30);
        b2.setBounds(350, 200, 150, 30);
        b3.setBounds(500, 200, 150, 30);

        // add on frame
        add(l1);
        add(l2);
        add(l3);
        add(t1);
        add(t2);
        add(b1);
        add(b2);
        add(b3);

        // adding action listener
        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
    }

    // override function
    @Override
    public void actionPerformed(ActionEvent e) {
        String string = t1.getText();
        String reverse = "";

        //to check palindrome
        if (e.getSource() == b1) {
            for (int i = string.length() - 1; i >= 0; i--) {
                reverse = reverse + string.charAt(i);
            }
            if (string.equalsIgnoreCase(reverse)) {
                t2.setText("Palindrome string");
            }
            else{
                t2.setText("Not Palindrome string");
            }
        }

        //to find reverse
        if (e.getSource() == b2) {
            for (int i = string.length() - 1; i >= 0; i--) {
                reverse = reverse + string.charAt(i);
            }
            t2.setText(reverse);
        }

        //to find vowel count
        if (e.getSource() == b3) {
            int vowelCount = 0;
            for (int i = 0; i < string.length(); i++) {
                char ch = string.charAt(i);
                if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                    vowelCount = vowelCount+ 1;
                }
            }
            t2.setText(Integer.toString(vowelCount));
        }
    }

    // main function
    public static void main(String[] args) {
        SimpleUI A = new SimpleUI();
    }
}
