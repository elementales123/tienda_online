package plantilla;

public class Usuario {

    private String dni;
    private String nombre;
    private String email;
    private String password;

    public Usuario(String dni, String nombre, String email, String password) {
        if(verificardni(dni)){
            this.dni = dni;
        }else{
            throw new IllegalArgumentException("Error en el dni");
        }

        if(verificarnombre(nombre)){
            this.nombre = nombre;
        }else{
            throw new IllegalArgumentException("Error en el nombre");
        }

        if(verificargmail(email)){
            this.email = email;
        }else{
            throw new IllegalArgumentException("Error en el nombre");
        }

        if(verificarpassword(password)){
            this.password = password;
        }else{
            throw new IllegalArgumentException("Error en el nombre");
        }
    }

    public Usuario(String nombre, String password) {
        if(verificarnombre(nombre)){
            this.nombre = nombre;
        }else{
            throw new IllegalArgumentException("Error en el dni");
        }

        if(verificarpassword(password)){
            this.password = password;
        }else{
            throw new IllegalArgumentException("Error en el nombre");
        }
    }

    public String getDni() {
        return dni;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public boolean verificardni(String dni){
        if(!(dni.length()==9)){
            return false;
        }

        if(!(Character.isLetter(dni.charAt(8)))){
            return false;
        }

        for(int i=0;i<dni.length()-1;i++){
            if(!(Character.isDigit(dni.charAt(i)))){
                return false;
            }
        }
        return true;
    }

    public boolean verificarnombre(String nombre){
        if(nombre.length()<=100&&!(nombre.length()==0)){
            return true;
        }else{
            return false;
        }
    }

    public boolean verificargmail(String email){
        String dominio = email.substring(email.length() - 10);

        if(email.length()<=100&&!(email.length()==0)){
            if (dominio.equals("@gmail.com")){
                return true;
            }
            return false;
        }else{
            return false;
        }
    }

    public boolean verificarpassword(String password){
        if(password.length()<=100&&!(password.length()==0)){
            return true;
        }else{
            return false;
        }
    }

}
