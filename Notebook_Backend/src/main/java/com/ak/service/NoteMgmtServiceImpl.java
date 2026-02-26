package com.ak.service;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.ak.dto.NotesDTO;
import com.ak.entity.NotesEntity;
import com.ak.repository.NoteRepository;

@Service
public class NoteMgmtServiceImpl implements INoteMgmtService {

	@Autowired
	private NoteRepository noteRepo;
	@Autowired
	private ModelMapper model;

	@Override
	public ResponseEntity<List<NotesDTO>> showAllNotes() {
		List<NotesDTO> fetchedData = noteRepo.findAll()
				.stream()
				.map(note -> model.map(note, NotesDTO.class))
				.toList();
		
		return new ResponseEntity<List<NotesDTO>>(fetchedData,HttpStatus.OK);
	}

	@Override
	public String saveNote(NotesDTO dto) {
		System.out.println("NoteMgmtServiceImpl.saveNote()");
		System.out.println(dto);
		NotesEntity note = model.map(dto, NotesEntity.class);
		int id = noteRepo.save(note).getNoteId();
		
		return "Note created with ID : "+id;
	}

}
