class Roupa extends Produto{

    public Roupa(){   
    }

    @Override
    public double calcularprecoFinal(){
        return preco * 0.85;
    }
    public void mostrarinfo(){
        System.out.println("Produto: " + nome);
        System.out.printf("Total à pagar: R$ %.2f", calcularprecoFinal());
    }
}

