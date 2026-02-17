package com.example.library.service;

import com.example.library.entity.Book;
import com.example.library.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    private final BookRepository repo;

    public BookService(BookRepository repo) {
        this.repo = repo;
    }

    public Book save(Book book) {
        return repo.save(book);
    }
    
    public List<Book> search(String keyword){
        return repo.findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCase(keyword, keyword);
        
    }


    public List<Book> getAll() {
        return repo.findAll();
    }

    public Book getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Book update(Long id, Book book) {
        Book b = repo.findById(id).orElse(null);
        if (b != null) {
            b.setTitle(book.getTitle());
            b.setAuthor(book.getAuthor());
            b.setGenre(book.getGenre());
            b.setAvailable(book.isAvailable());
            return repo.save(b);
        }
        return null;
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}

