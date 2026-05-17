import java.util.Scanner;

public class Contador {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try{
            System.out.println("Digite o primeiro número: ");
            int parametro1 = scanner.nextInt();

            System.out.println("Digite o segundo número: ");
            int parametro2 = scanner.nextInt();
            contar(parametro1, parametro2);
        }
        catch(ParametrosInvalidosException e){
            System.out.println("Erro: " + e.getMessage());
        }
        scanner.close();
        
    }

    static void contar(int parametro1, int parametro2) throws ParametrosInvalidosException{
        if(parametro1 > parametro2){
            throw new ParametrosInvalidosException("O primeiro parâmetro deve ser menor que o segundo.");
        }
        
        int contagem = parametro2 - parametro1;
        for(int i = 1; i <= contagem; i++){
            System.out.println("Imprimindo o número: " + i);
        
        } 
    }
   
}
