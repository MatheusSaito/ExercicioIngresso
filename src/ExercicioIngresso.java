public class ExercicioIngresso {
    public static void main(String[] args) {
        Ingresso ingressoInteira = new Ingresso(20, "Invocação do Mal", true);
        Ingresso ingressoMeia = new IngressoMeiaEntrada(20, "Invocação do Mal", true);
        Ingresso ingressoFamilia = new IngressoFamilia(20, "Invocação do Mal", true, 5);

        System.out.println("Ingresso Inteira: " + ingressoInteira.valorInteira()); 
        System.out.println("Ingresso Meia: " + ingressoMeia.valorInteira());     
        System.out.println("Ingresso Família: " + ingressoFamilia.valorInteira());
    }
}
