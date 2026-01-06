
package ec.edu.espoch.banco.model.interfaces;


public interface ICuentaCorriente {
    
    public boolean consignar (float cantidad);
    public boolean retirar (float cantidad);
    public void extractoMensual();
    public void imprimir();
}
