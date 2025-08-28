
import java.util.Scanner;

public class ProjetoExemplo_2B {
    private static Scanner scanner = new Scanner (System.in);
    public static void main(String[] args) {
        
    }
    
    private static void exibirMenu(){
        System.out.println("===Menu da loja de roupas==");
        System.out.println("1 - Cadastrar Cliente");
        System.out.println("2 - Cadastrar Funicionario");
        System.out.println("3 - Cadastrar Camisa no Estoque");
        System.out.println("4 - Cadastrar Calca no Estoque");
        System.out.println("5 - Realizar Venda");
        System.out.println("6 - Consultar Estoque de Camisetas");
        System.out.println("7 - Consutar Estoque de Calcas");
        System.out.println("8 - Repor Estoque de Camiseta");
        System.out.println("9 - Repor Estoque de Calca");
        System.out.println("10 - Listar Clientes");
        System.out.println("11 - Listar Funcionario");
        System.out.println("12 - Listar Vendas");
        System.out.println("13 - Sair");
        System.out.println("Escolha uma opcao: ");
    }
      private static Endereco coletarDadosEndereco() {
        System.out.println("Rua: ");
        String rua = scanner.nextLine();

        System.out.println("Numero: ");
        String numero = scanner.nextLine();

        System.out.println("Bairro: ");
        String bairro = scanner.nextLine();

        System.out.println("Cidade: ");
        String cidade = scanner.nextLine();

        System.out.println("Estado: ");
        String estado = scanner.nextLine();

        System.out.println("CEP: ");
        String cep = scanner.nextLine();

        return new Endereco(rua, numero, bairro, cidade, estado, cep);
    }

    private static void cadastrarCliente(Loja loja) {
        System.out.println("----Cadastro de Cliente----");
        System.out.println("Nome: ");
        String nome = scanner.nextLine();

        System.out.println("CPF: ");
        String cpf = scanner.nextLine();

        Endereco endereco = coletarDadosEndereco();

        loja.cadastrarCliente(nome, cpf, endereco.getRua(), endereco.getNumero(), endereco.getBairro(),
                endereco.getCidade(), endereco.getEstado(), endereco.getCep());
        
    }
    }
 
}
