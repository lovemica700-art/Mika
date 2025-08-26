import java.util.Scanner;

public class vetor_2{
    public static Scanner LER = new Scanner(System.in);
    public static void main(String[] args) {

        int [] notasAlunos = gerarNotasAlunos(5);

        int media = calcularMedia(notasAlunos);

        System.out.println("Média da notas dos alunos: " + media);

        // encontrarNotaMiasAlta(notasAlunos, media);
    }

    // encontrarNotasMaisAlta
    //percorrer o vetor -> fazer um for de i=0 até i < quantidadedealunos
        //pegar a notaAluno vetor[i]
        //verificar se a nota do aluno > media
            //imprimo a nota


    public static int [] gerarNotasAlunos (int qtdalunos) {

        int nota [] = new int[qtdalunos];
        
        for (int i = 0; i < qtdalunos; i++) {
            nota[i] = lerInt();
            
        }
    }

    public static int calcularMedia(int[]notas){

        int soma = 0;

        int tamanho = notas.length;

        for (int i = 0; i < tamanho; i++) {

            soma += vetor[i];
        }
    }

    public static int lerInt(){
        
        int valor = 0;
        
        valor = LER.nextInt();

        return valor;
    }

}