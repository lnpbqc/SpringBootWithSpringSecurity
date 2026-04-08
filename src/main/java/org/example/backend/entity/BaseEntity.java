package org.example.backend.entity;


import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@MappedSuperclass
@Data
public class BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    // 创建时间
    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createTime;

    // 修改时间
    @UpdateTimestamp
    private LocalDateTime updateTime;
}
