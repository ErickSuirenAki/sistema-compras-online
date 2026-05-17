package model;

import interfaces.Pagavel;
import service.PagamentoInvalidoException;

public class ServicoEntrega implements Pagavel{
	
	private String destino;
	private double distanciaKm;
	private double valorPorKM;
	
	public ServicoEntrega(String destino, double distanciaKm, double valorPorKM) {
		super();
		this.destino = destino;
		this.distanciaKm = distanciaKm;
		this.valorPorKM = valorPorKM;
	}
	public String getDestino() {
		return destino;
	}
	public void setDestino(String destino) {
		this.destino = destino;
	}
	public double getDistanciaKm() {
		return distanciaKm;
	}
	public void setDistanciaKm(double distanciaKm) {
		this.distanciaKm = distanciaKm;
	}
	public double getValorPorKM() {
		return valorPorKM;
	}
	public void setValorPorKM(double valorPorKM) {
		this.valorPorKM = valorPorKM;
	}
	
	public double calcularTotal() throws PagamentoInvalidoException{
		
		if(getDistanciaKm()<=0) {
			
			throw new PagamentoInvalidoException("Distancia não pode ser negativa");
			
		}
		
		
		return getDistanciaKm() * getValorPorKM();
		
	}
	
	@Override
	public String toString() {
	    return "Serviço de Entrega - Destino: " + destino;
	}

	
	

}
