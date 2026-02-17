package com.example.library.service;

import com.example.library.entity.Book;
import com.example.library.entity.BorrowRecord;
import com.example.library.repository.BookRepository;
import com.example.library.repository.BorrowRepository;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class BorrowService {

    private final BorrowRepository borrowRepo;
    private final BookRepository bookRepo;

    public BorrowService(BorrowRepository borrowRepo,
                         BookRepository bookRepo){
        this.borrowRepo = borrowRepo;
        this.bookRepo = bookRepo;
    }

    // BORROW
    public BorrowRecord borrow(Long bookId, String name){

        Book book = bookRepo.findById(bookId).orElseThrow();

        book.setAvailable(false);
        bookRepo.save(book);

        BorrowRecord r = new BorrowRecord();
        r.setBook(book);
        r.setBorrowerName(name);
        r.setBorrowDate(LocalDate.now());
        r.setDueDate(LocalDate.now().plusDays(7));

        return borrowRepo.save(r);
    }

    // RETURN
    public BorrowRecord returnBook(Long id){

        BorrowRecord r = borrowRepo.findById(id).orElseThrow();

        r.setReturnDate(LocalDate.now());

        if(r.getDueDate()!=null &&
           r.getReturnDate().isAfter(r.getDueDate())){

            long days = ChronoUnit.DAYS.between(
                    r.getDueDate(),
                    r.getReturnDate());

            r.setFine(days * 10);
        }

        Book book = r.getBook();
        book.setAvailable(true);
        bookRepo.save(book);

        return borrowRepo.save(r);
    }

    // HISTORY
    public List<BorrowRecord> getHistory(){
        return borrowRepo.findAllByOrderByBorrowDateDesc();
    }
}

