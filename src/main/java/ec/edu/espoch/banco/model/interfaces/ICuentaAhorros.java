
package ec.edu.espoch.banco.model.interfaces;

import ec.edu.espoch.banco.model.objetos.CuentaAhorros;


public interface ICuentaAhorros {
    
    public boolean consignar (float cantidad, CuentaAhorros cuentaAhorros);
    public boolean retirar (float cantidad);
    public void extractoMensual();
    public void imprimir();
}
