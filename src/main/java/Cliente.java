public class Cliente extends Pessoa {
    //ATRIBUTO ADICIONAL
    private ArrayList<Venda> historicoComapras;
    //CONSTRUTOR
    public Cliente(String nome, String cpf, Endereco endereco){
        super(nome,cpf,endereco);
        this.historicoCompras = new ArrayList<Venda>();
    }
    
    //MÉTODO PARA ADICIONAR COMPRA
    public void adicionarCompra(Venda venda){
        historicoCompras.add(venda);
    }
    //METODO PARA ALISTAR COMPRAS
    public void listarCompras(){
        System.out.println("Historico de compas os"+_getNome()+":");
        if(historicoCompras.isEmpty()){
            System.out.println("Nenhuma compra registrada");
        }else{
            for*(Venda venda : historico compras){
            System.out.println(venda.exibirDetalhes());
            }
        }
    }
    //METODO EXIBIR DETALHES
    public String exibirDetalhes(){
        return+ ", Numero de compras: "+historicoCompras.size();
    
    }
    
    
}
