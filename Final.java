import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.awt.event.ActionListener;
import java.awt.event.ItemListener;
import java.awt.event.MouseListener;
import java.awt.event.ItemEvent;
import java.awt.event.ActionEvent;
import java.awt.*;
import javax.swing.*;

public class Final{
    JFrame frame = new JFrame("CrazyTest!");
    JButton button = new JButton("TestUrCraziness");
    Final(){
        frame.getContentPane().add(button);
        frame.setSize(500,500);
        frame.setLayout(null);
        frame.setResizable(true);
        frame.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        frame.setVisible(true);

        button.setBounds(90, 180, 280, 80);
        button.setFocusable(false);
        button.setFont(new Font("Cascadia Code", Font.BOLD | Font.ITALIC, 30));
        /*button.setForeground(Color.black);**/
        button.setBackground(Color.pink);
        button.setOpaque(true);
         
         

        button.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent ae) {
				frame.dispose();
				SwingUtilities.invokeLater(new Runnable() {
                    @Override
                    public void run() {
                        try {
                            new SecondFrame();
                        } catch (SQLException e) {  }
                    }
                });
                
			}
		});
    }
    public static void main(String[] args){
       new Final();
    }
}
class SecondFrame  {
    JFrame frame;
    JLabel label;
    JRadioButton radioButton1,radioButton2,radioButton3,radioButton4,radioButton5;
    JButton button1,button2;
    ButtonGroup optionGroup;
    Connection con;
    PreparedStatement preparedStatement;
    ResultSet resultSet;
    JOptionPane JOptionPane;
    JPanel panel;
    int score=0,cnt=0;
    SecondFrame() throws SQLException{
        frame = new JFrame("Get Started!");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600,600);
        frame.setVisible(true);

        
        label = new JLabel();
        panel = new JPanel();
        radioButton1 = new JRadioButton("A");
        radioButton2 = new JRadioButton("B");
        radioButton3 = new JRadioButton("C");
        radioButton4 = new JRadioButton("D");
        radioButton5 = new JRadioButton("M");
        optionGroup = new ButtonGroup();
        
        button1 = new JButton("Next");
        button2 = new JButton("Submit");
        button2.setVisible(false);

        Font customFont = new Font("Cambria", Font.PLAIN, 20); // Adjust the font size (20 in this case)
        label.setFont(customFont);
        radioButton1.setFont(customFont);
        radioButton2.setFont(customFont);
        radioButton3.setFont(customFont);
        radioButton4.setFont(customFont);
        button1.setFont(customFont);
        button2.setFont(customFont);
        
        panel.setLayout(new BoxLayout(panel, BoxLayout.PAGE_AXIS));


        panel.setBounds(20, 120, 500, 500);
        panel.add(label);
        panel.add(Box.createRigidArea(new Dimension(10,10)));
        panel.add(radioButton1);
        panel.add(Box.createRigidArea(new Dimension(10,10)));
        panel.add(radioButton2);
        panel.add(Box.createRigidArea(new Dimension(10,10)));
        panel.add(radioButton3);
        panel.add(Box.createRigidArea(new Dimension(10,10)));
        panel.add(radioButton4);
        panel.add(Box.createRigidArea(new Dimension(10,10)));
        panel.add(button1);
        panel.add(button2);

        // Add radio buttons to the group
        optionGroup.add(radioButton1);
        optionGroup.add(radioButton2);
        optionGroup.add(radioButton3);
        optionGroup.add(radioButton4);
        
        // Layout
        frame.setLayout(null);
        frame.add(panel);

        // Action listener for the Next button
        button1.addActionListener(new ActionListener() {
             public void actionPerformed(ActionEvent e) {
                loadNextQuestion();
            }
        });
        
        ItemListener radioListener = new ItemListener() {
            public void itemStateChanged (ItemEvent e) {
                if (e.getStateChange() == ItemEvent.SELECTED) {
                    String selectedOption = getSelectedOption();
                    checkAnswer(selectedOption);
                }
            };
        }; 
        radioButton1.addItemListener(radioListener);
        radioButton2.addItemListener(radioListener);
        radioButton3.addItemListener(radioListener);
        radioButton4.addItemListener(radioListener);
            

         button2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                loadNextQuestion();
                showResult();
            }
        });
    
        // Database connection
        try {
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/student", "root", "sravya@2005");
            String query = "SELECT Question, optiona, optionb, optionc, optiond,answer FROM course";
            preparedStatement = con.prepareStatement(query);
            resultSet = preparedStatement.executeQuery();
        } catch (SQLException ex) {}

        // Load the first question initially
        loadNextQuestion();
    }
    private void loadNextQuestion() {
        try {
            optionGroup.clearSelection();
            if (resultSet.next()) {
                if(resultSet.isLast()){
                    button1.setVisible(false);
                    button2.setEnabled(true);
                    button2.setVisible(true);
                }
                String questionText = resultSet.getString("Question");
                String optionA = resultSet.getString("optiona");
                String optionB = resultSet.getString("optionb");
                String optionC = resultSet.getString("optionc");
                String optionD = resultSet.getString("optiond");
                String optionE = resultSet.getString("answer");

                // Display the question and options in the GUI
                label.setText(questionText);
                radioButton1.setText("A. " + optionA);
                radioButton2.setText("B. " + optionB);
                radioButton3.setText("C. " + optionC);
                radioButton4.setText("D. " + optionD);
                radioButton5.setText("M. " + optionE);
                cnt++;
            }
        }catch (SQLException ex) {}
     }
   


    private String getSelectedOption() {
        if (radioButton1.isSelected()) {
            return "A";
        }
        else if (radioButton2.isSelected()) {
            return "B";
        } 
        else if (radioButton3.isSelected()) {
            return "C";
        }
         else if (radioButton4.isSelected()) {
            return "D";
        }
        return null;
    }

     private void checkAnswer(String selectedOption) {
        try {
            String correctAnswer = resultSet.getString("answer");

            // Check if the selected answer is correct
            if (selectedOption!=null && correctAnswer.equals(selectedOption)) {
                score++;
                System.out.println(correctAnswer);
            }
        } catch (SQLException ex) {}
    }
    private void showResult(){
        if(score==0|| score==1 || score ==2 || score==3 || score==4 || score==5){
            JOptionPane.showMessageDialog(frame, "Hey"+"user"+"Your Score: " + score+"\n"+"Better luck next time!!", "Score", JOptionPane.INFORMATION_MESSAGE);
        }
        else if(score==6 || score==7 || score==8 || score==9)
        {
            JOptionPane.showMessageDialog(frame, "Hey"+"user"+"Your Score: " + score+"\n"+"You are a bit closer to achieve full marks!!", "Score", JOptionPane.INFORMATION_MESSAGE);
        }
        else{
            JOptionPane.showMessageDialog(frame, "Hey"+"user"+"Your Score: " + score+"\n"+"Hurrray you reached the target!!!", "Score", JOptionPane.INFORMATION_MESSAGE);
        }
        /*JOptionPane.showMessageDialog(frame, "Hey"+"user"+"Your Score: " + score, "Score", JOptionPane.INFORMATION_MESSAGE);*/
    }
}
