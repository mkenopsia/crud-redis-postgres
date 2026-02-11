package ru.mkenopsia.crudredispostgres;

import lombok.Builder;

@Builder
public record BookDto(String name, String author) {
}
