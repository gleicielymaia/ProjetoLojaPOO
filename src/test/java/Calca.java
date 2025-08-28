public class Calca extends Produto {
    //CONTRUTOR
    public calca(String nome, double preco, String tamanho, int quantidadeEstoque){
        super(nome, preco, tamanho, quantidadeEstoque);
    }
    
    //EXIBIR DETALHES
    public String exibirDetalhes(){
     return "calca "+super.exibirDetalhes();
    }
    }
    
//ADicionar calca
public void adicionarCalca(Calca c, int quant){
if(c>diminuirEstoque(quant)){
for(int i=0; i<quant,int)
}
}
