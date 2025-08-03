package com.example.dto;

import java.time.LocalDate;

import com.example.entity.Authour;
import com.example.entity.Genre;
import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookDto {
	private int bookId;
	@NotBlank(message = "Bookname should not blank")
	@NotNull(message = "Bookname should not blank")
	private String bookName;
	@JsonFormat(pattern = "dd-MM-yyyy")//for client
	@PastOrPresent(message = "Accept only past date")
	private LocalDate publishedDate;
	@PositiveOrZero
	private float cost;
	@PositiveOrZero
	private int stock;
	@Enumerated(EnumType.STRING)
	private Genre genre;
	private int authourId;

	public int getBookId() {
		return bookId;
	}

	public void setBookId(int bookId) {
		this.bookId = bookId;
	}

	public String getBookName() {
		return bookName;
	}

	public void setBookName(String bookName) {
		this.bookName = bookName;
	}

	public LocalDate getPublishedDate() {
		return publishedDate;
	}

	public void setPublishedDate(LocalDate publishedDate) {
		this.publishedDate = publishedDate;
	}

	public float getCost() {
		return cost;
	}

	public void setCost(float cost) {
		this.cost = cost;
	}

	public int getStock() {
		return stock;
	}

	public void setStock(int stock) {
		this.stock = stock;
	}

	public Genre getGenre() {
		return genre;
	}

	public void setGenre(Genre genre) {
		this.genre = genre;
	}

	public int getAuthourId() {
		return authourId;
	}

	public void setAuthourId(int authourId) {
		this.authourId = authourId;
	}
}
