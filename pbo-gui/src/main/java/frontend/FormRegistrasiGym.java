package frontend;

import backend.MemberGym;
import backend.MemberController;
import javax.swing.*;
import java.awt.*;

public class FormRegistrasiGym extends JFrame {
    private JTextField txtNama;
    private JTextField txtUsia;
    private JComboBox<String> cmbPaket;
    private JButton btnSave;

    public FormRegistrasiGym() {
        setTitle("Gym Member Registration Form");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        initComponents();
    }

    private void initComponents() {
        JLabel title = new JLabel("GYM REGISTRATION FORM", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));
        add(title, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblNama = new JLabel("Full Name:");
        JLabel lblUsia = new JLabel("Age:");
        JLabel lblPaket = new JLabel("Gym Package:");

        txtNama = new JTextField(20);
        txtUsia = new JTextField(20);
        String[] packageList = {"Monthly", "Yearly", "VIP"};
        cmbPaket = new JComboBox<>(packageList);

        btnSave = new JButton("Save");
        btnSave.setFont(new Font("Arial", Font.BOLD, 14));
        btnSave.addActionListener(e -> saveData());

        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(lblNama, gbc);
        gbc.gridx = 1;
        formPanel.add(txtNama, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(lblUsia, gbc);
        gbc.gridx = 1;
        formPanel.add(txtUsia, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(lblPaket, gbc);
        gbc.gridx = 1;
        formPanel.add(cmbPaket, gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.CENTER;
        formPanel.add(btnSave, gbc);

        add(formPanel, BorderLayout.CENTER);
    }

    private void saveData() {
        try {
            String nama = txtNama.getText();
            int usia = Integer.parseInt(txtUsia.getText());
            String paket = cmbPaket.getSelectedItem().toString();

            MemberGym member = new MemberGym(nama, usia, paket);
            boolean successful = MemberController.saveMember(member);

            if (successful) {
                JOptionPane.showMessageDialog(this, "Data saved successfully!");
            } else {
                JOptionPane.showMessageDialog(this, "Failed to save data!");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Error: " + ex.getMessage(),
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FormRegistrasiGym().setVisible(true));
    }
}