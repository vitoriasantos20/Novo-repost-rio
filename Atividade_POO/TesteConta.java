package JS PROJETOS;

import javax.swing.JOptionPane;

public class TesteConta{

    public static void main(String[]args){
        Conta c = new Conta("1234", 1000.50);
        Conta cl = new Conta ("1222", 2050.45);
        c.imprimeDados();
        c.sacarValor(500.50);
        c.imprimeDados();
        c.sacarValor(700);
        JOptionPane.showMessageDialog(null, "\nSaldo"+ c.maiorSaldo(cl));

    }
}