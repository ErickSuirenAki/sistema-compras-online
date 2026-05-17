package interfaces;

import service.PagamentoInvalidoException;

public interface Pagavel {
	
	double calcularTotal() throws PagamentoInvalidoException;
	
}
