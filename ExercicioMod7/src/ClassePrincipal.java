
public class ClassePrincipal {
    public static void main(String[] args) {
        System.out.println("Hello Patrick");

        // Criando um objeto Cliente
        ClientesEmpresa cliente = new ClientesEmpresa();

        // Usando setters para preencher os dados
        cliente.setNome("Patrick Willians Powel");
        cliente.setIdade(25);
        cliente.setEndereco("Rua das Flores, 123");
        cliente.setCodigo(1);
        cliente.setQuantidade(10);

        // Usando getters para recuperar os dados
        System.out.println("Código: " + cliente.getCodigo());
        System.out.println("Nome: " + cliente.getNome());
        System.out.println("Idade: " + cliente.getIdade());
        System.out.println("Endereço: " + cliente.getEndereco());
        System.out.println("Quantidade: " + cliente.getQuantidade());
    }
}
