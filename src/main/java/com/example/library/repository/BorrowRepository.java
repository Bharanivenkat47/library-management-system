package com.example.library.repository;

import com.example.library.entity.BorrowRecord;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface BorrowRepository extends JpaRepository<BorrowRecord,Long> {

	List<BorrowRecord> findAllByOrderByBorrowDateDesc();
}