import java.util.Scanner;

public class vetor_3{
    public final static Scanner LER = new Scanner(System.in);
    public static void main(String[]args){

        int N =6;

        int[] vetor1 = criarVetor(N);
        System.out.println("Vetor 1");
        imprimirVetor(vetor1);

        int[] vetor2 = criarVetor(N);
        System.out.println("Vetor 2");
        imprimirVetor(vetor2);

        int[] vetor3 = somarVetor(vetor1, vetor2, N);
        System.out.println("Vetor3");
        imprimirVetor(vetor3);

        int numero =5;
        imprimirMaiores(vetor3, numero);
        imprimirMaiores(vetor2, numero);
        imprimirMaiores(vetor1, numero);

        int[] vetor4 = inverterVetor(vetor1);
        System.out.println("Vetor 1 invertido");
        imprimirVetor(vetor4);


    }

    public static int[] inverterVetor(int[] v){
        int tamanho = v.length;
        int[] vinv = new int[tamanho];
        for (int i = 0; i < tamanho; i++) {
            vinv[tamanho-1-i]= v[i];
            
        }

        return vinv;
    }

    public static void  imprimirMaiores(int[] v,int numero){
        for (int i = 0; i < v.length; i++) {
           
            if (v[i] > numero) {
                System.out.printf("%d",v[i]);
                
            }
        
        }
        System.out.println();
    }

    public static int [] somarVetor(int[] v1, int[] v2, int tamanho){
        int[] v3 = new int[tamanho];
        for (int i = 0; i < tamanho; i++) {
            v3[i] = v1[i]+ v2[i];
        }

        return v3;
    }

    public static void imprimirVetor(int[] v){

        for (int i = 0; i < v.length; i++) {
            System.out.printf(" %d ",v[i]);
            
        }
        System.out.println();
    }

    public static int[]criarVetor(int tamanho){
        int[] vetor = new int [tamanho];

        for (int i = 0; i < tamanho; i++) {
            vetor[i] = LER.nextInt();

            
        }
        return vetor;
    }
}