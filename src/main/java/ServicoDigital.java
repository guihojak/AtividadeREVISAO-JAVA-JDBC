public class ServicoDigital extends  ItemVendavel{
    private int duracaoEmMeses;

    public ServicoDigital (String nome, double precoBase , int duracaoEmMeses){
        super(nome, precoBase);
        this.duracaoEmMeses = duracaoEmMeses;
    }

    public int getDuracaoEmMeses() {
        return duracaoEmMeses;
    }

    public void setDuracaoEmMeses(int duracaoEmMeses) {
        this.duracaoEmMeses = duracaoEmMeses;
    }

    @Override
    public double calcularPrecoFinal(){
       return getPrecoBase() * duracaoEmMeses;
    }

    @Override
    public String getTipo() {
        return "Digital";
    }
}
