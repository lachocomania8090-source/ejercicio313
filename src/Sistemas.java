import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

public class Sistemas {

    BufferedReader br;
    Scanner sc;

    public Sistemas() {
        sc = new Scanner(System.in);
        br = new BufferedReader(new InputStreamReader(System.in));
    }

    //Menu
    public int menu() {
        int opc;

        System.out.println("Prueba Empleado");
        System.out.println("1. Ingresar Empleado");
        System.out.println("2. Aumentar salario");
        System.out.println("3. Ver salario");
        System.out.print(">> ");
        opc = sc.nextInt();

        return opc;
    }

    //Generar empleado

    public Empleado generateworker (){
        double earns = -1;
        String name;
        String lastName;
        try {
            System.out.print("Ingrese el nombre del trabajador: ");
            name = br.readLine();
            System.out.print("Ingrese el apellido del trabajador: ");
            lastName = br.readLine();
            System.out.print("Ingrese el salario del trabajador: ");
            do {
                earns = Double.parseDouble(br.readLine());
                if (earns < 0) {
                    System.out.print("Ingrese un salario valido: ");
                }
            } while (earns < 0);

            Empleado empleado = new Empleado(name, lastName, earns);

            return empleado;
        }catch (IOException ex) {
            System.out.println("Error en la lectura de datos");
            return null;
        }

    }

    //Calcular aumento
    public void aumento(Empleado empleado) {
        //Aumento de 10% al sueldo
        
        double salario = empleado.getEarns();
        salario = (salario * 0.10) + salario;
        
        empleado.setEarns(salario);

        System.out.println("Nombre del trabajador: " + empleado.getName() + " " + empleado.getLastName());
        System.out.println("Salario actualizado: " + empleado.getEarns());
    }
}
