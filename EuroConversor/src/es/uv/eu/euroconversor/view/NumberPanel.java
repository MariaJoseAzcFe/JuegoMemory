package es.uv.eu.euroconversor.view;

import javax.swing.JButton;
import javax.swing.JPanel;
import java.awt.GridLayout;
import java.awt.event.ActionListener;

public class NumberPanel extends JPanel {
    private JButton[] numberButtons;
   
    
    public NumberPanel() {
        this.setLayout(new GridLayout(3, 4));

        numberButtons = new JButton[12];
        for (int i = 0; i < 11; i++) {
            numberButtons[i] = new JButton(String.valueOf(i));
            this.add(numberButtons[i]);
        }
        
        numberButtons[10] = new JButton(".");
        this.add(numberButtons[10]);
        
        numberButtons[11] = new JButton("C");
        this.add(numberButtons[11]);

        
    }

    public JButton[] getNumberButtons() {
        return numberButtons;
    }
    
    public void setActionListener(ActionListener listener){
        for(JButton button:numberButtons){
            button.addActionListener(listener);
     
        }
    }   
}