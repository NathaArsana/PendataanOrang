package com.app.service;

import com.app.model.Orang;
import com.app.model.User; 
import java.io.*;           
import java.util.ArrayList; 

public class FileDatabase implements IDataOperation { 
    private String namaFile = "data_orang.txt"; 
    private ArrayList<Orang> daftarOrang;

    public FileDatabase() { 
        daftarOrang = new ArrayList<>();
        loadDataDariFile();
    }

    // Membaca data penyimpanan
    private void loadDataDariFile() { 
        try {
            File file = new File(namaFile);
            if (!file.exists()) { 
                file.createNewFile();
                return;
            }
            
            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;
            while ((line = br.readLine()) != null) { 
                String[] parts = line.split(","); 
                if(parts.length == 3){
                    daftarOrang.add(new Orang(parts[0], parts[1], parts[2]));
                }
            }
            br.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Membuat data penyimpanan
    private void simpanKeFile() { 
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(namaFile));
            for (Orang o : daftarOrang) { 
                bw.write(o.getFirstName() + "," + o.getLastName() + "," + o.getIdNumber());
                bw.newLine();
            }
            bw.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void simpanData(Orang o) { 
        // Cek apakah ID sudah ada (Logic sederhana)
        boolean ada = false;
        for(Orang existing : daftarOrang){
            if(existing.getIdNumber().equals(o.getIdNumber())){
                ada = true; break;
            }
        }
        
        if(!ada){
            daftarOrang.add(o);
            simpanKeFile();
        } else {
            System.out.println("ID Sudah Ada!");
        }
    }

    @Override
    public void hapusData(String id) {
        // Loop untuk mencari dan menghapus
        for (int i = 0; i < daftarOrang.size(); i++) {
            if (daftarOrang.get(i).getIdNumber().equals(id)) {
                daftarOrang.remove(i);
                simpanKeFile();
                break;
            }
        }
    }

    @Override
    public void updateData(String idLama, Orang dataBaru) {
        for (int i = 0; i < daftarOrang.size(); i++) {
            if (daftarOrang.get(i).getIdNumber().equals(idLama)) {
                daftarOrang.set(i, dataBaru);
                simpanKeFile();
                break;
            }
        }
    }

    @Override
    public ArrayList<Orang> ambilSemuaData() { 
        return daftarOrang;
    }
    
    @Override
    public boolean validasiLogin(String username, String password) {
    try {
        File file = new File("users.txt");
        if (!file.exists()) {
            // Buat user default jika file belum ada
            buatUserDefault();
            return (username.equals("admin") && password.equals("123"));
            }
        
        BufferedReader br = new BufferedReader(new FileReader(file));
        String line;
        while ((line = br.readLine()) != null) {
            String[] parts = line.split(",");
            if (parts.length == 2) {
                if (parts[0].equals(username) && parts[1].equals(password)) {
                    br.close();
                    return true;
                }
            }
        }
        br.close();
    } catch (IOException e) {
        e.printStackTrace();
        }
    return false;
}

    @Override
    public void registrasiUser(User user) { 
    try {
        BufferedWriter bw = new BufferedWriter(new FileWriter("users.txt", true));
        bw.write(user.getUsername() + "," + user.getPassword());
        bw.newLine();
        bw.close();
    } catch (IOException e) {
        e.printStackTrace();
    }
}

private void buatUserDefault() {
    try {
        BufferedWriter bw = new BufferedWriter(new FileWriter("users.txt"));
        bw.write("admin,123");
        bw.newLine();
        bw.close();
    } catch (IOException e) {
        e.printStackTrace();
        }
    }
}