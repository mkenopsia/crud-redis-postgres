package ru.mkenopsia.crudredispostgres;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public BookDto createBook(@RequestBody final BookDto bookDto) {
        return bookService.createBook(bookDto);
    }

    @GetMapping("{name}")
    @ResponseStatus(HttpStatus.OK)
    public BookDto getBookDto(@PathVariable("name") final String name) {
        return bookService.getBook(name);
    }
}
