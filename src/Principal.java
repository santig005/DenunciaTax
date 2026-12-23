import java.util.ArrayList;

public class Principal
{   
    static ArrayList<Propietario>flotasPlataforma=new ArrayList<>();
    
    public static void main(String[] args){
        main();
    }
    
    // Menu de usuarios: las demas clases vuelven aqui
    public static void main(){
        
        int user = Entradas.pedirOpcion();
        
        // Primero se deben crear los propietarios
        
        if(user==1){
            Denuncia.crearDenuncia(flotasPlataforma);
            Entradas.deseoPasajero(flotasPlataforma);
            
        }
        else if(user==2){
            flotasPlataforma = Propietario.loginPropietario(flotasPlataforma);
            
        }
        else if(user==3){
            Taxi.loginTaxista(flotasPlataforma);
        }
        else{
            Persistencia.fin();
        }
        

    }
}
