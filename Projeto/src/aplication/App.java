package aplication;

import entities.AviaoCarga;
import entities.Caminhao;

import java.util.ArrayList;
import java.util.Scanner;

public class App {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);

		AviaoCarga aviao = new AviaoCarga(0.30f, 0.80f, 500.0f, 250.0f, 20.0f, 0.25f, 40.0f);
		Caminhao caminhao = new Caminhao(0.10f, 0.50f, 100.0f, 80.0f, 2, "Gasolina", "Pacote");

		ArrayList<String> pedidos = new ArrayList<String>();
		
		boolean flag = false;
		
		while (flag == false) {

		serviço(aviao, caminhao, pedidos, scan);

		System.out.println("");
		System.out.println("--------------------------------");
		System.out.println("");

		System.out.println("Deseja reaizar outro pedido? ");
		System.out.println("S");
		System.out.println("N");

		String finalizaServiço = scan.next();
		scan.nextLine();

		if (finalizaServiço.equalsIgnoreCase("S")) {
			flag = false;
			System.out.println("Redirecionando... ");
			System.out.println("");

		} else if (finalizaServiço.equalsIgnoreCase("N")){
			System.out.println("Serviço finalizado!! ");
			scan.close();
			flag = true;
		}
		
		}

	}

	public static void serviço(AviaoCarga aviao, Caminhao caminhao, ArrayList pedidos, Scanner scan) {

		System.out.println("Bem vindo ao sistema de logiística! ");

		try {
			System.out.println("Por favor, informe a distância: ");
			Float distancia = (Float) scan.nextFloat();
			scan.nextLine();


			System.out.println("Por favor, informe o peso: ");
			Float peso = (Float) scan.nextFloat();
			scan.nextLine();


			Float resultadoCaminhaoFrete = caminhao.calcularFrete(distancia, peso);
			Float resultadoCaminhaoPrazo = caminhao.calcularPrazo(distancia);
			System.out.println("O valor do frete por caminhão é igual a: R$" + resultadoCaminhaoFrete);
			System.out.println("O tempo de entrega será de: " + resultadoCaminhaoPrazo + " dias");

			System.out.println("");
			System.out.println("--------------------------------");
			System.out.println("");

			Float resultadoAviaoFrete = aviao.calcularFrete(distancia, peso);
			Float resultadoAviaoPrazo = aviao.calcularPrazo(distancia);
			System.out.println("O valor do frete por avião é igual a: R$" + resultadoAviaoFrete);
			System.out.println("O tempo de entrega será de: " + resultadoAviaoPrazo + " dias");

			System.out.println("");
			System.out.println("--------------------------------");
			System.out.println("");

			String resultadoStringAvião = resultadoAviaoFrete.toString();
			String resultadoStringPrazoAvião = resultadoAviaoPrazo.toString();
			
			String resultadoStringCaminhão = resultadoCaminhaoFrete.toString();
			String resultadoStringPrazoCaminhão = resultadoCaminhaoPrazo.toString();

			System.out.println("Qual modelo deseja?");
			System.out.println("A - Avião");
			System.out.println("B - Caminhão");
			String escolhaUsuario = scan.next();
			escolhaUsuario = escolhaUsuario.toString();
			scan.nextLine();


			if (escolhaUsuario.equalsIgnoreCase("A")) {

				String posiçãoArray = """
						Tipo de Transporte: Avião
						Valor: R$ %s
						Prazo de entrega: %s dias
						""";

				String camposFormatados = posiçãoArray.formatted(resultadoStringAvião, resultadoStringPrazoAvião);

				
				pedidos.add(camposFormatados);
				
				
				for (int i = 0; i < pedidos.size(); i++) {
					System.out.println(pedidos.get(i));
					
				}
				


			} else if (escolhaUsuario.equalsIgnoreCase("B")) {
				
				String posiçãoArray = """
						Tipo de Transporte: Caminhão
						Valor: R$ %s
						Prazo de entrega: %s dias
						""";
				
				String camposFormatados = posiçãoArray.formatted(resultadoStringCaminhão, resultadoStringPrazoCaminhão);
				pedidos.add(camposFormatados);
				
				for (int i = 0; i < pedidos.size(); i++) {
					System.out.println(pedidos.get(i));
					
				}
				
			}
			

		} catch (Exception e) {
			System.out.println("Valor invalido!");
			System.out.println("Valor de entrada não compativel");
			scan.nextLine();

		} finally {
		
		}
		
	}

}