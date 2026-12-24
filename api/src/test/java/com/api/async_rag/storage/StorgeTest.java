package com.api.async_rag.storage;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

class StorgeTest {

    @Test
    void deveSalvarArquivo(@TempDir Path pasta) throws IOException {
        LocalStorage localStorage = new LocalStorage(pasta);
        byte[] conteudo =  {1,2,3};

        String nome = localStorage.salvarArquivo(conteudo, "teste.pdf");


        assertEquals("teste.pdf", nome);
        assertArrayEquals(conteudo, Files.readAllBytes(pasta.resolve(nome)));


    }
}
