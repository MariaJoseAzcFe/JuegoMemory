package es.uv.eu.euroconversor.view;


import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;
/**
 *
 * @author María José Azcarate Ferrando y Juan Pablo Gómez Rodríguez
 */
public class DisplayPanel extends JPanel{
    private JLabel displayLabel;
    private JLabel rateLabel;//Para el exchange rate
    
    public DisplayPanel(){
        displayLabel = new JLabel("0");//Para la parte más grande
        rateLabel = new JLabel("Exchange rate: 1.0");//Para el texto de abajo
        this.setLayout(new BorderLayout());
        this.add(displayLabel, BorderLayout.NORTH);
        this.add(rateLabel, BorderLayout.SOUTH);
    }
    public void setDisplayText(String texto){
        displayLabel.setText(texto);
    } 
    public void setRateText(String texto){
        rateLabel.setText("Exchange rate: " + texto);
    }
    public String getDisplayText() {
        return displayLabel.getText();
    }
}
