package com.ceiba.biblioteca.books.infraestructure.mapper;

import java.util.List;

import org.mapstruct.Mapper;

import com.ceiba.biblioteca.books.domain.model.Book;
import com.ceiba.biblioteca.books.infraestructure.dto.BookDTO;

@Mapper(componentModel = "spring")
public interface BookMapper {
    
    BookDTO toDto(Book Book);
    List<BookDTO> toDtoList(List<Book> Books);
}
