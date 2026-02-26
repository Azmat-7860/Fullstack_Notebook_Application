package com.ak.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;

@Data
@AllArgsConstructor
@NoArgsConstructor
 public class NotesDTO {

    private Integer noteId;
    @NonNull
    private String noteTitle;

    @NonNull
    private String noteContent;

    @NonNull
    private Integer createdBy;  // userId
}
