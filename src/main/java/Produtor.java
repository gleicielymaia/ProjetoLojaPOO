public abstract class Produtor {
    // ATRIBUTOS
    protected String nome;
    protected double preco;
    protected String tamanho;
    protected int quantidadeEstoquer;
    //Construtor
    public Produto(String nome, double preco, String tamanho, int quantidadeEstoque) {
        this.nome=nome;
        this.preco=preco;
        this.tamanho=tamanho;
        this.quantidadedeEstoque = quantidadedeEstoque;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public String getTamanho() {
        return tamanho;
    }

    public void setTamanho(String tamanho) {
        this.tamanho = tamanho;
    }

    public int getQuantidadeEstoquer() {
        return quantidadeEstoquer;
    }

    public void setQuantidadeEstoquer(int quantidadeEstoquer) {
        this.quantidadeEstoquer = quantidadeEstoquer;
        return true;
}else{
    System.out.println("Erro: quantidade deve ser maior que zero.");
return false;

//METODO PARA REPOR ESTOQUE
public void reporEstoque( int quantidade){
if(quantidade>0){
int novoEstoque=this.quantidadeEstoque = quantidade;
this.setQuantidadeEstoquer(novoEstoque);
}else{
    System.out.println("Erro: a quantidade4 deve ser maior do que zero.");
}
}
//METODO PARA EXIBIR DETALHES 
public String exibirDetalhes(){
return"Produtosx"
}
}
    }
    
    //METODO PARA DIMINUIR ESTOQUE
    public boolean diminuirEstoque(int quantidade){
        if(quantidade>0 && quantidade <=this.quantidadedeEstoque){
            int novoEstoque = this.quantidadeEstoquer - quantidade;
            this.setQuantidadeEstoque(novoestoque);
        }
}
