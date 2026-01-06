package ec.edu.espoch.banco.view;

import ec.edu.espoch.banco.controller.CuentaController;

public class PantallaCuentaAhorros {
    
    private final CuentaController controlador;
    
    public PantallaCuentaAhorros() {
        this.controlador= new CuentaController(this);
    }
    
    public void btnEnviar(){
        controlador.cuentaAhorrosController();
    }
    
    public String getId (){
        return "1";
    }
    
    public String getValor(){
        return "Juan";
    }
    
    public void error(){
        System.out.println("Error, llame al admin del sistema...");
    }
    
    public void resultado (float saldoActual){
        System.out.println("Saldo actual:"+saldoActual);
    }
}
