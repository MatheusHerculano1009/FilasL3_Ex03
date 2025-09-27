package controller;

import br.edu.fateczl.fila.Fila;
import model.Processo;

public class EscalonadorController {

	public EscalonadorController() {
		super();
	}
	
	public void escalonador(Fila<Processo> fila) throws Exception {
		while (!fila.isEmpty()) {
			Processo processo = fila.remove();
			System.out.println("Processo " +processo.nome+ " esta sendo EXECUTADO");
			if (processo.qteRetornos > 1) {
				processo.qteRetornos -= 1;
				fila.insert(processo);
			} else {
				System.out.println("Processo " +processo.nome+ " TERMINOU de executar");
			}
		}
	}
	
	
}
