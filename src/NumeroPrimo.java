import javax.swing.*;

//Clase NumeroPrimo
public class NumeroPrimo
{
    //metodo numero primo
    public void primo(int num1)
    {
        boolean esPrimo = true;
        //Se crea un ciclo for, para dividir los números y asi determinar si es un número primo o no
        for (int i = 2; i < num1; i++)
        {
            if (num1 % i == 0)
            {
                esPrimo = false;
                break;
            }
        }
        if(esPrimo && num1 > 1)
        {
            JOptionPane.showMessageDialog(null,"El número: " + num1 + " Es un número primo");
        }
        else
        {
            JOptionPane.showMessageDialog(null,"El número: " + num1 + " No es un número primo");
        }
    }
    //psvm
    static void main()
    {
        NumeroPrimo primo = new NumeroPrimo();
        int num1 = Integer.parseInt(JOptionPane.showInputDialog("Ingrese un número para conocer si es primo"));
        primo.primo(num1);
    }
}

