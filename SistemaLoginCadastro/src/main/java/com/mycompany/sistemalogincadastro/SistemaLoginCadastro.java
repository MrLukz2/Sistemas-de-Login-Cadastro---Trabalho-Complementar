package com.mycompany.sistemalogincadastro;

import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import java.awt.Component;
import java.awt.Container;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class SistemaLoginCadastro {
    // Lista para armazenar os usuários cadastrados em memória
    private static final List<Usuario> usuariosCadastrados = new ArrayList<>();

    public static boolean cadastrarUsuario(String nome, String email, String senha) {
        if (nome.isEmpty() || email.isEmpty() || senha.isEmpty()) {
            return false;
        }

        Usuario novoUsuario = new Usuario(nome, email, senha);
        usuariosCadastrados.add(novoUsuario);
        return true;
    }

    public static boolean validarLogin(String usuario, String senha) {
        for (Usuario u : usuariosCadastrados) {
            if (u.getEmail().equals(usuario) && u.getSenha().equals(senha)) {
                return true;
            }
        }
        return false;
    }

    public static void mostrarMensagem(Component parent, String mensagem) {
        JOptionPane.showMessageDialog(parent, mensagem);
    }

    public static void limparCampos(Container container) {
        for (Component c : container.getComponents()) {
            if (c instanceof JTextField) {
                ((JTextField) c).setText("");
            } else if (c instanceof JPasswordField) {
                ((JPasswordField) c).setText("");
            } else if (c instanceof Container) {
                limparCampos((Container) c);
            }
        }
    }
}
