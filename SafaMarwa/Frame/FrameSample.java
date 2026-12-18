package Frame;
import Entity.*;
import java.lang.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.io.*;
import java.util.ArrayList;

public class FrameSample extends JFrame implements ActionListener, MouseListener, KeyListener, FocusListener
{
    private JPanel panel;
    private JLabel title, subtitle, logo, formTitle, tableTitle, photo;
    private JTextField tfName, tfPhone, tfFee, tfPaid, tfDue, tfSearch;
    private JPasswordField pfPassport;
    private JCheckBox cbShow, cbVisa, cbFlight, cbHotel, cbZiyarah;
    private JRadioButton rbMale, rbFemale, rbCash, rbBank;
    private ButtonGroup genderGroup, paymentGroup;
    private JComboBox<String> comboPackage, comboVisa, comboBank;
    private JButton btnPhoto, btnInsert, btnUpdate, btnDelete, btnClear;
    private JButton btnSearch, btnShowAll, btnExit;
    private JTable table;
    private DefaultTableModel model;
    private JScrollPane scrollPane;
    private ArrayList<Entity> records;
    private Entity selectedRecord;
    private String photoPath = "none";

    private Color green = new Color(6, 78, 59);
    private Color emerald = new Color(5, 150, 105);
    private Color gold = new Color(251, 191, 36);
    private Color light = new Color(240, 253, 244);
    private Color red = new Color(190, 40, 40);
    private Color gray = new Color(100, 116, 139);
    private Font headingFont = new Font("Cambria", Font.BOLD, 23);
    private Font labelFont = new Font("Segoe UI", Font.BOLD, 13);
    private Font inputFont = new Font("Segoe UI", Font.PLAIN, 13);

