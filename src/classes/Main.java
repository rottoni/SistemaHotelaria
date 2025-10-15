package classes;

import java.util.Scanner;

public class Main {

	public static void main (String[]args) {
		System.out.println("=-----------------------------------------=");
		System.out.println("      Rafael Ramos Ottoni de Castro");
		System.out.println("         Matrícula: 2322130069");
		System.out.println("=----------------------------------------=");
		System.out.println("    Bem vindo ao sistema de hotelaria!");
		System.out.println("=----------------------------------------=\n");
				
		Hospede hospede1 = new Hospede();
		Scanner texto = new Scanner(System.in);
		
		System.out.println("Por favor cadastre seu hóspede\n");
		System.out.println("Insira o nome do hóspede: ");
		hospede1.nome = texto.nextLine();
		System.out.println("Insira o CPF do hóspede: ");
		hospede1.cpf = texto.nextLine();
		System.out.println("Insira o endereço do hóspede: ");
		hospede1.endereco = texto.nextLine();
		System.out.println("Insira a nacionalidade do hóspede: ");
		hospede1.nacionalidade = texto.nextLine();
		System.out.println("Insira a cidade de origem do hóspede: ");
		hospede1.cidadeOrigem = texto.nextLine();
		
		System.out.println("=----------------------------------------=\n");
		
		int quartosDisponiveis = 10;
		Quartos vejamos = new Quartos();
		vejamos.metodoQuartos(quartosDisponiveis);
		
		if (quartosDisponiveis > 0) {
			
			vejamos.concluirReserva = texto.nextInt();
			
			if (vejamos.concluirReserva != 1) {
				System.out.println("Até a próxima!\n");
				System.out.println("=----------------------------------------=\n");
			}
			
		else {
			
		System.out.println("Quantos dias irá durar a estadia?");
		int estadia = texto.nextInt();
		Fatura faturas = new Fatura();
		faturas.sistemaFaturas(estadia);
		
		System.out.println("=----------------------------------------=\n");
		
		Solicitacoes sol = new Solicitacoes();
		
		System.out.println("Ao longo da estadia, quantas solicitacoes serão feitas dos seguintes tipos?");
		System.out.println("Solicitações de refeições no restaurante?");
		sol.solRestaurante = texto.nextInt();
		System.out.println("Solicitações de limpezas de quarto?");
		sol.solLimpeza = texto.nextInt();
		System.out.println("Solicitações de troca de toalhas?");
		sol.solToalhas = texto.nextInt();
		System.out.println("Solicitações de troca de lençóis?");
		sol.solLencois = texto.nextInt();
		System.out.println("Solicitações de itens do frigobar?");
		sol.solFrigobar = texto.nextInt();
		
		System.out.println("=----------------------------------------=\n");
		
		System.out.println("A quantidade total em reais que será paga pelo hóspede é de");
		int total = (estadia * 100) + (sol.solFrigobar*15) + (sol.solLencois * 10) + (sol.solToalhas * 10) + 
				(sol.solLimpeza * 15) + (sol.solRestaurante * 40);
		System.out.println(total + " reais.\n");
		
		System.out.println("=----------------------------------------=\n");
		
		texto.close();
		}
		}
		
	}

}
