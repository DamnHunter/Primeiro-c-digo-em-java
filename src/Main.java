public class Main {
        public static void main(String[] args){
            System.out.println("Este é o screen match!"); // Linha que imprime o nome do site
            System.out.println("Filme: Top Gun: Maverick"); // Linha que imprime o nome do filme
            int anoDeLancamento = 2022; // linha que atribui o ano de lançamento do filme à variável
            System.out.println("Ano de Lançamento: " + anoDeLancamento); // linha que imprime o ano de lançamento do filme
            boolean includeInPlain = true; // Váriavel para verificar se esta ou não incluso no plano
            double feedbackValue = 8.1; // Variável da nota do filme
            String snopise; // Variável que armazena textos
            snopise = """
                    Filme Top Gun
                    Filme de aventura com galã dos anos 80
                    Muito bom
                    Ano de lançamento: 
                    """ + anoDeLancamento;
            System.out.println(snopise);
            double media = (9.0 + 7.0 + 5.3) / 3;
            int classificacao = (int) (media / 2);
            System.out.println(classificacao);

}
}