/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.app.service;

import com.app.model.Orang;
import com.app.model.User; 
import java.util.ArrayList;
/**
 *
 * @author 62813
 */

public interface IDataOperation { 
    void simpanData(Orang o); 
    void hapusData(String id); 
    void updateData(String idLama, Orang dataBaru);
    ArrayList<Orang> ambilSemuaData(); 
    
    boolean validasiLogin(String username, String password);
    void registrasiUser(User user);
}
