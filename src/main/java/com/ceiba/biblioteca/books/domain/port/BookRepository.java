package com.ceiba.biblioteca.books.domain.port;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ceiba.biblioteca.books.domain.model.Book;

public interface BookRepository extends JpaRepository<Book, String> {
}
