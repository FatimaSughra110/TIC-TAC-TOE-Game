/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tic.tac;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

/**
 *
 * @author AAA
 */
abstract class TicTac extends javax.swing.JFrame {
    abstract void gameScore();
    abstract void winningGame();
    public void File(){
        try {
        File f = new File("C:Score.txt");
        
        boolean v= f.createNewFile();
        
        if (v){
            System.out.println("A File HAS BEEN SUCCESSFULLY GENERATED");
        }
        else{
            System.out.println("THE File ALREADY EXISTS");
        }
        
        }
        catch(IOException exception){
            System.out.println("ERROR");
        }

    }
    }
    

