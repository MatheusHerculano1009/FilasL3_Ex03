package view;

import br.edu.fateczl.fila.Fila;
import controller.EscalonadorController;
import model.Processo;

public class Principal {

	public static void main(String[] args) {
		
		Fila<Processo> fila = new Fila();
		EscalonadorController m = new EscalonadorController();
		Processo p1 = new Processo("notepad.exe", 5);
		Processo p2 = new Processo("write.exe", 2);
		Processo p3 = new Processo("chrome.exe", 3);
		Processo p4 = new Processo("acrobat.exe", 6);
		Processo p5 = new Processo("firefox.exe", 4);
		Processo p6 = new Processo("word.exe", 2);
		fila.insert(p1);
		fila.insert(p2);
		fila.insert(p3);
		fila.insert(p4);
		fila.insert(p5);
		fila.insert(p6);
		try {
			m.escalonador(fila);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}

