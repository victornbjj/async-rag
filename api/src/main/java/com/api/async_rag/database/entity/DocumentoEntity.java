package com.api.async_rag.database.entity;

import com.api.async_rag.enums.Status;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "documentos")
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DocumentoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, length = 255)
    private String nome;

    @Column(nullable = false, length = 50)
    @Enumerated(EnumType.STRING)
    private Status status;

    @Column(nullable = false, name = "criado_em", updatable = false)
    @CreationTimestamp
    private Instant criadoEm;

    @Column(nullable = false, length = 255, name = "caminho_arquivo")
    private String caminhoArquivo;

    @PrePersist
    void definirStatus(){
      if(status == null){
          status = Status.PENDENTE;
      }
    }


}
