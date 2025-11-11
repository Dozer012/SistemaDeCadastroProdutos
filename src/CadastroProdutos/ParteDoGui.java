package CadastroProdutos;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class ParteDoGui extends JFrame {
    ProdutoCRUDE dao = new ProdutoCRUDE();
    JTable tabela;
    DefaultTableModel modelo;

    public ParteDoGui() {
        setTitle("Cadastro de Produtos");
        setSize(700, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel painelBotoes = new JPanel();
        JButton btnCadastrar = new JButton("Cadastrar Produto");
        JButton btnListar = new JButton("Listar Produtos");
        JButton btnAtualizar = new JButton("Atualizar Produto");
        JButton btnExcluir = new JButton("Excluir Produto");
        JButton btnSair = new JButton("Sair");

        painelBotoes.add(btnCadastrar);
        painelBotoes.add(btnListar);
        painelBotoes.add(btnAtualizar);
        painelBotoes.add(btnExcluir);
        painelBotoes.add(btnSair);

        modelo = new DefaultTableModel(new Object[]{"Código", "Nome", "Descrição", "Preço", "Qtd"}, 0);
        tabela = new JTable(modelo);

        add(painelBotoes, BorderLayout.NORTH);
        add(new JScrollPane(tabela), BorderLayout.CENTER);

        // Eventos dos botões
        btnCadastrar.addActionListener(e -> cadastrarProduto());
        btnListar.addActionListener(e -> listarProdutos());
        btnAtualizar.addActionListener(e -> atualizarProduto());
        btnExcluir.addActionListener(e -> excluirProduto());
        btnSair.addActionListener(e -> System.exit(0));
    }

    private void cadastrarProduto() {
        try {
            int codigo = Integer.parseInt(JOptionPane.showInputDialog("Código:"));
            String nome = JOptionPane.showInputDialog("Nome:");
            String descricao = JOptionPane.showInputDialog("Descrição:");
            double preco = Double.parseDouble(JOptionPane.showInputDialog("Preço:"));
            int quantidade = Integer.parseInt(JOptionPane.showInputDialog("Quantidade:"));

            Produto p = new Produto(codigo, nome, descricao, preco, quantidade);

            if (dao.adicionar(p)) {
                JOptionPane.showMessageDialog(this, "Produto cadastrado com sucesso!");
                listarProdutos();
            } else {
                JOptionPane.showMessageDialog(this, "Erro: Código já existente!");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro ao cadastrar: verifique os campos.");
        }
    }

    private void listarProdutos() {
        modelo.setRowCount(0);
        ArrayList<Produto> lista = dao.listar();
        for (Produto p : lista) {
            modelo.addRow(new Object[]{
                p.getCodigo(),
                p.getNome(),
                p.getDescricao(),
                p.getPreco(),
                p.getQtd()
            });
        }
    }

    private void atualizarProduto() {
        try {
            int codigo = Integer.parseInt(JOptionPane.showInputDialog("Código do produto a atualizar:"));
            Produto existente = dao.buscarPorCodigo(codigo);

            if (existente == null) {
                JOptionPane.showMessageDialog(this, "Produto não encontrado!");
                return;
            }

            String nome = JOptionPane.showInputDialog("Novo nome:", existente.getNome());
            String descricao = JOptionPane.showInputDialog("Nova descrição:", existente.getDescricao());
            double preco = Double.parseDouble(JOptionPane.showInputDialog("Novo preço:", existente.getPreco()));
            int quantidade = Integer.parseInt(JOptionPane.showInputDialog("Nova quantidade:", existente.getQtd()));

            Produto atualizado = new Produto(codigo, nome, descricao, preco, quantidade);
            dao.atualizar(atualizado);
            JOptionPane.showMessageDialog(this, "Produto atualizado com sucesso!");
            listarProdutos();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro ao atualizar: verifique os campos.");
        }
    }

    private void excluirProduto() {
        try {
            int codigo = Integer.parseInt(JOptionPane.showInputDialog("Código do produto a excluir:"));
            if (dao.excluir(codigo)) {
                JOptionPane.showMessageDialog(this, "Produto excluído!");
                listarProdutos();
            } else {
                JOptionPane.showMessageDialog(this, "Produto não encontrado!");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro ao excluir: verifique o código.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ParteDoGui().setVisible(true));
    }
}