    public FrameSample()
    {
        super("SAFA-MARWA HAJJ & UMRAH AGENCY");
        super.setBounds(0, 0, 1180, 690);
        super.setLocationRelativeTo(null);
        super.setResizable(false);
        super.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(light);

        title = new JLabel("SAFA-MARWA HAJJ & UMRAH AGENCY");
        title.setBounds(85, 7, 900, 34);
        title.setFont(headingFont);
        title.setForeground(Color.WHITE);
        panel.add(title);

        subtitle = new JLabel("Hajj & Umrah Management System");
        subtitle.setBounds(86, 40, 650, 23);
        subtitle.setFont(labelFont);
        subtitle.setForeground(gold);
        panel.add(subtitle);

        logo = new JLabel("SM", SwingConstants.CENTER);
        logo.setBounds(18, 12, 50, 50);
        logo.setOpaque(true);
        logo.setBackground(gold);
        logo.setForeground(green);
        logo.setFont(headingFont);
        panel.add(logo);

       File logoFile = new File("Picture/logo.png");
        if (logoFile.exists())
        {
            ImageIcon img = new ImageIcon("Picture/logo.png");
            logo.setIcon(new ImageIcon(img.getImage().getScaledInstance(48, 48, Image.SCALE_SMOOTH)));
            logo.setText("");
        }

        btnExit = new JButton("Exit");
        btnExit.setBounds(1045, 19, 100, 34);
        styleButton(btnExit, red);

        JLabel header = new JLabel();
        header.setBounds(0, 0, 1180, 75);
        header.setBackground(green);
        header.setOpaque(true);
        panel.add(header);

        formTitle = new JLabel("Pilgrim Registration & Billing");
        formTitle.setBounds(25, 89, 330, 28);
        formTitle.setFont(new Font("Segoe UI", Font.BOLD, 17));
        formTitle.setForeground(green);
        panel.add(formTitle);

        photo = new JLabel("No Photo", SwingConstants.CENTER);
        photo.setBounds(337, 88, 88, 77);
        photo.setOpaque(true);
        photo.setBackground(Color.WHITE);
        photo.setBorder(BorderFactory.createLineBorder(green));
        panel.add(photo);

        btnPhoto = new JButton("Upload Photo");
        btnPhoto.setBounds(25, 123, 135, 29);
        styleButton(btnPhoto, green);

        addLabel("Pilgrim Name:", 25, 170);
        tfName = new JTextField();
        tfName.setBounds(160, 170, 265, 28);
        styleField(tfName);

        addLabel("Passport No:", 25, 201);
        pfPassport = new JPasswordField();
        pfPassport.setBounds(160, 201, 194, 28);
        pfPassport.setEchoChar('*');
        styleField(pfPassport);

        cbShow = new JCheckBox("Show");
        cbShow.setBounds(358, 201, 70, 28);
        styleCheckBox(cbShow);
        cbShow.addActionListener(this);

        addLabel("Phone No:", 25, 232);
        tfPhone = new JTextField();
        tfPhone.setBounds(160, 232, 265, 28);
        styleField(tfPhone);

        addLabel("Gender:", 25, 263);
        rbMale = new JRadioButton("Male");
        rbMale.setBounds(160, 263, 100, 28);
        rbMale.setFont(inputFont);
        rbMale.setOpaque(false);
        panel.add(rbMale);

        rbFemale = new JRadioButton("Female");
        rbFemale.setBounds(268, 263, 105, 28);
        rbFemale.setFont(inputFont);
        rbFemale.setOpaque(false);
        panel.add(rbFemale);
        genderGroup = new ButtonGroup();
        genderGroup.add(rbMale);
        genderGroup.add(rbFemale);
        rbMale.setSelected(true);

        addLabel("Package:", 25, 294);
        String[] packages = {"Select Package", "Economy Umrah", "VIP Umrah", "Economy Hajj", "VIP Hajj"};
        comboPackage = new JComboBox<String>(packages);
        comboPackage.setBounds(160, 294, 265, 28);
        comboPackage.setFont(inputFont);
        panel.add(comboPackage);

        addLabel("Services:", 25, 325);
        cbVisa = new JCheckBox("Visa", true);
        cbVisa.setBounds(160, 325, 112, 24);
        styleCheckBox(cbVisa);
        cbFlight = new JCheckBox("Flight", true);
        cbFlight.setBounds(278, 325, 112, 24);
        styleCheckBox(cbFlight);
        cbHotel = new JCheckBox("Hotel", true);
        cbHotel.setBounds(160, 349, 112, 24);
        styleCheckBox(cbHotel);
        cbZiyarah = new JCheckBox("Ziyarah");
        cbZiyarah.setBounds(278, 349, 135, 24);
        styleCheckBox(cbZiyarah);

        addLabel("Total Fee (BDT):", 25, 379);
        tfFee = new JTextField();
        tfFee.setBounds(160, 379, 265, 28);
        styleField(tfFee);
        tfFee.addKeyListener(this);
        tfFee.addFocusListener(this);

        addLabel("Paid (BDT):", 25, 410);
        tfPaid = new JTextField();
        tfPaid.setBounds(160, 410, 265, 28);
        styleField(tfPaid);
        tfPaid.addKeyListener(this);
        tfPaid.addFocusListener(this);

        addLabel("Due (BDT):", 25, 441);
        tfDue = new JTextField("0.0");
        tfDue.setBounds(160, 441, 265, 28);
        styleField(tfDue);
        tfDue.setEditable(false);
        tfDue.setForeground(red);
        tfDue.setBackground(new Color(235, 240, 242));

        addLabel("Payment Method:", 25, 472);
        rbCash = new JRadioButton("Cash");
        rbCash.setBounds(160, 472, 100, 28);
        rbCash.setFont(inputFont);
        rbCash.setOpaque(false);
        rbCash.addActionListener(this);
        panel.add(rbCash);

        rbBank = new JRadioButton("Bank");
        rbBank.setBounds(268, 472, 105, 28);
        rbBank.setFont(inputFont);
        rbBank.setOpaque(false);
        rbBank.addActionListener(this);
        panel.add(rbBank);

        paymentGroup = new ButtonGroup();
        paymentGroup.add(rbCash);
        paymentGroup.add(rbBank);
        rbCash.setSelected(true);

        addLabel("Bank Name:", 25, 503);
        comboBank = new JComboBox<String>();
        comboBank.addItem("Select Bank");
        String[] bankNames = Entity.getBankNames();
        for (int i = 0; i < bankNames.length; i++)
        {
            comboBank.addItem(bankNames[i]);
        }
        comboBank.setBounds(160, 503, 265, 28);
        comboBank.setFont(inputFont);
        comboBank.setEnabled(false);
        panel.add(comboBank);

        addLabel("Visa Status:", 25, 534);
        String[] visaStates = {"Pending", "Approved", "Processing", "Rejected"};
        comboVisa = new JComboBox<String>(visaStates);
        comboVisa.setBounds(160, 534, 265, 28);
        comboVisa.setFont(inputFont);
        panel.add(comboVisa);

        btnInsert = new JButton("Submit");
        btnInsert.setBounds(25, 577, 95, 33);
        styleButton(btnInsert, emerald);

        btnUpdate = new JButton("Update");
        btnUpdate.setBounds(127, 577, 95, 33);
        styleButton(btnUpdate, green);

        btnDelete = new JButton("Delete");
        btnDelete.setBounds(229, 577, 95, 33);
        styleButton(btnDelete, red);

        btnClear = new JButton("Clear");
        btnClear.setBounds(331, 577, 94, 33);
        styleButton(btnClear, gray);

        tableTitle = new JLabel("Registered Pilgrims Records");
        tableTitle.setBounds(455, 89, 680, 28);
        tableTitle.setFont(new Font("Segoe UI", Font.BOLD, 17));
        tableTitle.setForeground(green);
        panel.add(tableTitle);

        JLabel lblSearch = new JLabel("Search:");
        lblSearch.setBounds(455, 127, 65, 28);
        lblSearch.setFont(labelFont);
        panel.add(lblSearch);

        tfSearch = new JTextField();
        tfSearch.setBounds(518, 127, 340, 28);
        tfSearch.setToolTipText("Search by name or passport number");
        styleField(tfSearch);
        tfSearch.addActionListener(this);

        btnSearch = new JButton("Get / Search");
        btnSearch.setBounds(870, 127, 130, 28);
        styleButton(btnSearch, green);

        btnShowAll = new JButton("Show All");
        btnShowAll.setBounds(1013, 127, 133, 28);
        styleButton(btnShowAll, gray);

        String[] columns = {"Name", "Passport No", "Phone", "Gender", "Package",
                "Services", "Total Fee", "Paid", "Due", "Payment Method", "Bank Name",
                "Visa Status", "Photo"};
        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);
        table.setFont(inputFont);
        table.setRowHeight(27);
        table.getTableHeader().setFont(labelFont);
        table.getTableHeader().setBackground(green);
        table.getTableHeader().setForeground(Color.WHITE);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setDefaultEditor(Object.class, null);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        int[] width = {165, 135, 145, 85, 145, 200, 100, 100, 100, 145, 240, 120, 85};
        for (int i = 0; i < width.length; i++)
        {
            table.getColumnModel().getColumn(i).setPreferredWidth(width[i]);
        }
        table.addMouseListener(this);
        table.addKeyListener(this);

