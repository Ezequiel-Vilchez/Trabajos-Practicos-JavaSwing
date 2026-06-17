
public class Empleado {

    private int    id;
    private String nombre;
    private int    idDepartamento;      
    private String nombreDepartamento;  
    private String fotografia;          
    
    public Empleado(int id, String nombre, int idDepartamento,
                    String nombreDepartamento, String fotografia) {
        this.id = id;
        this.nombre = nombre;
        this.idDepartamento = idDepartamento;
        this.nombreDepartamento = nombreDepartamento;
        this.fotografia  = fotografia;
    }

    public Empleado(String nombre, int idDepartamento, String fotografia) {
        this(-1, nombre, idDepartamento, "", fotografia);
    }

    
    public int    getId(){ 
        return id; }
    
    public void   setId(int id){
        this.id = id; }

    public String getNombre(){ 
        return nombre; 
    }
    public void   setNombre(String n){ 
        this.nombre = n; 
    }

    public int    getIdDepartamento(){ 
        return idDepartamento; 
    }
    public void   setIdDepartamento(int d){ 
        this.idDepartamento = d; 
    }

    public String getNombreDepartamento(){
        return nombreDepartamento; 
    }
    public void   setNombreDepartamento(String nd){ 
        this.nombreDepartamento = nd; 
    }

    public String getFotografia(){ 
        return fotografia; 
    }
    public void   setFotografia(String f){ 
        this.fotografia = f; 
    }

    @Override
    public String toString() {
        return "Empleado{id=" + id + ", nombre=" + nombre + ", depto=" + nombreDepartamento + "}";
    }
}
