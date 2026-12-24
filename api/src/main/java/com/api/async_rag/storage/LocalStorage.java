package com.api.async_rag.storage;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;

@Component
public class LocalStorage implements Storage{


    private final Path caminhoPasta;


    public LocalStorage(@Value("${storage.local.caminho-pasta}") Path caminhoPasta){
        this.caminhoPasta = caminhoPasta;
    }

    @Override
    public String salvarArquivo(byte[] conteudo, String novoNome) throws IOException {
      try{
          Files.createDirectories(caminhoPasta);
          Path destino = caminhoPasta.resolve(novoNome);
          Files.write(destino, conteudo);
          return novoNome;
      }
      catch(IOException e){
          throw new UncheckedIOException("Erro ao salvar o arquivo" + novoNome, e);
      }
    }

    @Override
    public byte[] lerArquivo(String caminhoArquivo) {
        return  new byte[1];
    }

}