        scrollPane = new JScrollPane(table);
        scrollPane.setBounds(455, 170, 691, 440);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        panel.add(scrollPane);

        JLabel hint = new JLabel("Select a record to view or edit. Scroll the table to see all columns.");
        hint.setBounds(455, 615, 690, 24);
        hint.setFont(inputFont);
        hint.setForeground(gray);
        panel.add(hint);

        comboPackage.addActionListener(this);

        super.add(panel);

        try
        {
            showRecords(Entity.getAllRecords());
        }
        catch (IOException ex)
        {
            showError("File error: " + ex.getMessage());
        }
    }

    private void addLabel(String text, int x, int y)
    {
        JLabel label = new JLabel(text);
        label.setBounds(x, y, 135, 28);
        label.setFont(labelFont);
        panel.add(label);
    }

    private void styleField(JTextField field)
    {
        field.setFont(inputFont);
        panel.add(field);
    }

    private void styleCheckBox(JCheckBox box)
    {
        box.setFont(inputFont);
        box.setOpaque(false);
        panel.add(box);
    }

    private void styleButton(JButton button, Color color)
    {
        button.setFont(labelFont);
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.addActionListener(this);
        panel.add(button);
    }

    private void showError(String message)
    {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }

    private void showPhoto(String path)
    {
        photoPath = path;
        if (path != null && !path.equals("none") && new File(path).exists())
        {
            ImageIcon image = new ImageIcon(path);
            photo.setIcon(new ImageIcon(image.getImage().getScaledInstance(88, 77, Image.SCALE_SMOOTH)));
            photo.setText("");
        }
        else
        {
            photo.setIcon(null);
            photo.setText("No Photo");
        }
    }

    private void choosePhoto()
    {
        JFileChooser chooser = new JFileChooser();
        chooser.setFileFilter(new FileNameExtensionFilter("Image Files", "jpg", "jpeg", "png", "gif"));
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION)
        {
            showPhoto(chooser.getSelectedFile().getAbsolutePath());
        }
    }

    private double readPaid()
    {
        if (tfPaid.getText().trim().isEmpty())
        {
            return 0;
        }
        return Double.parseDouble(tfPaid.getText().trim());
    }

    private void setPackageFee()
    {
        String pkg = comboPackage.getSelectedItem().toString();
        double fee = Entity.getPackageFee(pkg);
        if (fee > 0)
        {
            tfFee.setText(String.valueOf(fee));
        }
        else
        {
            tfFee.setText("");
        }
        calculateDue();
    }

    private void calculateDue()
    {
        if (tfFee.getText().trim().isEmpty())
        {
            tfDue.setText("0.0");
            return;
        }
        try
        {
            double fee = Double.parseDouble(tfFee.getText().trim());
            double paid = readPaid();
            if (Double.isNaN(fee) || Double.isInfinite(fee) || Double.isNaN(paid)
                    || Double.isInfinite(paid) || fee <= 0 || paid < 0 || paid > fee)
            {
                tfDue.setText("Invalid amount");
            }
            else
            {
                tfDue.setText(String.format(java.util.Locale.US, "%.2f", fee - paid));
            }
        }
        catch (NumberFormatException ex)
        {
            tfDue.setText("Invalid amount");
        }
    }

    private String getServices()
    {
        String s = "";
        if (cbVisa.isSelected()) s = s + "Visa, ";
        if (cbFlight.isSelected()) s = s + "Flight, ";
        if (cbHotel.isSelected()) s = s + "Hotel, ";
        if (cbZiyarah.isSelected()) s = s + "Ziyarah, ";
        if (s.isEmpty()) return "None";
        return s.substring(0, s.length() - 2);
    }

    private void changePaymentMethod()
    {
        comboBank.setEnabled(rbBank.isSelected());
        if (!rbBank.isSelected())
        {
            comboBank.setSelectedIndex(0);
        }
    }

    private Entity getFormData()
    {
        String name = tfName.getText().trim();
        String passport = new String(pfPassport.getPassword()).trim();
        String phone = tfPhone.getText().trim();
        String gender = rbMale.isSelected() ? "Male" : "Female";
        String pkg = comboPackage.getSelectedItem().toString();
        String visa = comboVisa.getSelectedItem().toString();
        String services = getServices();

        if (!rbCash.isSelected() && !rbBank.isSelected())
        {
            throw new IllegalArgumentException("Please select Cash or Bank.");
        }
        String payment = rbBank.isSelected() ? "Bank" : "Cash";
        String bank = "None";
        if (rbBank.isSelected())
        {
            if (comboBank.getSelectedIndex() == 0)
            {
                throw new IllegalArgumentException("Please select a bank.");
            }
            bank = comboBank.getSelectedItem().toString();
        }

        if (name.isEmpty() || passport.isEmpty() || phone.isEmpty() || pkg.equals("Select Package"))
        {
            throw new IllegalArgumentException("Please fill in all required fields and select a package.");
        }
        if (passport.contains(" "))
        {
            throw new IllegalArgumentException("Passport Number must not contain spaces.");
        }
        String[] fields = {name, passport, phone, gender, services, pkg, visa, photoPath};
        for (int i = 0; i < fields.length; i++)
        {
            if (fields[i].contains("|") || fields[i].contains("\n") || fields[i].contains("\r"))
            {
                throw new IllegalArgumentException("Record fields cannot contain | or line breaks.");
            }
        }

        double fee = Double.parseDouble(tfFee.getText().trim());
        double paid = readPaid();
        if (Double.isNaN(fee) || Double.isInfinite(fee) || Double.isNaN(paid)
                || Double.isInfinite(paid) || fee <= 0 || paid < 0 || paid > fee)
        {
            throw new IllegalArgumentException("Fee must be positive and payment must be between 0 and the fee.");
        }
        return new Entity(name, passport, phone, gender, services, pkg, fee, paid, visa, photoPath, payment, bank);
    }

    private void showRecords(ArrayList<Entity> list)
    {
        records = list;
        model.setRowCount(0);
        selectedRecord = null;
        for (int i = 0; i < records.size(); i++)
        {
            Entity obj = records.get(i);
            String passport = obj.getPassportNo();
            String masked = "****";
            if (passport.length() > 4)
            {
                masked = masked + passport.substring(passport.length() - 4);
            }
            String hasPhoto = "No";
            if (!obj.getPhotoPath().equals("none")) hasPhoto = "Yes";
            Object[] row = {obj.getName(), masked, obj.getPhone(), obj.getGender(),
                    obj.getPackageName(), obj.getServices(), obj.getTotalFee(),
                    obj.getPaidAmount(), obj.getDueAmount(), obj.getPaymentMethod(),
                    obj.getBankName().equals("None") ? "-" : obj.getBankName(),
                    obj.getVisaStatus(), hasPhoto};
            model.addRow(row);
        }
    }

    private void getSelectedRecord()
    {
        int row = table.getSelectedRow();
        if (row < 0 || records == null || row >= records.size()) return;
        selectedRecord = records.get(row);
        tfName.setText(selectedRecord.getName());
        pfPassport.setText(selectedRecord.getPassportNo());
        cbShow.setSelected(false);
        pfPassport.setEchoChar('*');
        tfPhone.setText(selectedRecord.getPhone());

        if (selectedRecord.getGender().equals("Female")) rbFemale.setSelected(true);
        else rbMale.setSelected(true);

        comboPackage.setSelectedItem(selectedRecord.getPackageName());
        String services = selectedRecord.getServices();
        cbVisa.setSelected(services.contains("Visa"));
        cbFlight.setSelected(services.contains("Flight"));
        cbHotel.setSelected(services.contains("Hotel"));
        cbZiyarah.setSelected(services.contains("Ziyarah"));
        tfFee.setText(String.valueOf(selectedRecord.getTotalFee()));
        tfPaid.setText(String.valueOf(selectedRecord.getPaidAmount()));
        paymentGroup.clearSelection();
        if (selectedRecord.getPaymentMethod().equals("Cash")) rbCash.setSelected(true);
        else if (selectedRecord.getPaymentMethod().equals("Bank")) rbBank.setSelected(true);
        changePaymentMethod();
        if (rbBank.isSelected())
        {
            comboBank.setSelectedItem(selectedRecord.getBankName());
        }
        comboVisa.setSelectedItem(selectedRecord.getVisaStatus());
        showPhoto(selectedRecord.getPhotoPath());
        calculateDue();
    }

    private void clearForm()
    {
        selectedRecord = null;
        table.clearSelection();
        tfName.setText("");
        pfPassport.setText("");
        cbShow.setSelected(false);
        pfPassport.setEchoChar('*');
        tfPhone.setText("");
        rbMale.setSelected(true);
        comboPackage.setSelectedIndex(0);
        cbVisa.setSelected(true);
        cbFlight.setSelected(true);
        cbHotel.setSelected(true);
        cbZiyarah.setSelected(false);
        tfFee.setText("");
        tfPaid.setText("");
        tfDue.setText("0.0");
        rbCash.setSelected(true);
        changePaymentMethod();
        comboVisa.setSelectedIndex(0);
        showPhoto("none");
    }

    private void refresh() throws IOException
    {
        showRecords(Entity.getAllRecords());
        tfSearch.setText("");
        clearForm();
    }

    public void actionPerformed(ActionEvent ae)
    {
        try
        {
            if (ae.getSource() == btnExit)
            {
                System.exit(0);
            }
            else if (ae.getSource() == btnPhoto)
            {
                choosePhoto();
            }
            else if (ae.getSource() == cbShow)
            {
                if (cbShow.isSelected()) pfPassport.setEchoChar((char) 0);
                else pfPassport.setEchoChar('*');
            }
            else if (ae.getSource() == comboPackage)
            {
                setPackageFee();
            }
            else if (ae.getSource() == rbCash || ae.getSource() == rbBank)
            {
                changePaymentMethod();
            }
            else if (ae.getSource() == btnInsert)
            {
                Entity obj = getFormData();
                obj.insertInfo();
                refresh();
                JOptionPane.showMessageDialog(this, "Information inserted successfully!");
            }
            else if (ae.getSource() == btnUpdate)
            {
                if (selectedRecord == null || table.getSelectedRow() < 0
                        || records.get(table.getSelectedRow()) != selectedRecord)
                {
                    showError("Select the record to update from the table.");
                    return;
                }
                Entity obj = getFormData();
                Entity.updateInfo(selectedRecord.getPassportNo(), obj);
                refresh();
                JOptionPane.showMessageDialog(this, "Information updated successfully!");
            }
            else if (ae.getSource() == btnDelete)
            {
                if (selectedRecord == null || table.getSelectedRow() < 0
                        || records.get(table.getSelectedRow()) != selectedRecord)
                {
                    showError("Select the record to delete from the table.");
                    return;
                }
                int confirm = JOptionPane.showConfirmDialog(this, "Delete this record?",
                        "Confirm Delete", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION)
                {
                    Entity.deleteInfo(selectedRecord.getPassportNo());
                    refresh();
                    JOptionPane.showMessageDialog(this, "Record deleted successfully!");
                }
            }
            else if (ae.getSource() == btnSearch || ae.getSource() == tfSearch)
            {
                clearForm();
                showRecords(Entity.getRecords(tfSearch.getText().trim()));
                if (records.isEmpty())
                {
                    JOptionPane.showMessageDialog(this, "No matching record found.");
                }
            }
            else if (ae.getSource() == btnShowAll)
            {
                refresh();
            }
            else if (ae.getSource() == btnClear)
            {
                clearForm();
            }
        }
        catch (NumberFormatException ex)
        {
            showError("Please enter valid numeric fee and payment amounts.");
        }
        catch (IllegalArgumentException ex)
        {
            showError(ex.getMessage());
        }
        catch (IOException ex)
        {
            showError("File error: " + ex.getMessage());
        }
    }

    public void mouseClicked(MouseEvent me)
    {
        if (me.getSource() == table) getSelectedRecord();
    }
    public void mousePressed(MouseEvent me) { }
    public void mouseReleased(MouseEvent me) { }
    public void mouseEntered(MouseEvent me) { }
    public void mouseExited(MouseEvent me) { }

    public void keyReleased(KeyEvent ke)
    {
        if (ke.getSource() == tfFee || ke.getSource() == tfPaid) calculateDue();
        else if (ke.getSource() == table) getSelectedRecord();
    }
    public void keyPressed(KeyEvent ke) { }
    public void keyTyped(KeyEvent ke) { }
    public void focusGained(FocusEvent fe) { }
    public void focusLost(FocusEvent fe) { calculateDue(); }
}
