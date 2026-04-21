
import javax.swing.*;
import java.awt.event.*;

public class Calculator extends JFrame implements ActionListener
{
    JTextField t1, t2, result;
    JButton badd, bsub, bmul, bdiv;

    Calculator()
    {
        setTitle("Simple Calculator");

        JLabel l1 = new JLabel("Number 1:");
        JLabel l2 = new JLabel("Number 2:");
        JLabel l3 = new JLabel("Result:");

        t1 = new JTextField();
        t2 = new JTextField();
        result = new JTextField();

        badd = new JButton("Add");
        bsub = new JButton("Subtract");
        bmul = new JButton("Multiply");
        bdiv = new JButton("Divide");

        l1.setBounds(30,30,100,30);
        t1.setBounds(120,30,150,30);

        l2.setBounds(30,70,100,30);
        t2.setBounds(120,70,150,30);

        l3.setBounds(30,110,100,30);
        result.setBounds(120,110,150,30);

        badd.setBounds(30,160,100,30);
        bsub.setBounds(170,160,100,30);
        bmul.setBounds(30,210,100,30);
        bdiv.setBounds(170,210,100,30);

        add(badd); add(bsub); add(bmul); add(bdiv);
        add(l1); add(l2); add(l3);
        add(t1); add(t2); add(result);

        badd.addActionListener(this);
        bsub.addActionListener(this);
        bmul.addActionListener(this);
        bdiv.addActionListener(this);

        setSize(350,320);
        setLayout(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e)
    {
        double a = Double.parseDouble(t1.getText());
        double b = Double.parseDouble(t2.getText());
        double res = 0;

        if(e.getSource()==badd)
            res = a + b;

        if(e.getSource()==bsub)
            res = a - b;

        if(e.getSource()==bmul)
            res = a * b;

        if(e.getSource()==bdiv)
            res = a / b;

        result.setText(String.valueOf(res));
    }

    public static void main(String args[])
    {
        new Calculator();
    }
}