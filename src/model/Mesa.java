package model;

public class Mesa {
    private int numero;
    private StatusMesa status;

    public Mesa(int numero) {
        this.numero = numero;
        this.status = StatusMesa.LIVRE;
    }

    public int getNumero() {
        return numero;
    }

    public StatusMesa getStatus() {
        return status;
    }

    public void ocupar() {
        status = StatusMesa.OCUPADA;
    }

    public void liberar() {
        status = StatusMesa.LIVRE;
    }

    public void chamarGarcom() {
        status = StatusMesa.CHAMANDO;
    }

	public void setStatus(StatusMesa ocupada) {
		
		
	}
}
