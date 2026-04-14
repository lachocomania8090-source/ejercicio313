import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Sistemas sis = new Sistemas();
        Empleado[] empleados = new Empleado[2];

        int c = 0;

        do {
            int opc = sis.menu();
            switch (opc){
                case 1:
                    empleados[c] = sis.generateworker();
                    c=+ 1;
                    break;
                case 2:

                    int a;
                    System.out.println("De que empleado desea aumentar el salario");
                    System.out.println("1. " + empleados[0].getName() + " " + empleados[0].getLastName());
                    System.out.println("2. " + empleados[1].getName() + " " + empleados[1].getLastName());
                    a = sc.nextInt();

                    sis.aumento(empleados[a - 1]);
                    break;
                case 3:
                    System.out.println("De que empleado desea ver el salario");
                    System.out.println("1. " + empleados[0].getName() + " " + empleados[0].getLastName());
                    System.out.println("2. " + empleados[1].getName() + " " + empleados[1].getLastName());
                    a = sc.nextInt();

                    System.out.println("Nombre del trabajador: " + empleados[a - 1].getName() + " " + empleados[a -1].getLastName());
                    System.out.println("Salario: " + empleados[a - 1].getEarns());


                    break;
            }
        } while(true);

    }
}