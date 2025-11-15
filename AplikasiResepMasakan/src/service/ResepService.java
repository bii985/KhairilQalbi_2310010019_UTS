package service;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import model.Resep;
import java.util.ArrayList;
import javax.swing.DefaultListModel;
import javax.swing.JOptionPane;

public class ResepService {
    private ArrayList<Resep> data = new ArrayList<>();
    private DefaultListModel<String> listModel = new DefaultListModel<>();

    public ResepService() {
        tambah(new Resep("Nasi Goreng", "Nasi\nTelur\nKecap", "1. Tumis bawang\n2. Masukkan nasi\n3. Tambahkan kecap"));
        tambah(new Resep("Mie Goreng", "Mie\nTelur\nSayuran", "1. Rebus mie\n2. Tumis bumbu\n3. Campur mie dan bumbu"));
    }

    public void tambah(Resep resep) {
        data.add(resep);
        listModel.addElement(resep.getNama());
    }

    public void editResep(int index, Resep resepBaru) {
        data.set(index, resepBaru);
        listModel.set(index, resepBaru.getNama());
    }

    public void hapusResep(int index) {
        data.remove(index);
        listModel.remove(index);
    }

    public DefaultListModel<String> getList() {
        return listModel;
    }
    
    public ArrayList<Resep> getDaftarResep() {
    return data;
}


    public Resep getResep(int index) {
        return data.get(index);
    }
    
    public void exportResep(File file) {
    try (PrintWriter pw = new PrintWriter(new FileWriter(file))) {
        pw.println("NamaResep,Bahan,Langkah"); // header
        for (Resep r : data) {
            String bahan = r.getBahan().replace(",", ";").replace("\n", "\\n");
            String langkah = r.getLangkah().replace(",", ";").replace("\n", "\\n");
            pw.println(r.getNama() + "," + bahan + "," + langkah);
        }
        JOptionPane.showMessageDialog(null, "Export berhasil!");
    } catch (IOException e) {
        JOptionPane.showMessageDialog(null, "Error saat export: " + e.getMessage());
    }
}

    public void importResep(File file) {
    try (BufferedReader br = new BufferedReader(new FileReader(file))) {
        data.clear();
        listModel.clear();

        String line = br.readLine(); // skip header
        while ((line = br.readLine()) != null) {
            String[] parts = line.split(",", 3);
            if (parts.length == 3) {
                String nama = parts[0];
                String bahan = parts[1].replace(";", ",").replace("\\n", "\n");
                String langkah = parts[2].replace(";", ",").replace("\\n", "\n");
                tambah(new Resep(nama, bahan, langkah));
            }
        }
        JOptionPane.showMessageDialog(null, "Import berhasil!");
    } catch (IOException e) {
        JOptionPane.showMessageDialog(null, "Error saat import: " + e.getMessage());
    }
}

}
