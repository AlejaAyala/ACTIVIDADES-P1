
import java.util.Scanner;
 // Se crea la clase Empleados 
public class EmpleadosFinal
{
    //  se crea un arreglo para insertar un numero de 30 personas puede ser modificado 
    // para ingresar un numero mayor a los 30 
    // se definen las variables fuera del public static void main para permitir 
    // el acceso público a las variables y así puedan ser modificadas. 
    
    public static final int MAX_EMPLEADOS = 30;
    public static String[] nombre = new String[MAX_EMPLEADOS];
    public static float[] salario = new float[MAX_EMPLEADOS];
    public static char[] sexo = new char[MAX_EMPLEADOS];
    public static String[] cargo = new String[MAX_EMPLEADOS];
    
    // Hacemos uso de esta variable como contador para que inicie desde 0 hasta 29
    // lo cual lo convierte como el ID del Empleado
    
    public static int proximoEmpleado = 0;  
    
    
	public static void main(String[] args) {
	    
		boolean ACTIVO = true;
		Scanner datos = new Scanner(System.in); 
		
		
		// Creamos el while para poner las elecciones del menú de Empleados
		while (ACTIVO){
		    char opcion = menu();
		    switch(opcion){
		        case '1':
		            // Crear nuevo empleado
		             if (proximoEmpleado < MAX_EMPLEADOS) {
                        System.out.println("Escriba el nombre del empleado:");
                        nombre[proximoEmpleado] = datos.nextLine();
                        
                        System.out.println("Escriba el salario del empleado:");
                        salario[proximoEmpleado] = datos.nextFloat();
                        // Ayuda a limpiar el buffer despues de una lectura númerica
                        // lo cual consume el salto de linea que hgenera la lectura númerica 
                        // consumiendola para permitir la entrada de un dato tipo String o char
                        datos.nextLine(); 
                        
                        System.out.println("Escriba el sexo del empleado (M/F):");
                        String lineaDatos = datos.nextLine();
                        sexo[proximoEmpleado] = lineaDatos.charAt(0);
                        
                        System.out.println("Escriba el cargo del empleado:");
                        cargo[proximoEmpleado] = datos.nextLine();
                        
                        System.out.println("Empleado agregado en la posición " + proximoEmpleado);
                        proximoEmpleado++;
                    } else {
                        System.out.println("No se pueden agregar más empleados (límite alcanzado).");
                    }
                    break;
		            // Visualizar Empleados 
		        case '2':
		            ordenarEmpleados();
                    System.out.println("---- Lista de empleados (ordenados por nombre) ----");
                    for (int i = 0; i < proximoEmpleado; i++) {
                        System.out.println("Empleado " + i + ":");
                        System.out.println("  Nombre: " + nombre[i]);
                        System.out.println("  Cargo: " + cargo[i]);
                        System.out.println("  Salario: " + salario[i]);
                        System.out.println("  Sexo: " + sexo[i]);
                        System.out.println("---------------------------");
                    }
                    break;
		        case '3':
		            System.out.println("Ingrese el número de empleado a editar (0 - " + (proximoEmpleado - 1) + "):");
                    int editar = datos.nextInt();
                    datos.nextLine(); 
                    if (editar >= 0 && editar < proximoEmpleado) {
                        char subopcion = editar();
                        if (subopcion == '1') {
                            System.out.println("Escriba el nuevo nombre:");
                            nombre[editar] = datos.nextLine();
                        }
                        if (subopcion == '2') {
                            System.out.println("Escriba el nuevo salario:");
                            salario[editar] = datos.nextFloat();
                            datos.nextLine();
                        }
                        if (subopcion == '3') {
                            System.out.println("Escriba el nuevo sexo:");
                            String lineaDatos = datos.nextLine();
                            sexo[editar] = lineaDatos.charAt(0);
                        }
                        if (subopcion == '4') {
                            System.out.println("Escriba el nuevo cargo:");
                            cargo[editar] = datos.nextLine();
                        }
                    } else {
                        System.out.println("Empleado no válido.");
                    }
                    break;
		        case '4':
		            System.out.println("Ingrese el número de empleado a borrar (0 - " + (proximoEmpleado - 1) + "):");
                    int borrar = datos.nextInt();
                    datos.nextLine();
                    if (borrar >= 0 && borrar < proximoEmpleado) {
                        for (int i = borrar; i < proximoEmpleado - 1; i++) {
                            nombre[i] = nombre[i + 1];
                            salario[i] = salario[i + 1];
                            sexo[i] = sexo[i + 1];
                            cargo[i] = cargo[i + 1];
                        }
                        proximoEmpleado--; // reducimos el total
                        System.out.println("Empleado borrado.");
                    } else {
                        System.out.println("Empleado no válido.");
                    }
                    break;

		        case '5':
		            ordenarPorSalario();
                    System.out.println("---- Lista de empleados (ordenados por salario) ----");
                    for (int i = 0; i < proximoEmpleado; i++) {
                        System.out.println("Empleado " + i + ":");
                        System.out.println("  Nombre: " + nombre[i]);
                        System.out.println("  Cargo: " + cargo[i]);
                        System.out.println("  Salario: " + salario[i]);
                        System.out.println("  Sexo: " + sexo[i]);
                        System.out.println("---------------------------");
                    }
                    break;
                    
		        case '6':
		            ACTIVO = false;
		            break;
		        default:
		            System.out.println("Opcion no reconocida!");
		        
		    }
		}
	}
	public static char menu(){
	    char opcion;
	    Scanner input = new Scanner(System.in); 
	    System.out.println("----------------------------------");
	    System.out.println("|.             MENU.             |");
	    System.out.println("|.     1 - Crear usuario         |");
	    System.out.println("|.     2 - Ver usuario           |");
	    System.out.println("|.     3 - Editar usuario        |");
	    System.out.println("|.     4 - Borrar usuario        |");
	    System.out.println("|.     5 - Ver orden por salario.|");
	    System.out.println("|.     6 - Terminar.             |");
	    System.out.println("----------------------------------");
        System.out.print(".    Opcion----> ");	
        String entrada = input.nextLine();
        opcion = entrada.charAt(0);
        return opcion;
	}
	public static char editar(){
	    char opcion;
	    Scanner input = new Scanner(System.in); 
	    System.out.println("----------------------------------");
	    System.out.println("|.             EDITAR.           |");
	    System.out.println("|.     1 - Nombre de usuario     |");
	    System.out.println("|.     2 - Salario               |");
	    System.out.println("|.     3 - Sexo                  |");
	    System.out.println("|.     4 - cargo.                |");
	    System.out.println("|.     5 - Cancelar.             |");
	    System.out.println("----------------------------------");
        System.out.print(".    Opcion----> ");	
        String entrada = input.nextLine();
        opcion = entrada.charAt(0);
        return opcion;
	}
	
