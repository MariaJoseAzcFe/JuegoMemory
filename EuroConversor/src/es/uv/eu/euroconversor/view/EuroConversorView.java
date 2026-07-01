package es.uv.eu.euroconversor.view;

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JFrame;
import java.awt.GridLayout;
import java.awt.BorderLayout;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

public class EuroConversorView extends JFrame {
  
    private DisplayPanel displayPanel;
    private NumberPanel numberPanel;
    private OperationPanel operationPanel;
    private ClearPanel clearPanel;
    private EuroConversorMenu menu;

    public EuroConversorView() {
        super("Euro Conversor");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(400, 500);
        this.setLayout(new BorderLayout());

        displayPanel = new DisplayPanel();
        numberPanel = new NumberPanel();
        operationPanel = new OperationPanel();
        clearPanel = new ClearPanel();
        menu = new EuroConversorMenu();

        this.setJMenuBar(menu);
        this.add(displayPanel, BorderLayout.NORTH);
        this.add(numberPanel, BorderLayout.CENTER);
        this.add(operationPanel, BorderLayout.EAST);
        this.add(clearPanel, BorderLayout.SOUTH);
        
        this.setVisible(true);
    }
    /*
    public static void main(String[] args) {
       
        EuroConversorView view = new EuroConversorView();
        view.setSize(100,100);
        view.setVisible(true);
        
    }
    */
    
    public void setActionListener(ActionListener listener) {
   
    numberPanel.setActionListener(listener);
    operationPanel.setActionListener(listener);
    clearPanel.setActionListener(listener);
    menu.setActionListener(listener);
    
   
}
    public String ObtenerTexto(){
        return displayPanel.getDisplayText();
    }
            
    public void MostrarResultado( String d) {
       displayPanel.setDisplayText(d);
    }
    public String mostrarInputDialog() {
        return JOptionPane.showInputDialog(this,"Enter new exchange rate:", "Exchange Rate", JOptionPane.PLAIN_MESSAGE);
    }
    public void ActualizarRate(String newrate){
        displayPanel.setRateText(newrate);
    }
}