
package ec.edu.espoch.banco.model.implementacion;

import ec.edu.espoch.banco.model.interfaces.ICuentaCorriente;


public class CuentasCorrientes extends Cuentas implements ICuentaCorriente {
   
    
    @Override
    public boolean consignar (float cantidad){
        return false;
    }
    
    @Override
    public boolean retirar (float cantidad){
        return false;
    }
    
    @Override
    public void extractoMensual (){
    } 
    
    @Override
    public void imprimir() {
    }
}
