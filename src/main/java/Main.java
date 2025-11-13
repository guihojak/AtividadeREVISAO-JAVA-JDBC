public class Main {
    public static void main(String[] args) {
        ItemStorage storage = new ItemStorage();

        // Criar um produto físico e salvar
        ProdutoFisico p = new ProdutoFisico("Lente Esférica", 100.0, 0.2);
        storage.salvarItem(p);

        // Criar um serviço digital e salvar
        ServicoDigital s = new ServicoDigital("Assinatura de software", 20.0, 3);
        storage.salvarItem(s);

        // Listar todos os registros
        storage.buscarTodosItens();

        // Atualizar preço base do item de ID 1
        storage.atualizarPrecoBase(1, 120.0);

        // Deletar o item com ID 2
        storage.deletarItem(2);
    }
}
