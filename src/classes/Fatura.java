package classes;

public class Fatura {
	
		int numeroFaturasParciais;
		int numeroFaturasTotais;
		int diasExtras = 0;
		int faturafinal = 0;
		
		public void sistemaFaturas(int estadia) {
			
			numeroFaturasParciais = estadia/7;
			if (estadia % 7 != 0) {
			 diasExtras = estadia % 7;
			 faturafinal++;
			}
			
		System.out.println("Serão cobradas " + numeroFaturasParciais + " faturas parciais semanais.");
		if (faturafinal == 0) {
			System.out.println("Não há necessidade de pagar uma fatura final");
		}
		else {
			System.out.println("Haverá uma fatura final para os " + diasExtras + " dia(s) que não são(serão)");
			System.out.println("coberto(s) pelas faturas parciais semanais.");
			numeroFaturasTotais = numeroFaturasParciais + 1;
			System.out.println("Ao todo, serão " + numeroFaturasTotais + " faturas a serem pagas pela estadia\n");
		}
		
		}
		

}
