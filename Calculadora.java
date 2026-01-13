import java.util.Scanner;

public class Calculadora {
    
    public static void main(String []args){

        Scanner sc = new Scanner(System.in);

        boolean continuar = true;
        
        while(continuar){

            System.out.println("Operação (+, -, *, /) ou (sair)");
            String operacao = sc.next();

            if (operacao.equals("sair")){
                continuar = false;

            } else {

                System.out.println("Digite o primeiro número:");
                double num1 = sc.nextDouble();

                System.out.println("Digite o segundo número:");
                double num2 = sc.nextDouble();

                switch (operacao) { 
                    case "+":
                        System.out.println("Resultado " + (num1 + num2));
                        break;

                    case "-":
                        System.out.println("Resultado " + (num1 - num2));
                        break;    
                        
                    case "*":
                        System.out.println("Resultado " + (num1 * num2));
                        break;        
                        
                    case "/":
                        System.out.println("Resultado " + (num1 / num2));
                        break;     
                
                    default:
                        System.out.println("Erro 001");
                        break;
                }

            }

        }
    }

}
    

