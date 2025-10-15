package classes;

public class Quartos {

		
		boolean disponibilidade;
		int concluirReserva;
				
		public void metodoQuartos(int qntdDisponiveis) {
			
			
			if(qntdDisponiveis < 1) {
				disponibilidade = false;
				System.out.println("Não há quartos disponíveis!");
				System.out.println("=----------------------------------------=\n");
			}
			
			else {
				disponibilidade = true;
				System.out.println("Há " + qntdDisponiveis + " quartos disponíveis.");
				System.out.println("Conluir reserva?");
				System.out.println("Insira '1' para concluir ou insira outro número para abortar.");
			}
		}

}