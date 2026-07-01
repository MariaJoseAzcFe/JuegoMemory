/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package es.uv.eu.euroconversor.view;

import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import java.awt.event.ActionListener;

/**
 *
 * @author Maria Jose y Juan Pablo
 */

public class EuroConversorMenu extends JMenuBar{
    private JMenuItem exit;
    private JMenuItem changeRate;
    
    public EuroConversorMenu(){
        JMenu Menu = new JMenu("Calculadora: ");
        exit = new JMenuItem("Salir");
        changeRate = new JMenuItem("Change Rate");
        
        Menu.add(exit);
        Menu.add(changeRate);
        this.add(Menu);
    }
    public JMenuItem getExit(){
        return exit;
    }
    public JMenuItem changeRate(){
        return changeRate;
    }
    
    public void setActionListener(ActionListener listener){
        exit.addActionListener(listener);
        changeRate.addActionListener(listener);
        
    }
}
