public class Main {

    public static void main(String[] args){
        
        Produto[] produtos = new Produto[3];

        Eletronico eletronico = new Eletronico();
        eletronico.nome = "Fone de ouvido Bluetooth";
        eletronico.preco = 179.99;

        Roupa roupa = new Roupa();
        roupa.nome = "Camisa polo";
        roupa.preco = 129.89;

        Alimento alimento = new Alimento();
        alimento.nome = "Macarrão tipo espaguete";
        alimento.preco = 3.49;

        produtos[0] = eletronico;
        produtos[1] = roupa;
        produtos[2] = alimento;

        for(int i = 0; i < produtos.length; i++){
            produtos[i].mostrarinfo();
            System.out.println();
        }
    }
}
