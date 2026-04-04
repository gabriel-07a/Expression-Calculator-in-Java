import java.util.Scanner;

//(7 * 23 -(4+48*49+(-5/34)) + 43^²)
public class Main {
  public static void main(String[] args){
    Scanner input = new Scanner(System.in);
    String expressao = input.nextLine();
    Priorizador p1 = new Priorizador();
    Resolvedor res = new Resolvedor();
    String[] expressoes;
  
    if(p1.contemParenteses(expressao)){
      expressoes = new String[10];
      p1.verificadorParenteses(expressao);
      expressoes = p1.ordenadorParenteses(expressao);
    }else{
      expressoes = new String[1];
      expressoes[0] = expressao;
    }
    

    for(String exp : expressoes){
      System.out.println("Expressao: " + exp);
    }

    res.Calculadora(expressoes);




  }
}