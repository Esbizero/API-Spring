package org.padraoProjeto.padraoProjetoSpring;

public interface UsuarioService {
    
    Iterable<Usuario> buscarAll();

    Usuario buscarPorId(Long id);

    void atualizar(Long id, Usuario usuario);

    void deletar(Long id);
}
