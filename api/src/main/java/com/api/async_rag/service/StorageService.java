package com.api.async_rag.service;

import com.api.async_rag.database.entity.DocumentoEntity;
import com.api.async_rag.database.repository.IDocumentoRepository;
import com.api.async_rag.storage.LocalStorage;
import com.api.async_rag.storage.Storage;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class StorageService {


   private final IDocumentoRepository documentoRepository;

   private final Storage storage;


    public StorageService(IDocumentoRepository documentoRepository, Storage storage) {
        this.documentoRepository = documentoRepository;
        this.storage = storage;
    }

    public UUID salvarArquivo(byte[] conteudo, String nomeOrignal){
        UUID uuid = UUID.randomUUID();
        String nomeAlterado = uuid + ".pdf";


        DocumentoEntity documento = DocumentoEntity.builder()
                    .nome(nomeOrignal)
                    .caminhoArquivo(storage.salvarArquivo(conteudo, nomeAlterado))
                    .build();
        documentoRepository.save(documento);
       return documento.getId();


    }


}
