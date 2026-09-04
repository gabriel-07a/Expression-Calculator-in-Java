import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;

public class Resolvedor {
    private String[] args;
    private Deque<String> pilhaOperadores = new ArrayDeque<>();
    private Deque<Double> pilhaValores = new ArrayDeque<>();
    private Queue<String> filaSaida = new LinkedList<>();

    public void Calculadora(String input){
        Double resultadoAnterior = 0.0;
        input = input.replaceAll(" ", "");
        input = input.replace("-(", "-1*(");

        for(int i=0; i<input.length(); i++){
            boolean ehNegativo = false;
            boolean operandoInvalido = false;
            String charAtual = String.valueOf(input.charAt(i));

            //para verificar se o numero é negativo
            if(i == 1 && input.charAt(i-1) == '-'){
                ehNegativo = true;
            }else if(i >= 2 && input.charAt(i-1) == '-' && String.valueOf(input.charAt(i-2)).matches("[+\\-*/^(]")){
                ehNegativo = true;
            }

            //se o char atual é um número
            if(charAtual.matches("\\d")){
                int j=1;
                StringBuffer bufferNum = new StringBuffer(charAtual);
                //vai pegar o número inteiro, mesmo se for número com vírgula
                while((i+j) < input.length() && (String.valueOf(input.charAt(i+j)).matches("\\d") || String.valueOf(input.charAt(i+j)).equals("."))){
                    bufferNum.append(String.valueOf(input.charAt(i+j)));
                    j++;
                }
                if(ehNegativo){
                    bufferNum.insert(0, "-");
                }
                filaSaida.add(String.valueOf(bufferNum));
                //pula para o proximo char dps do número
                i += j - 1;
            }

            //para verificar se o operando é na vdd um número negativo
            if(i == 0 && input.charAt(i) == '-'){
                operandoInvalido = true;
            }else if(i >= 1 && input.charAt(i) == '-' && String.valueOf(input.charAt(i-1)).matches("[+\\-*/^(]")){
                operandoInvalido = true;
            }


            if(charAtual.equals("(")){
                pilhaOperadores.push(charAtual);
            }else if(charAtual.equals(")")){
                while (!pilhaOperadores.isEmpty() && !pilhaOperadores.peek().equals("(")){
                    filaSaida.add(pilhaOperadores.pop());
                }
                if(!pilhaOperadores.isEmpty()){
                    pilhaOperadores.pop();
                }
            }else if(charAtual.matches("[+\\-*/^]")){
                if(!operandoInvalido){
                    while((!pilhaOperadores.isEmpty()) && !pilhaOperadores.peek().equals("(") && (procedencia(charAtual) <= procedencia(pilhaOperadores.peek()))){
                        if(charAtual.equals("^") && pilhaOperadores.peek().equals("^")){
                            break;
                        }
                        filaSaida.add(pilhaOperadores.pop());
                    }
                    pilhaOperadores.push(charAtual);
                }
            }

        }

        //adiciona se sobrou algum operador
        filaSaida.addAll(pilhaOperadores);
        Double ladoDireito, ladoEsquerdo;
        for(String caracter : filaSaida){
            //se é um número faz o parse para double
            if(caracter.matches("-?\\d+(\\.\\d+)?")){
                pilhaValores.push(Double.parseDouble(caracter));
            } else if (caracter.matches("[+\\-*/^]")) {
                //se for um operando pega os números para o calculo
                ladoDireito = pilhaValores.pop();
                ladoEsquerdo = pilhaValores.pop();
                //ativa o método para calcular
                pilhaValores.push(calcular(ladoEsquerdo, caracter, ladoDireito));
            }
        }

        resultadoAnterior = pilhaValores.pop();
        //limpa e printa o resultado
        pilhaValores.clear();
        filaSaida.clear();
        pilhaOperadores.clear();
        System.out.println(resultadoAnterior);
    }


    private static int procedencia(String operando){
        //define a preferencia dos operandos e parenteses
        return switch (operando){
            case "+", "-" -> 1;
            case "/", "*" -> 2;
            case "^" -> 3;
            case "(", ")" -> 4;
            default -> -1;
        };
    }

    private static Double calcular(Double ladoEsquerdo, String operando, Double ladoDireito){
        //faz o calculo
        return  switch (operando){
            case "-" -> ladoEsquerdo - ladoDireito;
            case "+" -> ladoEsquerdo + ladoDireito;
            case "/" -> ladoEsquerdo / ladoDireito;
            case "*" -> ladoEsquerdo * ladoDireito;
            case "^" -> Math.pow(ladoEsquerdo, ladoDireito);
            default -> throw new IllegalStateException("Operando incorreto: " + operando);
        };
    }

}
