package com.example.library.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class BorrowRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String borrowerName;

    private LocalDate borrowDate;
    private LocalDate returnDate;
    private LocalDate dueDate;

    private double fine;

    @ManyToOne
    private Book book;

    // getters & setters

    public Long getId(){ return id; }
    public void setId(Long id){ this.id=id; }

    public String getBorrowerName(){ return borrowerName; }
    public void setBorrowerName(String borrowerName){ this.borrowerName=borrowerName; }

    public LocalDate getBorrowDate(){ return borrowDate; }
    public void setBorrowDate(LocalDate borrowDate){ this.borrowDate=borrowDate; }

    public LocalDate getReturnDate(){ return returnDate; }
    public void setReturnDate(LocalDate returnDate){ this.returnDate=returnDate; }

    // ⭐ MISSING BEFORE
    public LocalDate getDueDate(){ return dueDate; }
    public void setDueDate(LocalDate dueDate){ this.dueDate=dueDate; }

    // ⭐ MISSING BEFORE
    public double getFine(){ return fine; }
    public void setFine(double fine){ this.fine=fine; }

    public Book getBook(){ return book; }
    public void setBook(Book book){ this.book=book; }
}

