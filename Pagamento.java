package it.uf.museo;


public class Pagamento {
    private final int importo;
    private final TipoPagamento tipo;
    private StatoPagamento stato = StatoPagamento.Pendente;

    public Pagamento(int importo, TipoPagamento tipo) {
        if (importo < 0) throw new IllegalArgumentException("Importo negativo");
        this.importo = importo;
        if (tipo == null) {
            throw new NullPointerException();
        }
        this.tipo = tipo;
    }

    public int getImporto() {
    	return importo;
    	}
    
    public TipoPagamento getTipo() {
    	return tipo;
    	}
    
    public StatoPagamento getStato() {
    	return stato;
    	}

    public void marcaConfermato() {
    	this.stato = StatoPagamento.Confermato;
    	}
    
    public void marcaRifiutato() {
    	this.stato = StatoPagamento.Rifiutato;
    	}
}
