public class IngressoMeiaEntrada extends Ingresso {

    public IngressoMeiaEntrada(double valor, String nomeFilme, boolean dublado) {
        super(valor, nomeFilme, dublado);
    }

    @Override
    public double valorInteira() {
        return valor / 2;
    }
}
