package com.example.entity;
import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Entity
@Data//for setter & getter
@NoArgsConstructor
@AllArgsConstructor
public class Book {
	@Id
private int bookId;
private String bookName;
private LocalDate publishedDate;
private float cost;
private int stock;
@Enumerated(EnumType.STRING)
private Genre genre;
@ManyToOne
@JoinColumn(name="auth_Id")
private Authour authourId;

	public int getBookId() {
		return bookId;
	}

	public String getBookName() {
		return bookName;
	}

	public LocalDate getPublishedDate() {
		return publishedDate;
	}

	public float getCost() {
		return cost;
	}

	public int getStock() {
		return stock;
	}

	public Genre getGenre() {
		return genre;
	}

	public Authour getAuthourId() {
		return authourId;
	}

	public void setBookId(int bookId) {
		this.bookId = bookId;
	}

	public void setBookName(String bookName) {
		this.bookName = bookName;
	}

	public void setPublishedDate(LocalDate publishedDate) {
		this.publishedDate = publishedDate;
	}

	public void setCost(float cost) {
		this.cost = cost;
	}

	public void setStock(int stock) {
		this.stock = stock;
	}

	public void setGenre(Genre genre) {
		this.genre = genre;
	}

	public void setAuthourId(Authour authourId) {
		this.authourId = authourId;
	}
}