    // Función para ordenar empleados alfabéticamente (Por el nombre)
    public static void ordenarEmpleados() {
        for (int i = 0; i < proximoEmpleado - 1; i++) {
            for (int j = i + 1; j < proximoEmpleado; j++) {
                if (nombre[i].compareToIgnoreCase(nombre[j]) > 0) {
                    intercambiar(i, j);
                }
            }
        }
    }

    // Función para ordenar a los empleados por su salario (de forma ascendente)
    
    public static void ordenarPorSalario() {
        for (int i = 0; i < proximoEmpleado - 1; i++) {
            for (int j = i + 1; j < proximoEmpleado; j++) {
                if (salario[i] > salario[j]) {
                    intercambiar(i, j);
                }
            }
        }
    }

    // Función para hacer el intercambio de los datos para no perder la coherencia de 
    // la información, esta misma se utiliza para ambas funciones "ordenarPorNombre" 
    // y "ordenarPorSalario" y así hacer aprovechamiento del código
    
    private static void intercambiar(int i, int j) {
        String tempNombre = nombre[i];
        nombre[i] = nombre[j];
        nombre[j] = tempNombre;

        float tempSalario = salario[i];
        salario[i] = salario[j];
        salario[j] = tempSalario;

        char tempSexo = sexo[i];
        sexo[i] = sexo[j];
        sexo[j] = tempSexo;

        String tempCargo = cargo[i];
        cargo[i] = cargo[j];
        cargo[j] = tempCargo;
    }

}
