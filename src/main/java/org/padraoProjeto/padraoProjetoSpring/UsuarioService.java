package org.padraoProjeto.padraoProjetoSpring;

public interface UsuarioService {
    
    Iterable<Usuario> buscarAll();

    Usuario buscarPorId(Long id);

    void deletar(Long id);
}
