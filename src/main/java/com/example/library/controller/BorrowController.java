package com.example.library.controller;

import com.example.library.entity.BorrowRecord;
import com.example.library.service.BorrowService;

import java.util.List;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/borrow")
public class BorrowController {

    private final BorrowService service;

    public BorrowController(BorrowService service){
        this.service = service;
    }

    // HISTORY API
    @GetMapping("/history")
    public List<BorrowRecord> history(){
        return service.getHistory();
    }

    // BORROW
    @PostMapping("/{bookId}")
    public BorrowRecord borrow(@PathVariable Long bookId,
                               @RequestParam String name){
        return service.borrow(bookId,name);
    }

    // RETURN
    @PutMapping("/return/{id}")
    public BorrowRecord returnBook(@PathVariable Long id){
        return service.returnBook(id);
    }
}


