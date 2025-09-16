/******************************************************************************

Welcome to GDB Online.
GDB online is an online compiler and debugger tool for C, C++, Python, Java, PHP, Ruby, Perl,
C#, OCaml, VB, Swift, Pascal, Fortran, Haskell, Objective-C, Assembly, HTML, CSS, JS, SQLite, Prolog.
Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/
public class Personal
{
    public static int NRO_USUARIOS = 10;
    public static String [] nombre = new String[NRO_USUARIOS];
    public static float [] sueldo = new float[NRO_USUARIOS];
    static int proximoUsuario = 0;
	public static void main(String[] args) {
		agregarUsuario("Maria Sanchez", 1340567);
		agregarUsuario("Luis Mora", 2456908);
		agregarUsuario("Juana Gomez", 5678094);
		agregarUsuario("Diana Spencer", 2345765);
		
		for (int i = 0; i < proximoUsuario - 1; i++) {
        for (int j = 0; j < proximoUsuario - 1 - i; j++) {
            if (nombre[j].compareToIgnoreCase(nombre[j + 1]) > 0) {
                // Comparacion de strings por nombre
                String tempNombre = nombre[j];
                nombre[j] = nombre[j + 1];
                nombre[j + 1] = tempNombre;

                // se usa para mantener los sueldos con su correspondiente usuario
                float tempSueldo = sueldo[j];
                sueldo[j] = sueldo[j + 1];
                sueldo[j + 1] = tempSueldo;
                
                System.out.println(".................................");
                
                showUsers();
                
            }
        }
    }
		
	}
	public static int borrarRegistro(int indice){
	    if((indice >= 0) && (indice < NRO_USUARIOS)){
	        if(indice >= proximoUsuario){
	            // salida por intento de borrar un usuario inexistente
	            return -1;
	        }else{
	            // Borrar un registro guardado entre el numero actual de usuarios y else
	            // indice a Borrar
	            for (int i = indice + 1; i < proximoUsuario; i++){
	                nombre[i-1] = nombre[i];
	                sueldo[i-1] = sueldo[i];
	            }
	            proximoUsuario--;
	            return 1;
	        }
	    }else{
	        return 0;
	    }
	}
	public static void showUsers(){
	    for(int i = 0; i < proximoUsuario; i++){
	        imprimirUsuario(i);
	    }
	}
	public static void agregarUsuario(String name, float wage){
	    escribirRegistro(proximoUsuario, name, wage);
	    proximoUsuario++;
	    if(proximoUsuario >= NRO_USUARIOS){
	        proximoUsuario = NRO_USUARIOS - 1;
	        System.out.println("Se alcanzo el maximo de usuarios");
	    }
	}

	public static void imprimirUsuario(int indice){
	    if((indice >= 0) && (indice < NRO_USUARIOS)){
	        System.out.println("* " + nombre[indice] + "     " + sueldo[indice]);
	    }else{
	        System.out.println("Indice de usuario erroneo");
	    }
	}
	public static int escribirRegistro(int indice, String n, float s){
	    if((indice >= 0) && (indice < NRO_USUARIOS)){
	        nombre[indice] = n;
	        sueldo[indice] = s;
	        return 1;
	    }else{
	        return 0;
	    }
	} 
}