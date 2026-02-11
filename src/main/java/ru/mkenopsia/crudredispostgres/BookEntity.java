package ru.mkenopsia.crudredispostgres;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(schema = "book_management", name = "t_books")
public class BookEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "c_uuid")
    private UUID uuid;

    @Column(name = "c_name")
    private String name;

    @Column(name = "c_author")
    private String author;
}
