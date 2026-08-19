import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class digitProject implements ActionListener
{
    public static int step=0;
    public static int computation=0;
    public static int firstnumber=0;
    public static int secondnumber=0;
    public static char operation;
    public static JTextArea textArea;
    public static int target=77;
    public static JLabel targetLabel;
    public static JButton firstnumberbutton;
    public static JButton secondnumberbutton;
    public static void main(String[] args)
    {
        digitProject game= new digitProject();

        int[] values= new int[]{1,2,3,4,5,25};
        //window stuff
        JFrame frame= new JFrame("Digits Game");
        frame.setSize(500,500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //target
        targetLabel=new JLabel("Target:"+target);
        //panels
        JPanel numberPanel= new JPanel();
        JPanel operationPanel= new JPanel();
        JPanel buttonPanel= new JPanel(new BorderLayout());
        JPanel outerPanel=  new JPanel(new BorderLayout());
        //text area
        textArea= new JTextArea();
        //number buttons
        JButton[] buttons= new JButton[6];
        for (int i=0; i<6;i++)
        {
            buttons[i]=new JButton(""+ values[i]);
            numberPanel.add(buttons[i]);
            buttons[i].addActionListener(game);
        }
        //*JButton button1= new JButton("1");
        //JButton button2= new JButton("2");
        //JButton button3= new JButton("3");
        //JButton button4= new JButton("4");
        //JButton button5= new JButton("5");
        //JButton button6= new JButton("6");
        //placing number panel
        //numberPanel.add(button1);
        //numberPanel.add(button2);
        //numberPanel.add(button3);
        //numberPanel.add(button4);
        //numberPanel.add(button5);
        //numberPanel.add(button6);
        //operations buttons
        JButton plus= new JButton("+");
        JButton minus= new JButton("-");
        JButton multiply= new JButton("x");
        JButton divide= new JButton("/");
        //placing buttons
        operationPanel.add(plus);
        operationPanel.add(minus);
        operationPanel.add(multiply);
        operationPanel.add(divide);
        //making the buttons together
        buttonPanel.add(numberPanel, BorderLayout.NORTH);
        buttonPanel.add(operationPanel, BorderLayout.CENTER);
        // action listeners
        //button1.addActionListener(game);
        //button2.addActionListener(game);
        //button3.addActionListener(game);
        //button4.addActionListener(game);
        //button5.addActionListener(game);
        //button6.addActionListener(game);
        plus.addActionListener(game);
        minus.addActionListener(game);
        multiply.addActionListener(game);
        divide.addActionListener(game);




        outerPanel.add(targetLabel, BorderLayout.NORTH);
        outerPanel.add(buttonPanel, BorderLayout.CENTER);
        outerPanel.add(textArea, BorderLayout.SOUTH);

        frame.add(outerPanel);
        frame.setVisible(true);
    }

    public void actionPerformed(ActionEvent e)
    {
        JButton button= (JButton)e.getSource();
        if (step==0)
        {
            firstnumber= Integer.parseInt(button.getText());
            firstnumberbutton= button;
            step=1;
            System.out.print(button.getText());
        }
        else if (step==1)
        {
            operation=button.getText().charAt(0);
            step=2;
            System.out.print(operation);
        }
        else if (step==2)
        {
            firstnumberbutton.setVisible(false);
            secondnumber= Integer.parseInt(button.getText());
            secondnumberbutton=button;
            secondnumberbutton.setVisible(false);
            step=0;
            System.out.print(secondnumber);
            if (operation=='+')
            {
                computation= firstnumber+secondnumber;
            }
            else if (operation=='-')
            {
                computation= firstnumber-secondnumber;
            }
            else if (operation=='x')
            {
                computation= firstnumber*secondnumber;
            }
            else if (operation=='/')
            {
                computation= firstnumber/secondnumber;
            }
            textArea.append(firstnumber+" "+operation+" "+secondnumber+"="+computation+"\n");
            if (computation==target)
            {
                targetLabel.setText("You win!");
                step=3;
            }
            else
            {
                firstnumber=computation;
                step=1;
            }
        }
    }
}
