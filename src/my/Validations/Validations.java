package my.Validations;


import javax.swing.JOptionPane;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ryan3
 */
public class Validations {
     public static void LetterValidation(java.awt.event.KeyEvent evt) {

        char keyTyped = evt.getKeyChar();

        if (!(Character.isLetter(keyTyped) || Character.isSpaceChar(keyTyped))) {

            evt.consume();

        }

    }

    public static void DigitValidation(java.awt.event.KeyEvent evt) {

        char keyTyped = evt.getKeyChar();

        if (!(Character.isDigit(keyTyped))) {

            evt.consume();

        }

    }

     public static void DigitOrLetterValidation(java.awt.event.KeyEvent evt) {

        char keyTyped = evt.getKeyChar();

        if (!(Character.isLetterOrDigit(keyTyped)|| Character.isSpaceChar(keyTyped))) {

            evt.consume();

        }

    }

    public static int getInt(String text){

        int num = 0;

        try{

            num= Integer.parseInt(text);

        }catch(Exception e){

            JOptionPane.showMessageDialog(null, "Invalid input: "+e );

        }

        return num;

    } 

    public static double getDouble(String text){

        double num = 0;

        try{

            num= Double.parseDouble(text);

        }catch(Exception e){

            JOptionPane.showMessageDialog(null, "Invalid input: "+e );

        }

        return num;

    }

    

    public static boolean getBoolean(String text){

        boolean value = false;

        try{

            value= Boolean.parseBoolean(text);

        }catch(Exception e){

            JOptionPane.showMessageDialog(null, "Invalid input: "+e );

        }

        return value;

    }

    public static boolean isDot(char c){

        boolean hasDot= false;

        if (c == '.'){

            hasDot = true;

        }else{

            hasDot = false;

        }

        return hasDot;

    }

    public static void DecimalValidation(java.awt.event.KeyEvent evt, String text) {

        char keyTyped = evt.getKeyChar();

        if (!(Character.isDigit(keyTyped)|| isDot(keyTyped))) {

            evt.consume();

        }

        if ((keyTyped == '.')&&(text.indexOf(".")>1)){

            evt.consume();

        }

    }
}

