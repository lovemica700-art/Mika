import java.util.Scanner;

public class vetor4 {
    public final static Scanner LER = new Scanner(System.in);

    public static void main(String[] args) {

        int[] vet1 = criarVetorAleatorio(5, 10);
        imprimirVetor(vet1);

        alterarVetorPorReferencia(vet1);
        imprimirVetor(vet1);

        int[] vet2 = criarVetorAleatorio(10, 5);
        imprimirVetor(vet2);

        

        int a = 5;
        System.out.println(" a do main "+a);
        dobrarValor(a);
        System.out.println("a do main depoi do método "+ a);
        
    }

    public static void dobrarValor(int b){
        b = b *2;
        System.out.println("b do método: "+b);
    }
    public static int[] criarVetorAleatorio(int tamanho, int maxValor){

        int[] vetor = new int [tamanho];

        for (int i = 0; i < vetor.length; i++) {
            vetor[i] = (int) (Math.random()*maxValor);

            
        }
        return vetor;
    }

    public static void imprimirVetor(int[] vet){

        for (int i = 0; i < vet.length; i++) {
            System.out.printf(" %d ",vet[i]);
            
        }
        System.out.println();
    }

    public static int[] concatenarVetores(int [] vet1, int[] vet2){
        int tamanho1 = vet1.length;
        int tamanho2 = vet2.length;

        int [] vet3 = new int[tamanho1 + tamanho2];

        for (int i = 0; i < tamanho1; i++) {
            vet3[i] = vet1[i];
            
        }

        for (int i = 0; i < tamanho2; i++) {
            vet3[tamanho1+i]= vet2[i];
        }

        return vet3;
    }

   public static void alterarVetorPorReferencia(int[] vet){
        for (int i = 0; i < vet.length; i++) {
            vet[i] *= 2;
        }
   }

}
