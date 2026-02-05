package com.example.demo.entity;

import java.io.File;

import javax.xml.transform.Source;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerConfigurationException;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;

public class BookXmlXsltTransform {

	public static void main(String[] args) {
		try {
			
			File inputxml = new File("C:\\Users\\Satyajit\\Documents\\workspace-spring-tool-suite-4-4.23.1.RELEASE\\CRUDdemo\\src\\main\\resources\\files\\input.xml");
			File inputxsl = new File("C:\\Users\\Satyajit\\Documents\\workspace-spring-tool-suite-4-4.23.1.RELEASE\\CRUDdemo\\src\\main\\resources\\files\\transform.xsl");
			File outputxml = new File("C:\\Users\\Satyajit\\Documents\\workspace-spring-tool-suite-4-4.23.1.RELEASE\\CRUDdemo\\src\\main\\resources\\files\\output.xml");
			TransformerFactory factory = TransformerFactory.newInstance();
			
			Source xslSource = new StreamSource(inputxsl);
			
			Transformer transformer = factory.newTransformer(xslSource);
			
			Source xmlSource = new StreamSource(inputxml);
			
			transformer.transform(xmlSource, new StreamResult(outputxml));
			
		} catch (TransformerConfigurationException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (TransformerException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
