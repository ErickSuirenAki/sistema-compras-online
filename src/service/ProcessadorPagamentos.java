package service;

import java.util.ArrayList;
import interfaces.Pagavel;
public class ProcessadorPagamentos {
	
	ArrayList<Pagavel> pagamentos;
	
	
	
	public ProcessadorPagamentos() {
		this.pagamentos = new ArrayList<>();
		
	}

	public void adicionarPagamento(Pagavel pagamento) {
		pagamentos.add(pagamento);
	}
	
	public void processarPagamentos() {
	    for (Pagavel p : pagamentos) {
	        try {
	            double total = p.calcularTotal();
	            System.out.println(p); 
	            System.out.println("Total a pagar: R$ " + total);
	        } catch (PagamentoInvalidoException e) {
	            System.out.println("Erro ao processar pagamento:");
	            System.out.println(e.getMessage()); 
	        }
	    }
	}

}	
