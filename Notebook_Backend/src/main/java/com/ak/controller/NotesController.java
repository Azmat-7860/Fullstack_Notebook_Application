package com.ak.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ak.dto.NotesDTO;
import com.ak.service.INoteMgmtService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/notes")
public class NotesController {
	@Autowired
	private INoteMgmtService noteMgmtService;

	@GetMapping("/showAll")
	public ResponseEntity<List<NotesDTO>> showAllNotes() {
//		System.out.println("NotesController.showAllNotes()");
		return noteMgmtService.showAllNotes();
	}
	@PostMapping("/createOne")
	public ResponseEntity<String> createNote(@RequestBody NotesDTO dto){
		String msg = noteMgmtService.saveNote(dto);
		return new  ResponseEntity<String>(msg,HttpStatus.OK);
	}
	
}
