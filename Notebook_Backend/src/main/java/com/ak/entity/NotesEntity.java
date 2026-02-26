package com.ak.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Data
@Entity
@Table(name = "NOTEBOOK_NOTES_TABLE")
@AllArgsConstructor
@NoArgsConstructor
@RequiredArgsConstructor
public class NotesEntity {

	@Id
	@SequenceGenerator(name = "notes_seq_gen", sequenceName = "notes_seq", initialValue = 1000, allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "notes_seq_gen")
	private Integer noteId;

	@NonNull
	@Column(length = 200)
	private String noteTitle;

	@NonNull
	@Column(length = 3000)
	private String noteContent;

	@NonNull
	private Integer createdBy; // this connected to user table userId who created note

	// Metadata
	@CreationTimestamp
	private LocalDateTime createdAt;

	@UpdateTimestamp
	private LocalDateTime updatedAt;

	@Version
	private Integer updateCount;
}
