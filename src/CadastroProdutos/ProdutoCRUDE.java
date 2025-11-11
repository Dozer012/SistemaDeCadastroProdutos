package CadastroProdutos;
import java.util.ArrayList;

public class ProdutoCRUDE {
    private ArrayList<Produto> produtos = new ArrayList<>();

    public boolean adicionar(Produto p) {
        for (Produto prod : produtos) {
            if (prod.getCodigo() == p.getCodigo()) {
                return false;
            }
        }
        produtos.add(p);
        return true;
    }

    public ArrayList<Produto> listar() {
        return produtos;
    }
    
    public Produto buscarPorCodigo(int codigo) {
        for (Produto p : produtos) {
            if (p.getCodigo() == codigo) {
                return p;
            }
        }
        return null;
    }

    public boolean atualizar(Produto novo) {
        Produto antigo = buscarPorCodigo(novo.getCodigo());
        if (antigo != null) {
            antigo.setNome(novo.getNome());
            antigo.setDescricao(novo.getDescricao());
            antigo.setPreco(novo.getPreco());
            antigo.setQtd(novo.getQtd());
            return true;
        }
        return false;
    }

    public boolean excluir(int codigo) {
        Produto p = buscarPorCodigo(codigo);
        if (p != null) {
            produtos.remove(p);
            return true;
        }
        return false;
    }
}
