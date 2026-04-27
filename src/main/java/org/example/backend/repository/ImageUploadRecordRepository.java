package org.example.backend.repository;

import org.example.backend.entity.ImageUploadRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ImageUploadRecordRepository extends JpaRepository<ImageUploadRecord, Long> {
}
