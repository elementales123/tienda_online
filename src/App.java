import plantilla.Usuario;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Scanner scstr=new Scanner(System.in);
        boolean menu=true;

        while(menu){
            System.out.println("Bienvenido a la TitanShop");
            System.out.println("1. Iniciar sesion");
            System.out.println("2. Registrarse");
            System.out.println("3. Salir");
            System.out.println("-----------------------------------");
            System.out.println("Introduce una opcion:");
            int opcion=sc.nextInt();

            if(opcion==1){
                if (iniciarSesion()){
                    System.out.println("aaaaaaaaaaaa");
                    System.out.println("Pulse enter para continuar...");
                    String next=scstr.nextLine();
                }else {
                    limpiar();
                    System.out.println("Usario o contraseña incorrecto.");
                    System.out.println("Pulse enter para continuar...");
                    String next=scstr.nextLine();
                    limpiar();
                }
            } else if (opcion==2) {
                registrarse();
            }else{
                System.out.println("Has salido con exito");
            }
        }

    }

    public static void limpiar(){
        System.out.println("");
        System.out.println("");
        System.out.println("");
        System.out.println("");
    }


    public static boolean iniciarSesion(){
        limpiar();
        Scanner sc=new Scanner(System.in);

        System.out.println("Introduce el nombre");
        String nombre=sc.nextLine();
        System.out.println("Introduce la contraseña");
        String contrasena=sc.nextLine();

        Usuario usuario=new Usuario(nombre, contrasena);
        System.out.println("Pulse enter para continuar...");
        String next=sc.nextLine();

        return dao.UsuarioDAO.iniciarSesion(usuario);
    }

    public static void registrarse(){
        limpiar();
        Scanner sc=new Scanner(System.in);

        System.out.println("Introduce el dni");
        String dni=sc.nextLine();
        System.out.println("Introduce el nombre");
        String nombre=sc.nextLine();
        System.out.println("Introduce el email");
        String email=sc.nextLine();
        System.out.println("Introduce la contraseña");
        String contrasena=sc.nextLine();

        Usuario usuario=new Usuario(dni, nombre, email, contrasena);
        dao.UsuarioDAO.resgistrarUsuario(usuario);
        System.out.println("Pulse enter para continuar...");
        String next=sc.nextLine();
    }

}
