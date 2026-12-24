package com.api.async_rag.database.repository;

import com.api.async_rag.database.entity.DocumentoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface IDocumentoRepository extends JpaRepository<DocumentoEntity, UUID> {

}
