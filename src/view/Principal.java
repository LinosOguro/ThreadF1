package view;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.Semaphore;

import controller.Carro;

public class Principal {

	public static void main(String[] args) {
		System.out.println("GENTLEMEN, START YOUR ENGINES!\n");

		int permissoes = 5;
		Semaphore semaforo = new Semaphore(permissoes);

		for (int escuderia = 0; escuderia < 7; escuderia++) {
			for (int i = 1; i < 3; i++) {
				int idCarro = escuderia * 2 + i;
				Thread tCarro = new Carro(idCarro, escuderia, semaforo);
				tCarro.start();
			}
		}
		
//		Adicionar resultado final
		
		int tempo = 20000; // Espera todos terminarem
		try {
			Thread.sleep(tempo);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		String[] linhas = Carro.Resultados().split("\n");
		List<String[]> lista = new ArrayList<>();
		for (String linha: linhas) {
			if (!linha.isEmpty()) {
				lista.add(linha.split(";"));
			}
		}
		
		System.out.println("\n================== GRID DE LARGADA ==================");
		int pos = 1;
		for (String[] dados: lista) {
			System.out.println((pos++) + "º - Carro " + dados[0] + " (Escuderia " + dados[1] + ") - Melhor volta: " + dados[2] + "s.");
		}
	}
}
