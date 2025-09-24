public class Produto{
    String nome;
    double preco;

    public double calcularprecoFinal(){
        return preco;
    }
    public void mostrarinfo(){
        System.out.println("Produto: " + nome);
        System.out.printf("Total à pagar: R$ %.2f", calcularprecoFinal());
    }
}
