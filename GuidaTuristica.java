package it.uf.museo;

import java.util.ArrayList;
import java.util.List;

public class GuidaTuristica {
    private final String nome;
    private final String cognome;
    private final int matricola;

    private final List<Visita> visite = new ArrayList<>();

    public GuidaTuristica(String nome, String cognome, int matricola) {
        this.nome = nome;
        this.cognome = cognome;
        this.matricola = matricola;
    }

    public String getNome() {
    	return nome;
    	}
    
    public String getCognome() {
    	return cognome; 
    	}
    
    public int getMatricola() {
    	return matricola; 
    	}

    void assegnaVisita(Visita v) { 
    	visite.add(v); 
    	}
    
    public List<Visita> getVisite() {
    	return List.copyOf(visite);
    	}
}
