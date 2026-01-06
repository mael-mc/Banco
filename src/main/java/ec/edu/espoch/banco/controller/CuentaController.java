package ec.edu.espoch.banco.controller;

import ec.edu.espoch.banco.model.implementacion.CuentasAhorros;
import ec.edu.espoch.banco.model.interfaces.ICuentaAhorros;
import ec.edu.espoch.banco.model.objetos.CuentaAhorros;
import ec.edu.espoch.banco.view.PantallaCuentaAhorros;

public class CuentaController {
    
    private final ICuentaAhorros cuentaAhorros;
    private final PantallaCuentaAhorros pantallaCuentaAhorros;
    
    public CuentaController(PantallaCuentaAhorros pantalla){
        this.cuentaAhorros = new CuentasAhorros();
        this.pantallaCuentaAhorros= pantalla;
    }
    
    public void cuentaAhorrosController(){
        
        try {
            // crear un objeto de tipo cuenta
            CuentaAhorros cuenta = new CuentaAhorros(10, 5);
            
            float valor = Float.parseFloat(pantallaCuentaAhorros.getValor());
            int id = Integer.parseInt(pantallaCuentaAhorros.getId());
            cuenta.setId(id);
            boolean respCuenta = cuentaAhorros.consignar(valor, cuenta);
            pantallaCuentaAhorros.resultado(cuenta.getSaldo());
        } catch (Exception e) {
            pantallaCuentaAhorros.error();
        }
        
    }
}
