package br.com.lanche.repositories;

import br.com.lanche.interfaces.ImageRepository;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

public class ImageRepositoryImpl implements ImageRepository{
    private final String pasta = "imagens";

    @Override
    public void salvarImagem(File imagemOrigem, int id) throws IOException {
        if (imagemOrigem == null || !imagemOrigem.exists() || !imagemOrigem.isFile()) {
            throw new FileNotFoundException("Imagem de origem não encontrada: "
                    + (imagemOrigem != null ? imagemOrigem.getAbsolutePath() : "null"));
        }

        File destino = new File(pasta, id + ".jpg");


        if (!destino.getParentFile().exists()) {
            destino.getParentFile().mkdirs();
        }

        Files.copy(
                imagemOrigem.toPath(),
                destino.toPath(),
                StandardCopyOption.REPLACE_EXISTING
        );
    }

    @Override
    public void excluirImagem(int id) {
        File arquivo = new File(pasta + "/" + id + ".jpg");
        if (arquivo.exists()) {
            arquivo.delete();
        }
    }

    @Override
    public File buscarImagem(int id) {
        File arquivo = new File(pasta + "/" + id + ".jpg");
        return arquivo.exists() ? arquivo : null;
    }
}
