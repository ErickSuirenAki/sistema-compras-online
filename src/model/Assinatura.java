package model;

import interfaces.Pagavel;
import service.PagamentoInvalidoException;

public class Assinatura implements Pagavel{
	
	private String cliente;
	private double valorMensal;
	private int mesesContratados;

	
	public Assinatura(String cliente, double valorMensal, int mesesContratados) {
		this.cliente = cliente;
		this.valorMensal = valorMensal;
		this.mesesContratados = mesesContratados;
	}
	public String getCliente() {
		return cliente;
	}
	public void setCliente(String cliente) {
		this.cliente = cliente;
	}
	public double getValorMensal() {
		return valorMensal;
	}
	public void setValorMensal(double valorMensal) {
		this.valorMensal = valorMensal;
	}
	public int getMesesContratados() {
		return mesesContratados;
	}
	public void setMesesContratados(int mesesContratados) {
		this.mesesContratados = mesesContratados;
	}
	
	
	public double calcularTotal() throws PagamentoInvalidoException{
		
		if(getMesesContratados()<=0) {
			throw new PagamentoInvalidoException("Os meses contratados é menor ou igual a zero");
			
		}
		
		return getValorMensal() * getMesesContratados();
		
	}
	
	@Override
	public String toString() {
	    return "Assinatura - Cliente: " + cliente;
	}


}
