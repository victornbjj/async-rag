package com.api.async_rag.storage;

import java.io.IOException;

public interface Storage {
    String salvarArquivo(byte[] conteudo, String novoNome) throws IOException;
    byte[] lerArquivo(String caminhoArquivo);
}
