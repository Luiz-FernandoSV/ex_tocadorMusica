package view;

import javax.swing.JOptionPane;

import br.aluno.LuizFernando.ListaGenerica.ListaEncadeada;
import controller.PlayerController;
import model.Musica;

public class Principal {

	public static void main(String[] args) {
		ListaEncadeada<Musica> lista = new ListaEncadeada<Musica>();
		PlayerController controller = new PlayerController(); 
		
		int opc = 0;
		while(opc != 9) {
			opc = Integer.parseInt(JOptionPane.showInputDialog("Insira uma opção: \n 1 - Adicionar Música \n 2 - Remover Música \n 3 - Executar Playlist \n 9 - Finalizar"));
			switch(opc) {
			case 1:
				String titulo = JOptionPane.showInputDialog("Insira o titulo da música: ");
				String artista = JOptionPane.showInputDialog("Insira o/a artista: ");
				String duracao = JOptionPane.showInputDialog("Insira a duração da música: ");
				
				String musica = titulo+";"+artista+";"+duracao;
				
				controller.adicionaMusica(lista, musica);
				break;
			case 2:
				int posicao = Integer.parseInt(JOptionPane.showInputDialog("Insira a posição da música a ser removida:"));
				controller.removeMusica(lista, posicao);
				break;
			case 3:
				controller.executaPlaylist(lista);
				break;
			case 9:
				System.out.println("Fim do programa!");
				break;
				default:
					System.out.println("Opcao Invalida!");
					break;
			}
		}

	}

}
