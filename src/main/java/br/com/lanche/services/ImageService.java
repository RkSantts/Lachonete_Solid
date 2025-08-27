package br.com.lanche.services;

import br.com.lanche.interfaces.ImageRepository;
import java.io.File;
import java.io.IOException;

public class ImageService {
    private final ImageRepository imageRepository;

    public ImageService(ImageRepository imageRepository) {
        this.imageRepository = imageRepository;
    }

    public void salvar(File imagemOrigem, int id) throws IOException {
        imageRepository.salvarImagem(imagemOrigem, id);
    }

    public void excluir(int id) {
        imageRepository.excluirImagem(id);
    }

    public File buscar(int id) {
        return imageRepository.buscarImagem(id);
    }
}
