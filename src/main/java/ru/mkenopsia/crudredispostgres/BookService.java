package ru.mkenopsia.crudredispostgres;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class BookService {

    private final BookRepository bookRepository;
    private final CacheBookRepository cacheBookRepository;

    @Transactional
    public BookDto createBook(final BookDto bookDto) {
        BookEntity bookEntity = BookEntity.builder()
                .name(bookDto.name())
                .author(bookDto.author())
                .build();

        bookRepository.save(bookEntity);

        saveToRedis(bookEntity);

        return bookDto;
    }

    @Transactional(readOnly = true)
    public BookDto getBook(final String name) {
        if(cacheBookRepository.existsById(name)) {
            BookCacheInfo info = cacheBookRepository.findById(name).get();
            log.info("Найдена книга {} в кеше", info);
            return new BookDto(info.getName(), info.getAuthor());
        }

        log.info("Поиск книги {} в postgres", name);
        BookEntity bookEntity = bookRepository.findByName(name)
                .orElseThrow(EntityNotFoundException::new);
        log.info("Найдена книга {} в postgres", bookEntity);
        saveToRedis(bookEntity);
        return new BookDto(bookEntity.getName(), bookEntity.getAuthor());
    }

    private void saveToRedis(BookEntity bookEntity) {
        BookCacheInfo bookCacheInfo = BookCacheInfo.builder()
                .name(bookEntity.getName())
                .author(bookEntity.getAuthor())
                .build();
        cacheBookRepository.save(bookCacheInfo);
    }
}
