
import javax.swing.JOptionPane;
import model.Triangulo;   

        
public class Main {
    public static void main(String[] args) {
        //Declara e instância o objeto
        Triangulo tril = new Triangulo ();
        //Entrada
        tril.setBase(Double.parseDouble(JOptionPane.
                showInputDialog("Digite a base do triangulo")));
        tril.setAltura(Double.parseDouble(JOptionPane.
                showInputDialog("Digite a altura do triangulo")));
        
        //Saída
        JOptionPane.showMessageDialog(null, "A área do triangulo é" + tril.getArea());    
               
       
    }
}
