package it.uf.museo;

import java.util.ArrayList;
import java.util.List;

public class Museo {
    private final String nome;
    private final List<Visita> visite = new ArrayList<>();

    public Museo(String nome) {
    	this.nome = nome;
    	}

    public String getNome() {
    	return nome;
    	}
    
    public List<Visita> getVisite() {
    	return List.copyOf(visite);
    	}

    public void aggiungiVisita(Visita visita) {
    	visite.add(visita);
    	}
    
    public void rimuoviVisita(Visita visita) {
    	visite.remove(visita);
    	}
    
}
