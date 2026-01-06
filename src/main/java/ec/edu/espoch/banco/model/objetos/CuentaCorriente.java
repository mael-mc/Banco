
package ec.edu.espoch.banco.model.objetos;

public class CuentaCorriente extends Cuenta {
     private float sobreprecio = 0;

    public CuentaCorriente(float saldo, float tasaAnual) {
        super(saldo, tasaAnual);
    }

    public float getSobreprecio() {
        return sobreprecio;
    }

    public void setSobreprecio(float sobreprecio) {
        this.sobreprecio = sobreprecio;
    }
    
    
}
