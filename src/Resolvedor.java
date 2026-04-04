import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;

public class Resolvedor {
    private String numVirgula;
    private String[] args;
    private Deque<String> pilhaOperadores = new ArrayDeque<>();
    private Queue<Integer> filaSaida = new LinkedList<>();

    //(7 * 2.3 -(4+48*49+(-5/34)) + 43^²)
    //Expressao: -5/34
    //Expressao: 4+48*49+(R)
    //Expressao: -7-23.0*(R)+43^²
    public void Calculadora(String[] input){
        for(String expressao : input){

            for(int i=0; i<expressao.length(); i++){
                boolean ehNegativo = false;
                //percorrer todos os carcteres da expressão
                String charAtual = String.valueOf(expressao.charAt(i));


                //se o número for negativo
                if(i == 1 && expressao.charAt(i-1) == '-'){
                    //então ele é um número negativo
                    ehNegativo = true;
                }else if(i > 2 && expressao.charAt(i-1) == '-' && (!String.valueOf(expressao.charAt(i-2)).matches("\\d"))){
                    //então ele é um número negativo
                    ehNegativo = true;
                }
                //se o char for um número
                if(charAtual.matches("\\d")){
                    int j=1;
                    StringBuilder bufferNum = new StringBuilder(charAtual);
                    while((i+j) < expressao.length() && (String.valueOf(expressao.charAt(i+j)).matches("\\d") || String.valueOf(expressao.charAt(i + j)).equals("."))){
                        //enquanto o proximo char for número ou ponto
                        bufferNum.append(String.valueOf(expressao.charAt(i + j)));
                        j++;
                    }
                    if(ehNegativo){
                        bufferNum.insert(0, "-");
                    }
                    System.out.println("Número no buffer: " + bufferNum + " fim do log!");
                    i += j - 1;
                }

                //se for um num negativo não devo considerar ele como operando
            }



        }

    }


}
