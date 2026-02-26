package com.ak.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ak.entity.NotesEntity;

public interface NoteRepository extends JpaRepository<NotesEntity, Integer> {
	List<NotesEntity> findByCreatedBy(Integer userId); // using in many time edit,delete etc

	List<NotesEntity> findByNoteTitleContainingIgnoreCase(String title);// using in filter
}
