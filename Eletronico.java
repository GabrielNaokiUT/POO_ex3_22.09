class Eletronico extends Produto{

    public Eletronico(){   
    }

    @Override
    public double calcularprecoFinal(){
        return preco * 0.9;
    }
    public void mostrarinfo(){
        System.out.println("Produto: " + nome);
        System.out.printf("Total à pagar: R$ %.2f", calcularprecoFinal());
    }
}
