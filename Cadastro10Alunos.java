package projetoNotasAlunos;
import java.util.Scanner;
import java.util.InputMismatchException;
public class Cadastro10Alunos {//Começo class main
    
    public static int menuInicial (Scanner leitor){// inicio do metodo menu Inicial
        boolean controle = false;
        int opcaoEscolhida = 0;
        int recebeu =0;
        //verificação 
        while(!controle){//inicio verificação
            try {
                System.out.println("");
                System.out.println("O que deseja fazer?");
                System.out.println("[1] - Cadatrar Notas. ");
                System.out.println("[2] - Mostar todas as Notas.");
                System.out.println("[3] - Mostrar maior nota.");
                System.out.println("[4] - Mostrar menor nota.");
                System.out.println("[5] - Mostrar média da turma.");
                System.out.println("[6] - Mostrar aprovados.");
                System.out.println("[7] - Sair.");
                recebeu = leitor.nextInt();
                //sempre retornar algo
                return recebeu;
            }catch(InputMismatchException e){
                 System.out.println("Erro, você digitou uma letra. tem que ser um numero.");
                 leitor.next();
            }
        }// fim verificação
        
        opcaoEscolhida = recebeu; //atribuição para ter um outro retorno
        return opcaoEscolhida;
    }// fim do metodo menu Inicial
    
    public static String controleRepeticao (Scanner leitor){// inicio do metodo controleRepetição
        leitor.nextLine();	
        //verificação 
        while(true){//inicio verificação
        			System.out.println("");
                System.out.println("O que deseja fazer?");
                System.out.println("Continuar digite - [sim]  ");
                System.out.println("Sair digite - [nao]  ");
                String recebeu = leitor.nextLine().trim();
                if(recebeu.trim().equalsIgnoreCase("sim") ||recebeu.trim().equalsIgnoreCase("nao")) {
                		//sempre retornar algo
                    return recebeu;   
                }
                System.out.println("Invalido! Digite apenas sim ou nao");
        }// fim verificação
        
    }// fim do metodo controleRepetição
    
    public static double [] prencheArray(Scanner leitor){//inicio metodo gera Array
        double [] notasTurma = new double[10];
        double verifica = 0;
        System.out.println("Adicione as notas: ");
        for(int i = 0 ; i < notasTurma.length; i++){//inicio for colocando dados
            verifica = leitor.nextDouble();
            //verificação
            if(verifica < 0 || verifica > 10){//if verifica inicio
                System.out.println("Erro de lançamento!");
                System.out.println("Não foi possivel a gravação.");
                System.out.println("nota tem que ser maior 0 e menor que 10");
                i-=1;
                
            }//if verifica final
            else{//else começo
                notasTurma[i] = verifica;
            }//else final 
        }//Fim for colocando dados
        return notasTurma;
    }//fim metodo gera Array
    
    public static double calculaMaiorArray(double [] array) {//comeco do metodo
	    	double maior = 0;
		for(int i = 0; i<array.length ; i++) {//começo for
				if(array[i] > maior) {
					maior = array[i];
				}
		}//final for
		return maior;
    }//fim do metodo
 
    public static double calculaMenorArray(double [] array) {//comeco do metodo
	    	double menor = array[0];
		for(int i = 0; i<array.length ; i++) {//começo for
				if(array[i] < menor) {
					menor = array[i];
				}
		}//final for
		return menor;
	}//fim do metodo
    
    public static double calculaMedia(double [] array){//calcula media inicio
    		double media=0;
    		double total =0;
    		for(int i = 0 ; i < array.length ; i++) {
    			total +=array[i];
    		}
    		media = total/array.length;
    		return media;

    }// fim do metodo calcula media
        
    public static int calculaAprovados(double [] array) {//calcula aprovados
    		int quantidadeAprovados=0;
    		for(int i = 0 ; i< array.length ; i++){
    		    if(array[i] >= 7){
    		        quantidadeAprovados++;
    		    }
    		}
    		return quantidadeAprovados;
    }// fim calcula aprovados
    
    public static int [] quaisAprovados(double [] array) {//calcula quais aprovados
    		int [] quaisAprovados = new int [10];
    		for(int i = 0 ; i< array.length ; i++){
    		    if(array[i] >= 7){
    		        quaisAprovados[i] = i+1;
    		    }else{
    		        quaisAprovados[i] = 0;
    		    }
    		}
    		return quaisAprovados;
    }// fim quais aprovados
    
    public static void mostraAprovados(int [] array){//Começo metodo mostraAprovados
            System.out.println("");
		    for(int i = 0 ; i<array.length ; i++){
		    	 if(array[i]!= 0){
		    	    System.out.println("Aluno :" + array[i] + " foi um dos aprovados");
		    	     }
		    	}
    }//fim metodo mostraAprovados
    
    public static void main(String[] args){//Começo metod main
    
        System.out.println("----------------------------------");
        System.out.println(" Lançamento de notas de alunos ");
        System.out.println("----------------------------------");
        
        //criação de variaveis e Scanner
        Scanner leitor  = new Scanner(System.in);
        int controle = 0;
        double []  notas = new double [10];
        String controlaDoWhile = "";
        int [] indiceAprovados = new int [10];
        boolean valida = false;
        do {//começo do laço principal - do-while
        		int opcao = menuInicial(leitor);
        		if(opcao == 7) {
        			System.out.println("Programa encerrado. Até logo!");
        			break;
        		}
        		
            switch (opcao) {//inicio switch
    				case 1 :
			    			//criação array
			    			notas = prencheArray(leitor);
			    			System.out.println("");
							valida = true;
			    	        break;
		    		case 2 : 
			    			//mostra array
			    			System.out.println("Notas:");
			    			System.out.println("");
			    	        for(int i = 0 ; i< notas.length ; i++){
			    	             System.out.println("Nota Aluno " + (i+1) + " = " + notas[i]);
			    	        }
			    	        break;
		    		case 3 : 
			    			double maior = calculaMaiorArray(notas);
			    			System.out.println("");
			    			System.out.println("A maior nota é: " + maior);
			    			break;
		    		case 4 :
			    			double menor = calculaMenorArray(notas);
			    			System.out.println("");
			    			System.out.println("A menor nota é: " + menor);
			    			break;
		    		case 5 :
			    			//calcula media
			    	        double media = calculaMedia(notas);
			    	        System.out.println("");
			    	        System.out.println("Media da turma foi de: "+media);
			    	        break;
		    		case 6 :
		    			//calcula aprovados
		    			System.out.println("");
		    	        int aprovados = calculaAprovados(notas);
		    	        System.out.println("quantidade de alunos aprovados"+aprovados);
		    	        indiceAprovados = quaisAprovados(notas);
		    	        System.out.println("");
		    	        mostraAprovados(indiceAprovados);
		    	        break;
		    	    default:
				    	    	System.out.println("Invalido...");
				    	    	break;	
            	}//final switch
            
            controlaDoWhile = controleRepeticao(leitor); 
        		
        }while(controlaDoWhile.trim().equalsIgnoreCase("sim"));//fim do laço principal - do-while
     
        leitor.close();
    }//Fim metod main
    
}//fim class main
