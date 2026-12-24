package com.example.cloud_file_storage.Entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor
@Table(name="Document")
public class DocumentEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private UserEntity user;

    @Column(name = "path", nullable = false)
    private String path;

    @Column(name = "filename", nullable = false)
    private String filename;

    @Column(name="size", nullable = false)
    private Long size;

    @Column(name="type", nullable = false)
    private String type;
}
