package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Book;
import com.example.demo.service.BookService;

@RestController
@RequestMapping("/jaxbdemo")
public class BookController {

	@Autowired
	private BookService bookService;
	
	  @GetMapping("/javaObject")
	    public Book createBookFromXml() {
	        return bookService.createBook();
	    }

	    @GetMapping("/xml")
	    public String createXml() {
	        bookService.createXml();
	        return "Xml file has created";
	    }
}
