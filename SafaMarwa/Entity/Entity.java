package Entity;

import java.io.*;
import java.util.ArrayList;
import java.util.Locale;

public class Entity {
    private String name;
    private String passportNo;
    private String phone;
    private String gender;
    private String services;
    private String packageName;
    private double totalFee;
    private double paidAmount;
    private double dueAmount;
    private String visaStatus;
    private String photoPath;
    private String paymentMethod;
    private String bankName;

    private static final String FILE_NAME = "./Data/hajj_umrah_data.txt";

    public Entity() {
    }

    public Entity(String name, String passportNo, String phone, String gender,
                  String services, String packageName, double totalFee,
                  double paidAmount, String visaStatus, String photoPath) {
        this(name, passportNo, phone, gender, services, packageName, totalFee,
                paidAmount, visaStatus, photoPath, "Not Recorded", "None");
    }

    public Entity(String name, String passportNo, String phone, String gender,
                  String services, String packageName, double totalFee,
                  double paidAmount, String visaStatus, String photoPath,
                  String paymentMethod, String bankName) {
        if ("Bank".equals(paymentMethod)) {
            if (!isValidBank(bankName)) {
                throw new IllegalArgumentException("Please select a valid bank.");
            }
        } else if ("Cash".equals(paymentMethod) || "Not Recorded".equals(paymentMethod)) {
            bankName = "None";
        } else {
            throw new IllegalArgumentException("Invalid payment method.");
        }
        this.paymentMethod = paymentMethod;
        this.bankName = bankName;
        this.name = name;
        this.passportNo = passportNo;
        this.phone = phone;
        this.gender = gender;
        this.services = services;
        this.packageName = packageName;
        this.totalFee = totalFee;
        this.paidAmount = paidAmount;
        this.dueAmount = Math.max(0, totalFee - paidAmount);
        this.visaStatus = visaStatus;
        this.photoPath = (photoPath == null || photoPath.trim().isEmpty()) ? "none" : photoPath;
    }

    public static String[] getBankNames() {
        return new String[] {"Pubali Bank PLC", "Islami Bank Bangladesh Ltd",
                "BRAC Bank PLC", "United Commercial Bank PLC"};
    }

    private static boolean isValidBank(String bankName) {
        String[] banks = getBankNames();
        for (int i = 0; i < banks.length; i++) {
            if (banks[i].equals(bankName)) return true;
        }
        return false;
    }

    public static double getPackageFee(String pkg) {
        if (pkg == null) return 0;
        TravelPackage travelPackage;
        switch (pkg) {
            case "Economy Umrah": travelPackage = new UmrahPackage(false); break;
            case "VIP Umrah": travelPackage = new UmrahPackage(true); break;
            case "Economy Hajj": travelPackage = new HajjPackage(false); break;
            case "VIP Hajj": travelPackage = new HajjPackage(true); break;
            default: return 0;
        }
        return travelPackage.calculateFee();
    }

    public String getName() { return name; }
    public String getPassportNo() { return passportNo; }
    public String getPhone() { return phone; }
    public String getGender() { return gender; }
    public String getServices() { return services; }
    public String getPackageName() { return packageName; }
    public double getTotalFee() { return totalFee; }
    public double getPaidAmount() { return paidAmount; }
    public double getDueAmount() { return dueAmount; }
    public String getVisaStatus() { return visaStatus; }
    public String getPhotoPath() { return photoPath; }
    public String getPaymentMethod() { return paymentMethod; }
    public String getBankName() { return bankName; }

    public String toRecordString() {
        return name + "|" + passportNo + "|" + phone + "|" + gender + "|" +
               services + "|" + packageName + "|" + totalFee + "|" +
               paidAmount + "|" + dueAmount + "|" + visaStatus + "|" + photoPath +
               "|" + paymentMethod + "|" + bankName;
    }

    public static Entity fromRecordString(String line) {
        String[] parts = line.split("\\|", -1);
        if (parts.length != 10 && parts.length != 11 && parts.length != 13) {
            throw new IllegalArgumentException("Invalid record format");
        }
        double fee = Double.parseDouble(parts[6]);
        double paid = Double.parseDouble(parts[7]);
        double due = Double.parseDouble(parts[8]);
        if (!Double.isFinite(fee) || !Double.isFinite(paid) || !Double.isFinite(due)
                || fee <= 0 || paid < 0 || paid > fee
                || Math.abs(due - (fee - paid)) > 0.01) {
            throw new IllegalArgumentException("Invalid stored payment amounts");
        }
        String pic = parts.length >= 11 ? parts[10] : "none";
        String method = parts.length == 13 ? parts[11] : "Not Recorded";
        String bank = parts.length == 13 ? parts[12] : "None";
        return new Entity(parts[0], parts[1], parts[2], parts[3], parts[4],
                parts[5], fee, paid, parts[9], pic, method, bank);
    }

