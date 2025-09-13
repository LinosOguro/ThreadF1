/*	Você foi contratado para automatizar um treino de Fórmula 1. As regras estabelecidas pela
	direção da provas são simples:
	“No máximo 5 carros das 7 escuderias[equipe] (Cada escuderia tem 2 carros diferentes,
	portanto, 14 carros no total) presentes podem entrar na pista simultaneamente, mas apenas
	um carro de cada equipe. O segundo carro deve ficar à espera, caso um companheiro de
	equipe já esteja na pista. Cada piloto deve dar 3 voltas na pista. O tempo de cada volta 
	deverá ser exibido e a volta mais rápida de cada piloto deve ser armazenada para, ao final, 
	exibir o grid de largada, ordenado do menor tempo para o maior.”
  
 */
package controller;

import java.text.DecimalFormat;
import java.util.concurrent.Semaphore;

public class Carro extends Thread {

	private int idCarro;
	private int escuderia;
	private Semaphore semaforo;
	private static boolean[] equipePista = new boolean[7];
	private double melhorVolta = Double.MAX_VALUE;
	public static StringBuilder resultados = new StringBuilder();
	private static Object lock = new Object();
	private DecimalFormat df = new DecimalFormat("0.000");
	private String melhorVoltaFormatada;

	public Carro(int idCarro, int escuderia, Semaphore semaforo) {
		this.idCarro = idCarro;
		this.escuderia = escuderia;
		this.semaforo = semaforo;
	}

	@Override
	public void run() {
		int tempo = 1000;
		try {
			entrarPista();

			for (int i = 1; i < 4; i++) {
				double tempoVolta = ((Math.random() * 30) + 60);
				String voltaFormatada = df.format(tempoVolta);
				System.out.println("Carro #" + idCarro + " (escuderia " + escuderia + ") fez a volta " + i + " em "
						+ voltaFormatada + "s.");
				if (tempoVolta < melhorVolta) {
					melhorVolta = tempoVolta;
					melhorVoltaFormatada = df.format(melhorVolta);
				}
				sleep(tempo);
			}

			synchronized (resultados) {
				resultados.append(idCarro).append(";").append(escuderia).append(";").append(melhorVoltaFormatada).append("\n");
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			sairPista();
		}
	}

	private void entrarPista() throws InterruptedException {
		semaforo.acquire();
		synchronized (lock) {
			while (equipePista[escuderia]) {
				lock.wait();
			}
			equipePista[escuderia] = true;
		}
	}

	private void sairPista() {
		synchronized (lock) {
			equipePista[escuderia] = false;
			lock.notifyAll();
		}
		semaforo.release();
	}

	public static String Resultados() {
		return resultados.toString();
	}
}
