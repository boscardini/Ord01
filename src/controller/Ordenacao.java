package controller;
import br.edu.fateczl.QuickSort;
public class Ordenacao {
	public Ordenacao() {
		super();
	}
	public void ordenacao(int[] vetor, int inicio,int fim) {
		QuickSort op = new QuickSort();
		int vet[]= op.quickSort(vetor, inicio, fim);
		for (int i:vetor) {
		System.out.println(i+"");
		}
		System.out.println("******************************************");
	}

}
