package gui.AdminUI.dialog;


import java.awt.*;
import java.awt.event.ActionEvent;
import javax.swing.*;
import static javax.swing.WindowConstants.DISPOSE_ON_CLOSE;
import javax.swing.border.EmptyBorder;

public class DefaultDialog extends JDialog {
    protected boolean success = false;
    protected JPanel contentPanel;
    protected JPanel buttonPanel;
    protected JButton okButton;
    protected JButton cancelButton;

    public DefaultDialog(JPanel parentPanel, String title) {
        super(getParentFrame(parentPanel), title, true);
        initializeDialog();
        setupUI();
        setupListeners();
    }
    private static Frame getParentFrame(JPanel parentPanel) {
        if (parentPanel == null) {
            return null;
        }
        Window window = SwingUtilities.getWindowAncestor(parentPanel);
        return (window instanceof Frame) ? (Frame) window : null;
    }
    
    private void initializeDialog() {
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setResizable(false);
    }

    protected void setupUI() {
        contentPanel = new JPanel();
        contentPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        contentPanel.setLayout(new BorderLayout());
        
        // Create default form panel (override in subclasses)
        JPanel formPanel = createFormPanel();
        contentPanel.add(formPanel, BorderLayout.CENTER);
        
        // Create button panel
        buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setBorder(new EmptyBorder(5, 10, 10, 10));
        
        okButton = new JButton("OK");
        cancelButton = new JButton("Cancel");
        
        buttonPanel.add(okButton);
        buttonPanel.add(cancelButton);
        
        contentPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        setContentPane(contentPanel);
    }

    protected JPanel createFormPanel() {
        // Default empty panel - override this in subclasses
        JPanel panel = new JPanel(new BorderLayout());
        panel.add(new JLabel("Override createFormPanel() to add your content", SwingConstants.CENTER));
        return panel;
    }

    protected void setupListeners() {
        okButton.addActionListener(e -> onOk());
        cancelButton.addActionListener(e -> onCancel());
        
        // Enter key triggers OK
        getRootPane().setDefaultButton(okButton);
        
        // ESC key triggers Cancel
        InputMap inputMap = getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        ActionMap actionMap = getRootPane().getActionMap();
        
        inputMap.put(KeyStroke.getKeyStroke("ESCAPE"), "cancel");
        actionMap.put("cancel", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                onCancel();
            }
        });
    }

    protected void onOk() {
        if (validateInput()) {
            success = true;
            dispose();
        }
    }

    protected void onCancel() {
        success = false;
        dispose();
    }

    protected boolean validateInput() {
        // Override this in subclasses for validation
        return true;
    }

    public boolean isSuccess() {
        return success;
    }

    public void showDialog() {
        pack();
        setLocationRelativeTo(getParent());
        setVisible(true);
    }
}
