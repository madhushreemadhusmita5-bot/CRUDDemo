package com.example.demo.entity;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

import jakarta.xml.bind.annotation.adapters.XmlAdapter;

public class DateAdapter extends XmlAdapter<String , Date> {
	
	private static final ThreadLocal<DateFormat> dateFormat = new ThreadLocal<DateFormat>() {
	
	@Override
	protected DateFormat initialValue() {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    }
	
	};

	@Override
	public Date unmarshal(String v) throws Exception {
		// TODO Auto-generated method stub
		return dateFormat.get().parse(v);
	}

	@Override
	public String marshal(Date v) throws Exception {
		// TODO Auto-generated method stub
		return dateFormat.get().format(v);
	}
	

}
