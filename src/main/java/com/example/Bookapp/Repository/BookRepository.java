package com.example.Bookapp.Repository;

import com.example.Bookapp.Entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book,Integer> {
      public Book findBookByTitle(String title);
}
