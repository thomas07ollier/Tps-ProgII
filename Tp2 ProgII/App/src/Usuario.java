    public class Usuario {
        private String nombre;
        private int edad;
        private String correo;
        private int telefono;


    public Usuario (){
    }

    public Usuario(String nombre){
        this.nombre = nombre;
    }

    public Usuario(String nombre, int edad){
        this.nombre = nombre;
        this.edad = edad;
    }

    public void ActualizarPerfil(String correo){
        this.correo = correo;
    }

    public void ActualizarPerfil(String correo, int telefono){
        this.correo = correo;
        this.telefono = telefono;
    }

    
   public void getNombre(String nombre){
    this.nombre = nombre; 
   }

   public String setNombre(){
    return this.nombre;
   }
    
    public void getEdad (int edad){
        this.edad = edad;

    }

    public int setEdad(){
        return this.edad;
    }

    public void getCorreo (String correo){
        this.correo = correo;

    }

    public String setCorreo(){
        return this.correo;

    }

    public void getTelifono (int telefono){
        this.telefono =telefono;
    }

    public int setTelefono(){
        return this.telefono;
    }

    



}
