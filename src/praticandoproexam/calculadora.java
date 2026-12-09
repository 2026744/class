
package praticandoproexam;

import java.util.Scanner;
public class calculadora {

    public static void main(String[] args) {
        Scanner myKB = new Scanner(System.in);
        double num1 = 0;
        double num2 = 0;
        double result = 0;
        char operation = ' ';

        System.out.println("Calculadora");
        System.out.println("Digite o primeiro número:");
        num1 = myKB.nextDouble();

        System.out.println("Digite o operador (+, -, *, /):");
        operation = myKB.next().charAt(0);

        System.out.println("Digite o segundo número:");
        num2 = myKB.nextDouble();

        switch (operation) {
            case '+':
                result = num1 + num2;
                break;
            case '-':
                result = num1 - num2;
                break;
            case '*':
                result = num1 * num2;
                break;
            case '/':
                if (num2 != 0) {
                    result = num1 / num2;
                } else {
                    System.out.println("Erro: Divisão por zero!");
                    return;
                }
                break;
            default:
                System.out.println("Operador inválido!");
                return;
        }

        System.out.println("Resultado: " + result);
    }
}
