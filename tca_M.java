/*Passos até a conclusão
1- ler arquivo
    FEITO
    1.1- implementar apresentação

2- imprimir questões
    FEITO
3- verificar resultado
    FEITO
4-implementar variavel para nomear o jogador
    FEITO
5- implementar codigo do professor
    FEITO
6- verificação do codigo
    FEITO
 */

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;


public class tca_M{

    public static Scanner LER = new Scanner(System.in);

    public static int acertos = 0;
    public static int erros = 0;

    //imprimir vetor String
    public static void printVetorString(String[] txt) {
        for (int i = 0; i < txt.length; i++) {
            System.out.println(txt[i]);
        }
    }

    public static void main(String [] args){

        imprimir("");
        imprimir("Qual é o seu nome.... ");
        String nome= LER.next();

        String [] texto = {"................................................................",
                            "                                                               ",
                            "*************** BEM VINDO AO QUIZ FIM DA LINHA ****************",
                            "                                                               ",
                            "*************************** REGRAS ****************************",
                            "Neste quiz temos algumas regras especificas:",
                            "* Não use chatGPT, Google ou outra ajuda externa, aconselhamos que cada um teste suas proprias abilidades;",
                            "* Por favor responda esclusivamente as pergunats feitas;",
                            "                                                             ",
                            "                                                               ",
                           
                            "****************** SEJA BEM VINDO AO QUIZ DE LP1  " +nome+ " ****************",


                          };

        printVetorString(texto);


        String [][] questionario = new String[10][6];

        lerDoArquivo("perguntas.txt", questionario);

        impriQuestoes(questionario, nome);

        //Resultado final 
        setCor256(37);
        imprimir("\n=================RESULTADO FINAL=================");
        resetColor();
        
        imprimir("Jogador:" +nome);

        imprimir("Acertos: "+acertos);

        imprimir("Erros: "+erros);


    }

/**
 * imput: nome do arquivo
 */
 
    public static void lerDoArquivo(String nomeArquivo, String [][] questionario) {
        
        // tentando abrir o arquivo para leitura
        try (FileReader reader = new FileReader(nomeArquivo);
             BufferedReader bufferedReader = new BufferedReader(reader)) {

            String linha;
            int i =0;

            
            
            // Lê cada linha do arquivo até chegar ao fim (null)
            while (true) {
                // Tenta ler a próxima linha
                linha = bufferedReader.readLine();
                
                // Testa a condição de PARADA
                if (linha == null) {
                    // Se for nulo, chegamos ao final do arquivo, então saímos do loop.
                    break;
                }
                

                //System.out.println(linha);


                
                String[] linhaSeparada = new String[11];
                
                linhaSeparada = linha.split(";");

                //System.out.println(linhaSeparada[2]);

                questionario[i][0]= linhaSeparada[0];
                questionario[i][1]= linhaSeparada[1];
                questionario[i][2]= linhaSeparada[2];
                questionario[i][3]= linhaSeparada[3];
                questionario[i][4]= linhaSeparada[4];
                questionario[i][5]= linhaSeparada[5];

              i++;
               
            }
            
            System.out.println("Sucesso: Dados lidos de " + nomeArquivo);
           

        } catch (IOException e) {
            // Se o arquivo não existir, retorna a mensagem de erro e uma string vazia/padrão
            System.err.println("Erro ao ler o arquivo '" + nomeArquivo + "' (ou arquivo não existe): " + e.getMessage());
            
        }
    }

    public static void impriQuestoes (String[][] questionario, String nome){

        
        for(int i = 0; i< questionario.length; i ++){
             

            if(questionario[i][0] == null){
                continue;
            }

               
                 
            
            imprimir("\n-----------------------------------------------");
            imprimir("Categoria: " + questionario[i][0]);
            imprimir("");
            imprimir("PERGUNTA  " +(i+1)+":  "+questionario[i][1]);
            imprimir("\n-----------------------------------------------");

            //loop para imprimir as alternativas

            for (int alt = 2; alt <= 4; alt++) {
                
                if (questionario[i][alt] != null && !questionario[i][alt].isEmpty()) {
                    imprimir((alt-1)+" - "+questionario[i][alt]);
                }
            }
            int escolha;

            //do while para validar a escolha
            do {
                imprimir("\n Digite o número da alternativa escolhida:");

             while (!LER.hasNextInt()){
                imprimir("Digite apenas número!");
                LER.next();
             }

             escolha = LER.nextInt();

            } while(escolha > 4);// enquanto a resposta digitada for menor que 4 sera valido 


            
            // Resposta correta
            int respostaCorreta = Integer.parseInt(questionario[i][5]);

            // //Switch- case
          
               
             if (escolha==respostaCorreta) {
                 acertos++;
    
                 imprimir("Parabéns resposta correta *-*");
                  imprimir("");
                    
             }else if (escolha != respostaCorreta) {
                 erros++;
                 imprimir("Resposta incorreta"+ nome );
                 imprimir("");
            }
             

            setCor256(32);
            imprimir("Quantidade de acertos: "+acertos);
            imprimir("");
            resetColor();
            setCor256(31);
            imprimir("Quantidade de erros: " +erros);
            resetColor();
            imprimir("");
        }     
            
       

      
    }

    // Define a cor do texto do console usando o modo de 256 cores.
    // @param cor O número da cor (0-255).

    public static void resetColor() {
        System.out.print("\u001b[0m");
    }

   public static void setCor256(int cor) {
       if (cor < 0 || cor > 255) {
           resetColor();
           return;
       }
       System.out.print("\u001b[38;5;" + cor + "m");
   }

   
    public static void imprimir(String txt){
        System.out.println(txt);
    }
    
}

    
         
            
       
    


    /*LINKS ESTUDADOS PARA RETIRAR AS  PERGUNATAS  FEITAS

    ##Programação Basica:
    https://pm3.com.br/blog/programacao-basica-o-que-e-principais-conceitos-e-linguagens/

    ##Pergunatas sobre Java:
    https://www.rocketseat.com.br/blog/artigos/post/como-comecar-aprender-java-guia-iniciantes

    ##Inteligência Artificia
    https://www.alura.com.br/artigos/tipos-inteligencia-artificial-ia?utm_term=&utm_campaign=topo-aon-search-gg-dsa-artigos_conteudos&utm_source=google&utm_medium=cpc&campaign_id=11384329873_165988188187_703829443101&utm_id=11384329873_165988188187_703829443101&hsa_acc=7964138385&hsa_cam=topo-aon-search-gg-dsa-artigos_conteudos&hsa_grp=165988188187&hsa_ad=703829443101&hsa_src=g&hsa_tgt=dsa-2276348409503&hsa_kw=&hsa_mt=&hsa_net=google&hsa_ver=3&gad_source=1&gad_campaignid=11384329873&gbraid=0AAAAADpqZIBBGCmsgmpkkJphY4wZDDB6q&gclid=CjwKCAjw0sfHBhB6EiwAQtv5qV7HtXNMO92J7m6sVL340ULdPQsbdAzf0VceUTTLOXhW4z2A7vsn-RoCItcQAvD_BwE
    ##LIVRO ESTUDADO : Inteligência Artificia Uma abordagem de Apredizado de Máquina.

    ##Sistemas Operacionais


    ##Engenharia de software


    ##Robótica


    ##Aplicativos



    ##Hacker

    



     */
