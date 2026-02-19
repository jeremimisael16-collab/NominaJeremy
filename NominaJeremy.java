package nominajeremy;

import java.util.Scanner;

public class NominaJeremy {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        final int MAX = 10;

        String[][] empleados = new String[MAX][4];
        double[][] datos = new double[MAX][9];

        int contador = 0;
        int opcion;

        do {

            System.out.println("\n===== EMPRESA JEREMY SRL =====");
            System.out.println("Nomina Mes Febrero 2026 - Valores en RD$");
            System.out.println("1. Crear Nomina");
            System.out.println("2. Modificar Registro");
            System.out.println("3. Mostrar Nomina");
            System.out.println("4. Salir");
            System.out.print("Seleccione: ");
            opcion = sc.nextInt();

            switch (opcion) {

                case 1:

                    if (contador < MAX) {

                        sc.nextLine();

                        System.out.print("Nombre: ");
                        String nombre = sc.nextLine();

                        System.out.print("Apellido: ");
                        String apellido = sc.nextLine();

                        System.out.print("Departamento/Puesto: ");
                        String depto = sc.nextLine();

                        System.out.print("Año ingreso: ");
                        int anio = sc.nextInt();

                        System.out.print("Salario RD$: ");
                        double salario = sc.nextDouble();

                        System.out.print("Descuento Prestamo (0 si no tiene): ");
                        double prestamo = sc.nextDouble();

                        String codigo = (contador + 1) +
                                nombre.substring(0,1).toUpperCase() +
                                apellido.substring(0,1).toUpperCase() +
                                anio;

                        double sfs = salario * 0.0304;
                        double sfsE = salario * 0.0709;

                        double afp = salario * 0.0287;
                        double afpE = salario * 0.0710;

                        double salarioAnual = salario * 12;
                        double sfsAnual = sfs * 12;
                        double afpAnual = afp * 12;

                        double baseISR = salarioAnual - sfsAnual - afpAnual;

                        double isrAnual = 0;

                        if (baseISR <= 416220.00) {
                            isrAnual = 0;
                        }
                        else if (baseISR <= 624329.00) {
                            isrAnual = (baseISR - 416220.01) * 0.15;
                        }
                        else if (baseISR <= 867123.00) {
                            isrAnual = 31216.00 + ((baseISR - 624329.01) * 0.20);
                        }
                        else {
                            isrAnual = 79776.00 + ((baseISR - 867123.01) * 0.25);
                        }

                        double isr = isrAnual / 12;

                        double totalDesc = prestamo + sfs + afp + isr;
                        double salarioTotal = salario - totalDesc;

                        empleados[contador][0] = codigo;
                        empleados[contador][1] = depto;
                        empleados[contador][2] = nombre;
                        empleados[contador][3] = apellido;

                        datos[contador][0] = salario;
                        datos[contador][1] = prestamo;
                        datos[contador][2] = sfs;
                        datos[contador][3] = sfsE;
                        datos[contador][4] = afp;
                        datos[contador][5] = afpE;
                        datos[contador][6] = isr;
                        datos[contador][7] = totalDesc;
                        datos[contador][8] = salarioTotal;

                        contador++;

                        System.out.println("Empleado agregado correctamente.");
                    } else {
                        System.out.println("Limite alcanzado.");
                    }

                    break;

                case 2:

                    sc.nextLine();
                    System.out.print("Digite Codigo a modificar: ");
                    String buscar = sc.nextLine();

                    boolean encontrado = false;

                    for (int i = 0; i < contador; i++) {

                        if (empleados[i][0].equalsIgnoreCase(buscar)) {

                            System.out.print("Nuevo Departamento: ");
                            empleados[i][1] = sc.nextLine();

                            System.out.print("Nuevo Salario: ");
                            double nuevoSalario = sc.nextDouble();

                            System.out.print("Nuevo Prestamo: ");
                            double nuevoPrestamo = sc.nextDouble();

                            datos[i][0] = nuevoSalario;
                            datos[i][1] = nuevoPrestamo;

                            double sfs = nuevoSalario * 0.0304;
                            double sfsE = nuevoSalario * 0.0709;

                            double afp = nuevoSalario * 0.0287;
                            double afpE = nuevoSalario * 0.0710;

                            double salarioAnual = nuevoSalario * 12;
                            double sfsAnual = sfs * 12;
                            double afpAnual = afp * 12;

                            double baseISR = salarioAnual - sfsAnual - afpAnual;

                            double isrAnual = 0;

                            if (baseISR <= 416220.00) {
                                isrAnual = 0;
                            }
                            else if (baseISR <= 624329.00) {
                                isrAnual = (baseISR - 416220.01) * 0.15;
                            }
                            else if (baseISR <= 867123.00) {
                                isrAnual = 31216.00 + ((baseISR - 624329.01) * 0.20);
                            }
                            else {
                                isrAnual = 79776.00 + ((baseISR - 867123.01) * 0.25);
                            }

                            double isr = isrAnual / 12;

                            double totalDesc = nuevoPrestamo + sfs + afp + isr;
                            double salarioTotal = nuevoSalario - totalDesc;

                            datos[i][2] = sfs;
                            datos[i][3] = sfsE;
                            datos[i][4] = afp;
                            datos[i][5] = afpE;
                            datos[i][6] = isr;
                            datos[i][7] = totalDesc;
                            datos[i][8] = salarioTotal;

                            encontrado = true;
                            System.out.println("Registro actualizado.");
                            break;
                        }
                    }

                    if (!encontrado) {
                        System.out.println("Codigo no encontrado.");
                    }

                    break;

                case 3:

                    System.out.println("\nEMPRESA JEREMY SRL");
                    System.out.println("Nomina Mes Febrero 2026 - Valores en RD$");

                    System.out.println("----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
                    System.out.printf("| %-8s | %-18s | %-15s | %-15s | %-10s | %-8s | %-8s | %-8s | %-8s | %-8s | %-8s | %-10s | %-10s |\n",
                            "COD", "DEPTO", "NOMBRE", "APELLIDO", "SALARIO",
                            "PRES", "SFS", "SFSE", "AFP", "AFPE", "ISR", "T.DESC", "S.TOTAL");
                    System.out.println("----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");

                    for (int i = 0; i < contador; i++) {

                        System.out.printf("| %-8s | %-18s | %-15s | %-15s | %-10.2f | %-8.2f | %-8.2f | %-8.2f | %-8.2f | %-8.2f | %-8.2f | %-10.2f | %-10.2f |\n",
                                empleados[i][0],
                                empleados[i][1],
                                empleados[i][2],
                                empleados[i][3],
                                datos[i][0],
                                datos[i][1],
                                datos[i][2],
                                datos[i][3],
                                datos[i][4],
                                datos[i][5],
                                datos[i][6],
                                datos[i][7],
                                datos[i][8]);
                    }

                    System.out.println("----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");

                    break;

                case 4:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opcion invalida.");
            }

        } while (opcion != 4);
    }
}
