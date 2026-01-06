package ec.edu.espoch.banco.model.implementacion;

import ec.edu.espoch.banco.model.interfaces.ICuentaAhorros;
import ec.edu.espoch.banco.model.objetos.CuentaAhorros;

public class CuentasAhorros extends Cuentas implements ICuentaAhorros {
    
      @Override
      public boolean consignar (float cantidad, CuentaAhorros cuentaAhorros) {
       // se puede consignar dinero si la cuenta esta activa
       //Debe invocar al metodo heredado
        boolean resp = false;
         if (cuentaAhorros.isActiva()) {
            resp = super.consignar(cantidad, cuentaAhorros);
        }      
        return resp;
    }
    
    @Override
    public boolean retirar (float cantidad) {
        return false;
    }
    
 
    @Override
    public void extractoMensual (){
        
    }
    
    @Override
    public void imprimir(){
        
    }
}
