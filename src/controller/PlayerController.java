package controller;

import br.aluno.LuizFernando.ListaGenerica.ListaEncadeada;
import model.Musica;

public class PlayerController {
	public PlayerController() {
		super();
	}

	public void adicionaMusica(ListaEncadeada<Musica> lista, String musica) {
		String[] infoMusica = musica.split(";");
		String titulo = infoMusica[0];
		String artista = infoMusica[1];
		int duracao = Integer.parseInt(infoMusica[2]);
		Musica novaMusica = new Musica(titulo, artista, duracao);

		try {
			lista.addLast(novaMusica);
			exibirPlaylist(lista);
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}

	public void removeMusica(ListaEncadeada<Musica> lista, int posicao) {
		try {
			lista.remove(posicao);
			exibirPlaylist(lista);
		} catch (Exception e) {
			System.err.println(e.getMessage());
		}
	}

	public void executaPlaylist(ListaEncadeada<Musica> lista) {
		Thread t = new Thread();
		
		
		try {
			if(lista.isEmpty()) {
				throw new Exception("Lista vazia!");
			}
			
			for (int i = 0; i < lista.size(); i++) {
				Musica m = lista.get(i);
				int duracao = m.duracao * 1000;
				System.out.println(m);
				t.sleep(duracao);				
			}
		} catch (Exception e) {
			System.err.println(e.getMessage());
		}
	}
	
	private void exibirPlaylist(ListaEncadeada<Musica> lista) {
		System.out.println("Musicas na playlist: ");
		for(int i = 0; i < lista.size(); i++) {
			try {
				System.out.println(lista.get(i));
			} catch (Exception e) {
				System.err.println(e.getMessage());
			}
		}
		System.out.println(" ");
	}
}
