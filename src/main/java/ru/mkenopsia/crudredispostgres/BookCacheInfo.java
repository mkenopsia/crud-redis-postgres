package ru.mkenopsia.crudredispostgres;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.redis.core.RedisHash;

@RedisHash(value = "books", timeToLive = 1800L)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class BookCacheInfo {

    @Id
    private String name;

    private String author;
}
