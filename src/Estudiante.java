import javax.swing.*;

//Se crea la clase estudiante
public class Estudiante {
    //Se le asignan los atribuitos de acuerdo con su tipo de dato
    String nombre;
    int edad;
    double nota1;
    double nota2;
    double nota3;
    double promedio;

    //Mediante GUI se solicita al usuario los datos del estudiante y se almacena en los atributos de la clase estudiante
//Se crea el metodo para determinar si el estudiante se encuentra en riesgo académico
    public void CalcularPromedio() {
        nombre = JOptionPane.showInputDialog("Ingresar el nombre del estudiante");
        edad = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la edad del estudiante"));
        nota1 = Double.parseDouble(JOptionPane.showInputDialog("Ingrese la nota 1 del estudiante"));
        nota2 = Double.parseDouble(JOptionPane.showInputDialog("Ingrese la nota 2 del estudiante"));
        nota3 = Double.parseDouble(JOptionPane.showInputDialog("Ingrese la nota 3 del estudiante"));
        promedio = (nota1 + nota2 + nota3) / 3;
        if (promedio < 3.0) {
            JOptionPane.showMessageDialog(null, "El estudiante: " + nombre + " está en riesgo académico: " + promedio);
        }
    }
//Se comenta el codigo para practicar al crear una nueva rama.
    static void main() {
        Estudiante registro = new Estudiante();
        registro.CalcularPromedio();
    }
}