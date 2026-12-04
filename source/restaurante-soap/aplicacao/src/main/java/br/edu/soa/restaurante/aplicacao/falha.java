package br.edu.soa.restaurante.aplicacao;

public class falha  extends RuntimeException{
	
	public enum Tipo {
	    VALIDACAO,
	    NAO_ENCONTRADO,
	    CONFLITO,
	    INTERNO
	}
    
	
	private final String codigo;
	private final Tipo tipo;
	
	public falha(String codigo,Tipo tipo, String mensagem) {
		
		super(mensagem);
		
		this.codigo = codigo;
		this.tipo = tipo;
	}
	
	public String codigo() {
		return codigo;
	}

    public Tipo tipo() {
    	    return tipo;
    }
    
    public static falha invalido(String mensagem) {
    	    return new falha("ENTRADA_INVALIDA", Tipo.VALIDACAO, mensagem);
    }
    
    public static falha conflito(String codigo, String mensagem) {
    	   return new falha(codigo, Tipo.CONFLITO, mensagem);
    }
}