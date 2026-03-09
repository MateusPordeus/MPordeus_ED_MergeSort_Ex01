package view;
import controller.ClasseControllerEx1;

public class MainEx1 {

	public static void main(String[] args) {
		ClasseControllerEx1 cc1 = new ClasseControllerEx1();

		int Vet1[] = {74,20,74,87,81,16,25,99,44,58};
		int Vet2[] = {74,20,74,87,81,16,25,99,44,58};
		int tam = Vet1.length;
		
		System.out.print("Ordenação por Bubble Sort: ");
		Vet1 = cc1.FBubble1(Vet1, tam);
	    for(int i = 0; i < tam; i++) {
	    	System.out.print(+Vet1[i]+" ");
	    }
	   	
	    System.out.println("");
	    
	    System.out.print("Ordenação por Merge Sort: ");
		Vet2 = cc1.FMergeRec1(Vet2, 0, Vet2.length-1);
		
	    for(int i : Vet2) {
	    	System.out.print(i+ " ");
	    }
	}

}
