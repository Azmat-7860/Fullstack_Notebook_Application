package com.ak.service;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.ak.dto.NotesDTO;

public interface INoteMgmtService {

	ResponseEntity<List<NotesDTO>> showAllNotes();
	public String saveNote(NotesDTO dto);

}
