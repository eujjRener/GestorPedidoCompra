import java.util.ArrayList;
import java.util.HashMap;

public class GestorPedidos {

    private ArrayList<PedidoCompra> pedidos = new ArrayList<>(); //o acesso direto é feito pelo índice
    private HashMap<String, Fornecedor> fornecedores = new HashMap<>(); //o acesso é feito pela chave
    private int proximoID = 1;


    //Fornecedor -> cadastro...

    public Fornecedor cadastrarFornecedor(String nome, String cnpj) {
        Fornecedor fornecedor = new Fornecedor(nome, cnpj);
        if (fornecedores.containsKey(cnpj)) {
            throw new IllegalArgumentException("Já existe fornecedor com esse CNPJ");
        }
        fornecedores.put(cnpj, fornecedor);
        return fornecedor;
    }

    public Fornecedor buscarFornecedor(String cnpj) {
        Fornecedor fornecedor = fornecedores.get(cnpj);
        if (fornecedor == null) {
            throw new IllegalArgumentException("Forncedores não pode ser nulo ");
        }
        return fornecedor;
    }

    //Create

    public PedidoCompra criarPedido(String cnpjFornecedor){
        Fornecedor fornecedor = buscarFornecedor(cnpjFornecedor);
        PedidoCompra pedido = new PedidoCompra(proximoID, fornecedor);
        proximoID++;
        pedidos.add(pedido);
        return pedido;
    }

    // read

    public PedidoCompra buscarPorId( int id){
        for (PedidoCompra pedido : pedidos){
            if( pedido.getId() == id){
                return pedido;
            }
        }
        throw new IllegalArgumentException("Pedido #" + id + "Não encontrado");
    }

    public ArrayList<PedidoCompra> listarTodos() {
        return pedidos;
    }

    public void aprovarPedido(int id){
        buscarPorId(id).aprovar();
    }

    public void receberPedido( int id){
        buscarPorId(id).receber();
    }

    //delete

    public void removerPedido( int id){
        PedidoCompra pedido = buscarPorId(id);
        if (pedido.getStatus() != StatusPedido.ABERTO){
            throw new IllegalArgumentException("Só é possível remover pedidos Abertos");
        }
        pedidos.remove(pedido);
    }

    public ArrayList<PedidoCompra> listarPorStatus(StatusPedido status) {
        ArrayList<PedidoCompra> resultado = new ArrayList<>();

        for (PedidoCompra pedido : pedidos) {
            if (pedido.getStatus() == status) {
                resultado.add(pedido);
            }
        }

        return resultado;
    }

}
