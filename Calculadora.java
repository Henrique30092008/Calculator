import java.util.Scanner;

public class Calculadora {
    
    public static void main(String []args){

        Scanner sc = new Scanner(System.in);

        boolean continuar = true;
        
        while(continuar){

            System.out.println("Operação (+, -, *, /, ^, raiz) ou (sair)");
            String operacao = sc.next();

            if (operacao.equals("sair")){
                continuar = false;
                System.out.println("Ate breve !");

            } else {

                System.out.println("Digite o primeiro número:");
                double num1 = sc.nextDouble();

                double num2;

                switch (operacao) { 
                    case "+":
                        System.out.println("Digite o segundo número:");
                        num2 = sc.nextDouble();
                        System.out.println("Resultado " + (num1 + num2));
                        break;

                    case "-":
                        System.out.println("Digite o segundo número:");
                        num2 = sc.nextDouble();
                        System.out.println("Resultado " + (num1 - num2));
                        break;    
                        
                    case "*":
                        System.out.println("Digite o segundo número:");
                        num2 = sc.nextDouble();
                        System.out.println("Resultado " + (num1 * num2));
                        break;        
                        
                    case "/":
                        System.out.println("Digite o segundo número:");
                        num2 = sc.nextDouble();
                        System.out.println("Resultado " + (num1 / num2));
                        break;     

                    case "raiz":
                        if (num1 >= 0) {
                            System.out.println("Resultado " + Math.sqrt(num1));
                        } else {
                            System.out.println("Erro: Não existe raiz de número negativo.");
                        }
                        break;   

                    case "^":
                        System.out.println("Digite o expoente:");
                        double expoente = sc.nextDouble();
                        System.out.println("Resultado " + Math.pow(num1, expoente));
                        break;   
                
                    default:
                        System.out.println("Erro 001");
                        break;
                }

            }

        }
    }

}
    

