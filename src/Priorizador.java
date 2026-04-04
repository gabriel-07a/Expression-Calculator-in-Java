public class Priorizador {
    private int quantParenteses;

    public boolean contemParenteses(String input){
        return input.contains("(");
    }
    public void verificadorParenteses(String input){
        int quantParentesesA=0, quantParentesesF=0, quantParentesesTotal=0;
        input = input.replaceAll(" ", "");
        System.out.println("input sem espaço: " + input);


        for(int i=0; i<input.length(); i++) {
            if (input.charAt(i) == '(') {
                quantParentesesA++;
                quantParentesesTotal++;
            }
            if(input.charAt(i) == ')'){
                quantParentesesF++;
                quantParentesesTotal++;
            }
            if(input.charAt(i) == '(' && input.charAt(i+1) == ')'){
                throw new IllegalArgumentException("Entrada de parênteses vazios!");
            }
        }
        if(quantParentesesTotal%2 != 0){
            throw new IllegalArgumentException("Número incorreto de parênteses!");
        }
        if(quantParentesesA != quantParentesesF){
            throw new IllegalArgumentException("Entrada de parênteses errada!");
        }

        this.quantParenteses =  quantParentesesTotal;
    }
    
    
    public String[] ordenadorParenteses(String input){
        int repeticao =0, inicio=0, fim=0;
        int quantParenteses = this.quantParenteses;
        int quantExpressoesValidas=0;
        String[] arrayExpressoes = new String[10];
        String[] arrayExpressoesFormatada = new String[10];



        for(int j=0; j<quantParenteses/2; j++){
            for(int i=0; i<input.length(); i++){
                if(input.charAt(i) == '(' || input.charAt(i) == ')' ){
                    repeticao++;
                    if(repeticao == (quantParenteses/2)-j){
                        inicio = i;
                    }
                    if(repeticao == (quantParenteses/2)+1+j){
                        fim = i;
                    }
                }

            }
            repeticao=0;
            arrayExpressoes[j] = input.substring(inicio+1, fim);
            if(j>0){
                arrayExpressoesFormatada[j] = arrayExpressoes[j].replace(arrayExpressoes[j-1], "R" );
            }else{
                arrayExpressoesFormatada[j] = arrayExpressoes[j];
            }

            //System.out.println("Expressão: " + input.substring(inicio+1, fim));
        }
        //(7 * 23 -(4+48*49+(-5/34)) + 43^²)*39
        arrayExpressoesFormatada[quantParenteses/2] =
                input.replace(arrayExpressoes[(quantParenteses/2)-1], "R");

        for(String exp : arrayExpressoesFormatada){

            if(exp != null && (!exp.equals("(R)"))){
                quantExpressoesValidas++;
            }
        }

        String[] arrayRetornado = new String[quantExpressoesValidas];
        for(int i=0; i<quantExpressoesValidas; i++){
            arrayRetornado[i] = arrayExpressoesFormatada[i].replaceAll(",", ".").replaceAll(" ", "");
            //troca todas as virgulas por ponto
        }
    
        return arrayRetornado;
    }
    
    
}
