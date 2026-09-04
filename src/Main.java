import java.util.Scanner;

//(7 * 23 -(4+48*49+(-5/34)) + 43^²) para testes
public class Main {
  public static void main(String[] args){
    Scanner input = new Scanner(System.in);
    String expressao;
    Resolvedor res = new Resolvedor();


    expressao = input.nextLine();


    res.Calculadora(expressao);
  }
}