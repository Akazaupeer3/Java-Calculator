import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.util.Arrays;
import javax.swing.border.LineBorder;

public class Calculator {
    int borderWith = 360;
    int borderHeight = 540;

    String A = "0";
    String B = null;
    String operator = null;

    Color customlightGray = new Color(212, 212, 210);
    Color customDarkGray = new Color(80, 80, 80);
    Color customBlack = new Color(28, 28, 28);
    Color customOrange = new Color(255, 149, 0);

    String [] buttonValues = {
        "AC","+/-","%","÷",
        "7","8","9","×", 
        "4","5","6","-",
        "1","2","3","+",
        "0",".","√","="
    }; 
    String [] rightSymbol = {
        "÷","×","-","+","="
    };
    String [] topLeftSymbol = {
        "AC","+/-","%" 
    };

    JFrame frame=new JFrame("Calculator");
    JLabel displayLabel = new JLabel();
    JPanel displayPanel = new JPanel();
    JPanel buttonPanel   = new JPanel();
    
    Calculator(){
        frame.setSize(borderWith, borderHeight);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());

        displayLabel.setBackground(customBlack);
        displayLabel.setForeground(Color.WHITE);
        displayLabel.setFont(new Font("Arial",Font.PLAIN,80));
        displayLabel.setHorizontalAlignment(JLabel.RIGHT);
        displayLabel.setText("0");
        displayLabel.setOpaque(true);
        
        displayPanel.setLayout(new BorderLayout());
        displayPanel.setBackground(customBlack);
        displayPanel.add(displayLabel);
        frame.add(displayPanel,BorderLayout.NORTH);
        buttonPanel.setLayout(new GridLayout(5,4));
        buttonPanel.setBackground(customBlack);
        frame.add(buttonPanel);

        for(int i = 0; i < buttonValues.length; i++){
            JButton button = new JButton(buttonValues[i]);
            
            String buttonVal = buttonValues[i];
            
            button.setFont(new Font("Arial", Font.PLAIN, 30));
            button.setText(buttonVal);
            button.setFocusPainted(false);
            button.setBorder(new LineBorder(customBlack));
            if(Arrays.asList(rightSymbol).contains(buttonVal)){
                button.setForeground(customBlack);
                button.setBackground(customlightGray);
            }
            else if(Arrays.asList(topLeftSymbol).contains(buttonVal)){
                button.setForeground(Color.WHITE);
                button.setBackground(customOrange);
            }
            else{
                button.setForeground(Color.WHITE);
                button.setBackground(customDarkGray);
            }
            buttonPanel.add(button);
            
            button.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e){
                    JButton clickedButton = (JButton) e.getSource();
                    String buttonText = clickedButton.getText();
                  
                    if(Arrays.asList(rightSymbol).contains(buttonText)){
                        if(buttonText.equals("=")){
                            if(A != null && operator != null){
                                B = displayLabel.getText();
                                double numA = Double.parseDouble(A);
                                double numB = Double.parseDouble(B);

                                String result = "";
                                if(operator.equals("+")){
                                    result = removeZeroAfterDecimal(numA + numB);
                                }else if(operator.equals("-")){
                                    result = removeZeroAfterDecimal(numA - numB);
                                }else if(operator.equals("×")){
                                    result = removeZeroAfterDecimal(numA * numB);
                                }else if(operator.equals("÷")){
                                    result = removeZeroAfterDecimal(numA / numB);
                                }
                                displayLabel.setText(result);
                                A = "0";
                                B = null;
                                operator = null;
                            }    
                            
                        }else if ("+-÷×".contains(buttonText)){
                            A = displayLabel.getText();
                            displayLabel.setText("0");
                            B = "0";
                            operator = buttonText;
                            
                        }

                    }else if (Arrays.asList(topLeftSymbol).contains(buttonText)){
                        if(buttonText.equals("AC")){
                            clearAll();
                        }else if(buttonText.equals("+/-")){
                            Double num = Double.parseDouble(displayLabel.getText());
                            num = num * -1;
                            displayLabel.setText(removeZeroAfterDecimal(num));

                        }else if(buttonText.equals("%")){
                            Double num = Double.parseDouble(displayLabel.getText());
                            num = num / 100;
                            displayLabel.setText(removeZeroAfterDecimal(num));

                        }
                    
                    }else {
                        if(buttonText.equals("√")){
                            double num = Double.parseDouble(displayLabel.getText());
                            displayLabel.setText(removeZeroAfterDecimal(Math.sqrt(num)));
                        }else if(buttonText.contains(".")){

                            if(!displayLabel.getText().contains(".")){

                               displayLabel.setText(displayLabel.getText() + buttonText); 
                            }
                        }else if ("0123456789".contains(buttonText)){

                            if(displayLabel.getText().equals("0")){

                                displayLabel.setText(buttonText);
                            }else {
                                displayLabel.setText(displayLabel.getText() + buttonText);
                            }
                        }
                    }
                }
            });
        }


        frame.setVisible(true);
    
    }

    void clearAll(){
        displayLabel.setText("0");
        A = "0";
        B = null;
        operator = null;
    }

    String removeZeroAfterDecimal(Double num){
        if(num % 1 == 0){
            return Integer.toString(num.intValue());
        }else{
            return Double.toString(num);
        }
    }

}
