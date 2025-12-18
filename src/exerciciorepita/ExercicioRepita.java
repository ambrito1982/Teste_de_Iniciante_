/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package exerciciorepita;

import javax.swing.JOptionPane;

/**
 *
 * @author ailsonbrito
 */
public class ExercicioRepita {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    //    JOptionPane.showMessageDialog(null, " Gloria a Deus!!! ", "Ailson MIguel de Brito",JOptionPane.INFORMATION_MESSAGE);
    int n ,m ,tot ,totPar ,totImpar ,aCem , s = 0;
    do {
    n =  Integer.parseInt(JOptionPane.showInputDialog(null,
            "<html>INFORME UM NUMERE:  <br><em>( Valor zero interrompe) <em></html>"  ));
          // JOptionPane.showInputDialog(null, " Numero errado " + n);
          s += n;
    } while (n != 0);
    JOptionPane.showInputDialog("<html>Soma de todos os numeros:<br> " + "<hr> Resultado Final </html>",s  );
    
    }
}
