package com.example.demo.entity;

import java.util.Date;

import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;
import jakarta.xml.bind.annotation.XmlType;
import jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;

@XmlRootElement
@XmlType
public class Book {

	   private Long id;
	    private String name;
	    private String author;
	    private int year;
	    private Date date;
	    
	    public Book() {
			super();
		}

	    
		public Book(Long id, String name, String author, int year, Date date) {
			super();
			this.id = id;
			this.name = name;
			this.author = author;
			this.year = year;
			this.date = date;
		}

		public Long getId() {
			return id;
		}
		
		@XmlAttribute
		public void setId(Long id) {
			this.id = id;
		}
		public String getName() {
			return name;
		}
		
		@XmlElement
		public void setName(String name) {
			this.name = name;
		}
		public String getAuthor() {
			return author;
		}
		
		@XmlElement
		public void setAuthor(String author) {
			this.author = author;
		}
		public int getYear() {
			return year;
		}
		
		@XmlTransient
		public void setYear(int year) {
			this.year = year;
		}
		public Date getDate() {
			return date;
		}
		
		@XmlJavaTypeAdapter(DateAdapter.class)
		public void setDate(Date date) {
			this.date = date;
		}
		@Override
		public String toString() {
			return "Book [id=" + id + ", name=" + name + ", author=" + author + ", year=" + year + ", date=" + date
					+ "]";
		}
	    
	    
}
