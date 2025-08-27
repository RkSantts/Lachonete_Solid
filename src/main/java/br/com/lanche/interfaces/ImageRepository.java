package br.com.lanche.interfaces;

import java.io.File;
import java.io.IOException;

public interface ImageRepository {
    void salvarImagem(File imagemOrigem, int id) throws IOException;
    void excluirImagem(int id);
    File buscarImagem(int id);
}