    public void insertInfo() throws IOException {
        ArrayList<Entity> list = getAllRecords();
        if (findPassport(list, passportNo) >= 0) {
            throw new IllegalArgumentException("This Passport Number is already registered.");
        }
        File file = getDataFile();
        if (new File(FILE_NAME + ".bak").exists()) {
            throw new IOException("A backup already exists. Check the data file before saving.");
        }
        if (!file.exists()) {
            file.getParentFile().mkdirs();
            file.createNewFile();
        }
        FileWriter fwriter = new FileWriter(file, true);
        try {
            if (file.length() > 0) {
                fwriter.write("\n");
            }
            fwriter.write(toRecordString() + "\n");
            fwriter.flush();
        } finally {
            fwriter.close();
        }
    }

    private static File getDataFile() throws IOException {
        File file = new File(FILE_NAME);
        if (!file.exists() && new File("hajj_umrah_data.txt").exists()) {
            throw new IOException("Move or copy the existing hajj_umrah_data.txt into the Data folder first.");
        }
        return file;
    }

    public static ArrayList<Entity> getAllRecords() throws IOException {
        ArrayList<Entity> list = new ArrayList<>();
        File file = getDataFile();
        if (!file.exists()) {
            if (new File(FILE_NAME + ".bak").exists()) {
                throw new IOException("Data backup found. Restore the backup before continuing.");
            }
            return list;
        }
        FileReader fr = new FileReader(file);
        BufferedReader br = new BufferedReader(fr);
        try {
            String line;
            int lineNumber = 0;
            while ((line = br.readLine()) != null) {
                lineNumber++;
                if (!line.trim().isEmpty()) {
                    try {
                        Entity e = fromRecordString(line);
                        list.add(e);
                    } catch (IllegalArgumentException ex) {
                        throw new IOException("Invalid saved record at line " + lineNumber
                                + ". Original data was not overwritten.", ex);
                    }
                }
            }
        } finally {
            br.close();
        }
        return list;
    }

    public static ArrayList<Entity> getRecords(String search) throws IOException {
        ArrayList<Entity> result = new ArrayList<>();
        String query = search.toLowerCase(Locale.ROOT);
        for (Entity e : getAllRecords()) {
            if (e.getName().toLowerCase(Locale.ROOT).contains(query)
                    || e.getPassportNo().toLowerCase(Locale.ROOT).contains(query)) {
                result.add(e);
            }
        }
        return result;
    }

    private static int findPassport(ArrayList<Entity> list, String passport) {
        int match = -1;
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getPassportNo().equalsIgnoreCase(passport)) {
                if (match >= 0) {
                    throw new IllegalArgumentException("Duplicate passport found in existing file. No record was changed.");
                }
                match = i;
            }
        }
        return match;
    }

    public static void updateInfo(String oldPassport, Entity replacement) throws IOException {
        ArrayList<Entity> list = getAllRecords();
        int index = findPassport(list, oldPassport);
        if (index < 0) throw new IllegalArgumentException("Record no longer exists.");
        int duplicate = findPassport(list, replacement.getPassportNo());
        if (duplicate >= 0 && duplicate != index) {
            throw new IllegalArgumentException("This Passport Number is already registered.");
        }
        list.set(index, replacement);
        saveAllRecords(list);
    }

    public static void deleteInfo(String passport) throws IOException {
        ArrayList<Entity> list = getAllRecords();
        int index = findPassport(list, passport);
        if (index < 0) throw new IllegalArgumentException("Record no longer exists.");
        list.remove(index);
        saveAllRecords(list);
    }

    private static void saveAllRecords(ArrayList<Entity> list) throws IOException {
        File file = getDataFile();
        File temp = new File(FILE_NAME + ".tmp");
        File backup = new File(FILE_NAME + ".bak");

        if (backup.exists()) {
            throw new IOException("A backup already exists. Check the data file before saving.");
        }

        FileWriter fw = new FileWriter(temp, false);
        try {
            for (int i = 0; i < list.size(); i++) {
                fw.write(list.get(i).toRecordString() + "\n");
            }
            fw.flush();
        } finally {
            fw.close();
        }

        if (file.exists() && !file.renameTo(backup)) {
            throw new IOException("Could not back up the old data file.");
        }

        if (!temp.renameTo(file)) {
            if (backup.exists() && !backup.renameTo(file)) {
                throw new IOException("Could not restore original data. Check " + backup.getName());
            }
            throw new IOException("Could not save the new data.");
        }

        if (backup.exists()) {
            backup.delete();
        }
    }
}
