/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui.AdminUI.swing;


/**
 *
 * @author Dell
 */
public class addButton extends Button{
    public addButton(){
        super();
    }
    
    public addButton(Runnable clickAction){
        addActionListener(e -> {
            if (clickAction != null) {
                clickAction.run();
            }
        });
    }
    
}
