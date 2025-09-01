package view;
import controller.Ordenacao;
public class Main {

	public static void main(String[] args) {
		Ordenacao od=new Ordenacao();
		int inicio=0;
		int[] vet1={74,20,74,87,81,16,25,99,44,58};
		int fim1= vet1.length-1;
		od.ordenacao(vet1, inicio, fim1);
		int[] vet2={44,43,42,41,40,39,38};
		int fim2= vet2.length-1;
		od.ordenacao(vet2, inicio, fim2);
		int[] vet3={44,43,42,41,40,39,38};
		int fim3= vet3.length-1;
		od.ordenacao(vet3, inicio, fim3);


		
	}

}
