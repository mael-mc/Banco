
package ec.edu.espoch.banco.model.implementacion;

import ec.edu.espoch.banco.model.objetos.Cuenta;

public class Cuentas {
   
    public boolean consignar (float cantidad, Cuenta cuenta) {
        
        //Consignar una cantidad
        float nuevosaldo= cuenta.getSaldo()+cantidad;
        cuenta.setSaldo(nuevosaldo);
        return true;
    }
    
    public boolean retirar (float cantidad){
        return false;
    }
    
    public void calcularInteres(){
    }
    
    public void extractoMensual (){
    } 
    
    public void imprimir (){
    }
}
