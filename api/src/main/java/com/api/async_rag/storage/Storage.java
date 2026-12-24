package com.api.async_rag.storage;

import java.io.IOException;

public interface Storage {
    String salvarArquivo(byte[] conteudo, String novoNome);
    byte[] lerArquivo(String caminhoArquivo);
}
