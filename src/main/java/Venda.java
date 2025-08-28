
import java.time.LocalDateTime;

 public class Venda {
     //ATRIBUTOOS
     private Cliente cliente;
     private Funcionario funcionario;
     //ADCIONAR PRODUTAS DEPOIS
     private LocalDateTime data;
     private double total;
     //CONTRUTOR
     public Venda(Cliente cliente, Funcionario){
         this.cliente=cliente;
         this.funcionario=funcionario;
         //ADICIONAR DEPOIS PRODUTOS
         this.data = LocalDateTime.now();
         this.total=0.0;
     }
     //METODO GETTER PARA TOTAL CLIENTE E FUNCIONARIO
     public double getTotal(){
         return total;
     }
     public Cliente getCliente(){
         return cliente;
     } 
     public Funcionario getFuncionario(){
         return funcionario;
     }
     //CRIAR DEPOIS METODOS PARA ADICIONAR PRODUTOS
     public void adicionarCamisa(Camiseta c, int quant){
      if(c.diminuirEstoque(quant)){
          fr(int i=0, i<quant;i++){
          this.camisetas.add(c);
      }
          this.total+=c.getPreco()*quant
                  System.out.println(;qunat+"x"+c.getNome()+"adicionar venda.));"
      }   
}else{
             System.out.println(""Erro nao tem estoque para+c.);
     }
     
     //CRIAR DEPOIS METODO PARA FINALIZAR A VENDA
     
     //METODO EXIBIR DETALHES
     public String exibirDetalhes(){
         return "Incompleto";
     }
    //METODO PRA FINALIZAR VENDA 
     ()
}
