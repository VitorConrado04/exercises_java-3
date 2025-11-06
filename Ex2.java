public class Ex2 {
    public static void main(String[] args) {
        System.out.println("Método principal");
        System.out.println("==================");
        System.out.println("PRIMEIRA CHAMADA");
        ImprimeNovaMensagem("Olá mundo");
        System.out.println("SEGUNDA CHAMADA");
        ImprimeNovaMensagem("Meu nome é Vitor");
        System.out.println("TERCEIRA CHAMADA");
        ImprimeNovaMensagem("E meu sobrenome é Conrado");

    }
    public static void ImprimeNovaMensagem (String mensagem){
        System.out.println("Meu primeiro programa com funções e parâmetros: "+ mensagem);
    }
}
