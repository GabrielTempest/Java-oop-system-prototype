package gui.Login.component;

import gui.Login.swing.Button;
import gui.Login.swing.MyPasswordField;
import gui.Login.swing.MyTextField;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import net.miginfocom.swing.MigLayout;

public class PanelLoginAndRegister extends javax.swing.JLayeredPane {

    

	private MyTextField txtRegisterUser;
    private MyTextField txtRegisterEmail;
    private MyPasswordField txtRegisterPass;
    private MyTextField txtLoginEmail;
    private MyPasswordField txtLoginPass;

    // Data storage variables
    private String password;
    private String username;
    private String email;

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getEmail() {
        return email;
    }

    public PanelLoginAndRegister(ActionListener eventRegister, ActionListener eventLogin) {
        initComponents();
        initRegister(eventRegister);
        initLogin(eventLogin);
        login.setVisible(false);
        register.setVisible(true);
    }

    private void initRegister(ActionListener eventRegister) {
        register.setLayout(new MigLayout("wrap", "push[center]push", "push[]25[]10[]10[]25[]push"));
        JLabel label = new JLabel("Create Account");
        label.setFont(new Font("sansserif", 1, 30));
        label.setForeground(new Color(7, 164, 121));
        register.add(label);
        
        // IMPORTANT: Assign to instance variables (no type declaration)
        txtRegisterUser = new MyTextField();
        txtRegisterUser.setPrefixIcon(new ImageIcon(getClass().getResource("/gui/Login/icon/user.png")));
        txtRegisterUser.setHint("Name");
        register.add(txtRegisterUser, "w 60%");
        
        txtRegisterEmail = new MyTextField();
        txtRegisterEmail.setPrefixIcon(new ImageIcon(getClass().getResource("/gui/Login/icon/mail.png")));
        txtRegisterEmail.setHint("Email");
        register.add(txtRegisterEmail, "w 60%");
        
        txtRegisterPass = new MyPasswordField();
        txtRegisterPass.setPrefixIcon(new ImageIcon(getClass().getResource("/gui/Login/icon/pass.png")));
        txtRegisterPass.setHint("Password");
        register.add(txtRegisterPass, "w 60%");
        
        Button cmd = new Button();
        cmd.setBackground(new Color(7, 164, 121));
        cmd.setForeground(new Color(250, 250, 250));
        cmd.setText("SIGN UP");
        register.add(cmd, "w 40%, h 40");
        
        // Single ActionListener: capture values THEN call external handler
        cmd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent ae) {
                // Capture the values first
                username = txtRegisterUser.getText().trim();
                email = txtRegisterEmail.getText().trim();
                password = String.valueOf(txtRegisterPass.getPassword());
                
                // Then trigger the external event
                eventRegister.actionPerformed(ae);
            }
        });
    }

    private void initLogin(ActionListener eventLogin) {
        login.setLayout(new MigLayout("wrap", "push[center]push", "push[]25[]10[]10[]25[]push"));
        JLabel label = new JLabel("Sign In");
        label.setFont(new Font("sansserif", 1, 30));
        label.setForeground(new Color(7, 164, 121));
        login.add(label);
        
        // IMPORTANT: Assign to instance variables (no type declaration)
        txtLoginEmail = new MyTextField();
        txtLoginEmail.setPrefixIcon(new ImageIcon(getClass().getResource("/gui/Login/icon/mail.png")));
        txtLoginEmail.setHint("Email");
        login.add(txtLoginEmail, "w 60%");
        
        txtLoginPass = new MyPasswordField();
        txtLoginPass.setPrefixIcon(new ImageIcon(getClass().getResource("/gui/Login/icon/pass.png")));
        txtLoginPass.setHint("Password");
        login.add(txtLoginPass, "w 60%");
        
        JButton cmdForget = new JButton("Forgot your password ?");
        cmdForget.setForeground(new Color(100, 100, 100));
        cmdForget.setFont(new Font("sansserif", 1, 12));
        cmdForget.setContentAreaFilled(false);
        cmdForget.setCursor(new Cursor(Cursor.HAND_CURSOR));
        login.add(cmdForget);
        
        Button cmd = new Button();
        cmd.setBackground(new Color(7, 164, 121));
        cmd.setForeground(new Color(250, 250, 250));
        cmd.setText("SIGN IN");
        login.add(cmd, "w 40%, h 40");
        
        // Single ActionListener: capture values THEN call external handler
        cmd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent ae) {
                // Capture the values first
                email = txtLoginEmail.getText().trim();
                password = String.valueOf(txtLoginPass.getPassword());
                
                // For login, username should be email
                username = email;
                
                // Then trigger the external event
                eventLogin.actionPerformed(ae);
            }
        });
    }

    public void showRegister(boolean show) {
        if (show) {
            register.setVisible(true);
            login.setVisible(false);
        } else {
            register.setVisible(false);
            login.setVisible(true);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        login = new javax.swing.JPanel();
        register = new javax.swing.JPanel();

        setLayout(new java.awt.CardLayout());

        login.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout loginLayout = new javax.swing.GroupLayout(login);
        login.setLayout(loginLayout);
        loginLayout.setHorizontalGroup(
            loginLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 327, Short.MAX_VALUE)
        );
        loginLayout.setVerticalGroup(
            loginLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        add(login, "card3");

        register.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout registerLayout = new javax.swing.GroupLayout(register);
        register.setLayout(registerLayout);
        registerLayout.setHorizontalGroup(
            registerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 327, Short.MAX_VALUE)
        );
        registerLayout.setVerticalGroup(
            registerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        add(register, "card2");
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel login;
    private javax.swing.JPanel register;
    // End of variables declaration//GEN-END:variables
}
