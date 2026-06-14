package context;

import javax.swing.JOptionPane;

public class Main {

    public static void main(String[] args) {
        //Atributos
        int num = Integer.parseInt(
                JOptionPane.showInputDialog("Ingrese un número del 1 al 7")
        		);

        //Menu
        if (num == 1) {
            JOptionPane.showMessageDialog(
            		null, "Lunes"
            );
        } else if (num == 2) {
            JOptionPane.showMessageDialog(
            		null, "Martes"
            );
        } else if (num == 3) {
            JOptionPane.showMessageDialog(
            		null, "Miércoles"
            );
        } else if (num == 4) {
            JOptionPane.showMessageDialog(
            		null, "Jueves"
            );
        } else if (num == 5) {
            JOptionPane.showMessageDialog(
            		null, "Viernes"
            );
        } else if (num == 6) {
            JOptionPane.showMessageDialog(
            		null, "Sábado"
            );
        } else if (num == 7) {
            JOptionPane.showMessageDialog(
            		null, "Domingo"
            );
        } else {
            JOptionPane.showMessageDialog(
            		null, "¡ERROR!\nNo coincide con un día de la semana"
            );
        }
    }
}