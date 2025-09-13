public class IngressoFamilia extends Ingresso {
    protected int num_pessoas;

    public IngressoFamilia(double valor, String nomeFilme, boolean dublado, int num_pessoas) {
        super(valor, nomeFilme, dublado);
        this.num_pessoas = num_pessoas;
    }

    @Override
    public double valorInteira() {
        double total = valor * num_pessoas;
        if (num_pessoas > 3) {
            total *= 0.95;
        }
        return total;
    }
}
