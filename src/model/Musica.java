package model;

public class Musica {
	public String titulo;
	public String artista;
	public int duracao;
	
	public Musica(String titulo, String artista, int duracao) {
		this.titulo = titulo;
		this.artista = artista;
		this.duracao = duracao;
	}
	
	@Override
	public String toString() {
		return "Musica: "+titulo+ " - Artista: "+artista+" - Duracao: "+duracao;
	}
}
