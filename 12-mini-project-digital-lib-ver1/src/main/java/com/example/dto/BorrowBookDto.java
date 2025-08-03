package com.example.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class BorrowBookDto {
	//@NotBlank(message = "must enter bookId")
	//@NotEmpty(message = "must enter bookId")
	
private int bookId;
	//@NotBlank(message = "must enter userId")
	//@NotEmpty(message = "must enter userId")
private int userId;

	public int getUserId() {
		return this.userId;
	}

	public int getBookId() {
		return bookId;
	}
}
