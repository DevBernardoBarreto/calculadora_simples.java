import java.util.Scanner;
public class calculadora {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o primeiro numero: ");
        double num1 = scanner.nextDouble();

        System.out.print("Digite o sinal da operacao: ");
        char sinal = scanner.next().charAt(0);

        System.out.print("Digite o segundo numero: ");
        double num2 = scanner.nextDouble();

        double resultado = 0;

        switch (sinal) {
            case '+':
                resultado = num1 + num2;            
                break;
            case '-':
                resultado = num1 - num2;
                break;
            case '*':
                resultado = num1 * num2;
                break;
            case '/':
                if (num2 != 0){
                    resultado = num1 / num2;
                } else {
                    System.out.println("Divisao por 0 nao existe");
                    scanner.close();
                    return;
                                
                }        
                break;
            default:
                System.out.println("operacao invalida");
                scanner.close();
                return;               
        }        
        System.out.println("Resultado: "+resultado);
        scanner.close();
    }

}