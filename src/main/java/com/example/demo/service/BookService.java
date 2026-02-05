package com.example.demo.service;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Date;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Book;

import jakarta.annotation.PostConstruct;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;

@Service
public class BookService {

	private JAXBContext context;
	private final String fileFolder = "C:\\Users\\Satyajit\\Documents\\workspace-spring-tool-suite-4-4.23.1.RELEASE\\CRUDdemo\\src\\main\\resources\\files";
	private final String filename = "Book1.xml";
	
//	@PostConstruct
//    void init() throws JAXBException {
//        context = JAXBContext.newInstance(Book.class);
//    }
	
	public void createXml() {
		Book book = new Book(1L, "Book1", "Author1", 1975, new Date());
		
		try {
			context = JAXBContext.newInstance(Book.class);
			Marshaller marshaller = context.createMarshaller();
			marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, Boolean.TRUE);
			
			Path dir = Path.of(fileFolder);
            Path pathToFile = dir.resolve(book.getName().concat(".xml"));
            
            if (Files.notExists(pathToFile)) {
                Files.createDirectories(dir);
                Files.createFile(pathToFile);
            }
            marshaller.marshal(book, pathToFile.toFile());
		}catch (Exception e) {
			throw new RuntimeException("Can't write the file");
		}
	}
	
	 public Book createBook() {
	        try {
	            Book book = (Book) context.createUnmarshaller()
	                           .unmarshal(Path.of(fileFolder, filename).toFile());
//	            book.setName("Book2");
//	            book.setAuthor("Author2");
	            return book;
	        } catch (JAXBException e) {
	            throw new RuntimeException("Can't read the file");
	        }
	    }
}
