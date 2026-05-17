package model;

import interfaces.Pagavel;
import service.PagamentoInvalidoException;

public class Pedido implements Pagavel{
	
	private int codigo;
	private double valorProdutos;
	private double valorDesconto;

	public Pedido(int codigo, double valorProdutos, double valorDesconto) {
		this.codigo = codigo;
		this.valorProdutos = valorProdutos;
		this.valorDesconto = valorDesconto;
	}


	public int getCodigo() {
		return codigo;
	}


	public void setCodigo(int codigo) {
		this.codigo = codigo;
	}


	public double getValorProdutos() {
		return valorProdutos;
	}


	public void setValorProdutos(double valorProdutos) {
		this.valorProdutos = valorProdutos;
	}


	public double getValorDesconto() {
		return valorDesconto;
	}


	public void setValorDesconto(double valorDesconto) {
		this.valorDesconto = valorDesconto;
	}
	
	public double calcularTotal() throws PagamentoInvalidoException{
		
		if(getValorDesconto()>getValorProdutos()) {
			throw new PagamentoInvalidoException ("Desconto nao pode ser maior que o valor do produto ");
			
		}
		return getValorProdutos()-getValorDesconto();
		
	}


	@Override
	public String toString() {
	    return "Pedido " + codigo;
	}
	
	
	

}
