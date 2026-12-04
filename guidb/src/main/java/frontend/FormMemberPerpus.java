package frontend;

import backend.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class FormMemberPerpus extends JFrame {
    private JTextField txtName, txtAddress, txtHp, txtEmail, txtTanggal;
    private JComboBox<String> cmbType, cmbStatus;
    private JTable table;
    private DefaultTableModel model;
    private int idSelected = -1;

    public FormMemberPerpus() {
        setTitle("Library Member Form");
        setSize(850, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        initComponents();
        loadData();
    }

    private void initComponents() {
        JLabel lblName = new JLabel("Name");
        JLabel lblAddress = new JLabel("Address");
        JLabel lblHp = new JLabel("No HP");
        JLabel lblType = new JLabel("Member Type");
        JLabel lblEmail = new JLabel("Email");
        JLabel lblTanggal = new JLabel("Tanggal Daftar (YYYY-MM-DD)");
        JLabel lblStatus = new JLabel("Status");

        txtName = new JTextField();
        txtAddress = new JTextField();
        txtHp = new JTextField();
        cmbType = new JComboBox<>(new String[]{"Regular", "Premium", "VIP"});
        txtEmail = new JTextField();
        txtTanggal = new JTextField(LocalDate.now().toString()); // Default tanggal hari ini
        cmbStatus = new JComboBox<>(new String[]{"On", "Inactive"});

        JButton btnSave = new JButton("Save");
        JButton btnUpdate = new JButton("Update");
        JButton btnDelete = new JButton("Delete");
        JButton btnReset = new JButton("Reset");

        btnSave.addActionListener(e -> store());
        btnUpdate.addActionListener(e -> update());
        btnDelete.addActionListener(e -> delete());
        btnReset.addActionListener(e -> resetForm());

        model = new DefaultTableModel(
            new String[]{"ID", "Name", "Address", "No HP", "Type", "Email", "Tanggal Daftar", "Status"}, 0
        );
        table = new JTable(model);

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() != -1) {
                isiForm();
            }
        });

        JPanel form = new JPanel(new GridLayout(7, 2, 10, 8));
        form.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        form.add(lblName); form.add(txtName);
        form.add(lblAddress); form.add(txtAddress);
        form.add(lblHp); form.add(txtHp);
        form.add(lblType); form.add(cmbType);
        form.add(lblEmail); form.add(txtEmail);
        form.add(lblTanggal); form.add(txtTanggal);
        form.add(lblStatus); form.add(cmbStatus);

        JPanel button = new JPanel();
        button.add(btnSave);
        button.add(btnUpdate);
        button.add(btnDelete);
        button.add(btnReset);

        add(form, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(button, BorderLayout.SOUTH);
    }

    private boolean validateInput() {
        String name = txtName.getText().trim();
        String address = txtAddress.getText().trim();
        String hp = txtHp.getText().trim();
        String email = txtEmail.getText().trim();
        String tanggal = txtTanggal.getText().trim();

        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Name must not be blank!", "Validation Error", JOptionPane.ERROR_MESSAGE);
            txtName.requestFocus();
            return false;
        }
        if (address.length() < 10) {
            JOptionPane.showMessageDialog(this, "Address must be at least 10 characters!", "Validation Error", JOptionPane.ERROR_MESSAGE);
            txtAddress.requestFocus();
            return false;
        }
        if (hp.isEmpty() || !hp.matches("\\d+")) {
            JOptionPane.showMessageDialog(this, "Phone number must be numeric (digits only)!", "Validation Error", JOptionPane.ERROR_MESSAGE);
            txtHp.requestFocus();
            return false;
        }
        if (email.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Email must not be blank!", "Validation Error", JOptionPane.ERROR_MESSAGE);
            txtEmail.requestFocus();
            return false;
        }
        try {
            java.sql.Date.valueOf(tanggal);
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, "Date format must be YYYY-MM-DD!", "Validation Error", JOptionPane.ERROR_MESSAGE);
            txtTanggal.requestFocus();
            return false;
        }
        return true;
    }

    private void loadData() {
        model.setRowCount(0);
        ArrayList<Member> list = MemberController.getAll();
        for (Member m : list) {
            model.addRow(new Object[]{
                m.getId(), m.getName(), m.getAddress(), m.getNoHp(),
                m.getTypeMember(), m.getEmail(), m.getTanggalDaftar(), m.getStatus()
            });
        }
    }

    private void store() {
        if (!validateInput()) return;

        Member m = new Member(
            txtName.getText().trim(),
            txtAddress.getText().trim(),
            txtHp.getText().trim(),
            cmbType.getSelectedItem().toString(),
            txtEmail.getText().trim(),
            txtTanggal.getText().trim(),
            cmbStatus.getSelectedItem().toString()
        );
        if (MemberController.add(m)) {
            JOptionPane.showMessageDialog(this, "Successfully saved");
            loadData();
            resetForm();
        }
    }

    private void update() {
        if (idSelected == -1) {
            JOptionPane.showMessageDialog(this, "Select data first");
            return;
        }
        if (!validateInput()) return;

        Member m = new Member(
            idSelected,
            txtName.getText().trim(),
            txtAddress.getText().trim(),
            txtHp.getText().trim(),
            cmbType.getSelectedItem().toString(),
            txtEmail.getText().trim(),
            txtTanggal.getText().trim(),
            cmbStatus.getSelectedItem().toString()
        );
        if (MemberController.update(m)) {
            JOptionPane.showMessageDialog(this, "Successfully updated");
            loadData();
            resetForm();
        }
    }

    private void delete() {
        if (idSelected == -1) {
            JOptionPane.showMessageDialog(this, "Select data first");
            return;
        }
        if (MemberController.delete(idSelected)) {
            JOptionPane.showMessageDialog(this, "Successfully deleted");
            loadData();
            resetForm();
        }
    }

    private void isiForm() {
        int row = table.getSelectedRow();
        idSelected = Integer.parseInt(model.getValueAt(row, 0).toString());
        txtName.setText(model.getValueAt(row, 1).toString());
        txtAddress.setText(model.getValueAt(row, 2).toString());
        txtHp.setText(model.getValueAt(row, 3).toString());
        cmbType.setSelectedItem(model.getValueAt(row, 4).toString());
        txtEmail.setText(model.getValueAt(row, 5).toString());
        txtTanggal.setText(model.getValueAt(row, 6).toString());
        cmbStatus.setSelectedItem(model.getValueAt(row, 7).toString());
    }

    private void resetForm() {
        txtName.setText("");
        txtAddress.setText("");
        txtHp.setText("");
        cmbType.setSelectedIndex(0);
        txtEmail.setText("");
        txtTanggal.setText(LocalDate.now().toString());
        cmbStatus.setSelectedIndex(0);
        idSelected = -1;
        table.clearSelection();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FormMemberPerpus().setVisible(true));
    }
}