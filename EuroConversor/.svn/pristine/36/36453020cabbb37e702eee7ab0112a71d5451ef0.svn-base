package es.uv.eu.euroconversor.view;

import java.awt.BorderLayout;
import javax.swing.JButton;
import javax.swing.JPanel;
import java.awt.event.ActionListener;
/**
 *
 * @author Maria Jose y Juan Pablo
 */
public class OperationPanel extends JPanel{
    private JButton convertButton;
    
    public OperationPanel(){
        convertButton = new JButton("Convert: ");
        this.setLayout(new BorderLayout());
        this.add(convertButton, BorderLayout.NORTH);
    }
    
    public JButton getConvertButton(){
        return convertButton;
    }
    
    public void setActionListener(ActionListener listener){
        convertButton.addActionListener(listener);
    }
}