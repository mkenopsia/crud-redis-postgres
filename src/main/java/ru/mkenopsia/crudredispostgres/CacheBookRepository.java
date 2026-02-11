package ru.mkenopsia.crudredispostgres;

import org.springframework.data.repository.CrudRepository;

public interface CacheBookRepository extends CrudRepository<BookCacheInfo, String> {
}
