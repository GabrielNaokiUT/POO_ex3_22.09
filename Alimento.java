class Alimento extends Produto{

    public Alimento(){   
    }

    @Override
    public double calcularprecoFinal(){
        return preco;
    }
    public void mostrarinfo(){
        System.out.println("Produto: " + nome);
        System.out.printf("Total à pagar: R$ %.2f", calcularprecoFinal());
    }
}

