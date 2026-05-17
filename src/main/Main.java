package main;

import model.Assinatura;
import model.Pedido;
import model.ServicoEntrega;
import service.ProcessadorPagamentos;

public class Main {

	public static void main(String[] args) {
		ProcessadorPagamentos pp = new ProcessadorPagamentos();
		Pedido pedido = new Pedido(001, 150, 15);
		Assinatura assinatura = new Assinatura("Erick", 25, 10);
		ServicoEntrega entrega = new ServicoEntrega("UNIR", 13, 7.40);
		
		Pedido pedido_ = new Pedido(001, 150, 1500);
		Assinatura assinatura_ = new Assinatura("Erick", 25, -10);
		ServicoEntrega entrega_ = new ServicoEntrega("UNIR", 0, 7.40);
		
		
		pp.adicionarPagamento(pedido);
		pp.adicionarPagamento(assinatura);
		pp.adicionarPagamento(entrega);
		pp.adicionarPagamento(pedido_);
		pp.adicionarPagamento(assinatura_);
		pp.adicionarPagamento(entrega_);
		
		
		pp.processarPagamentos();
		


	}

}
