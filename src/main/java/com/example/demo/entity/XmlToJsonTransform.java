package com.example.demo.entity;

import org.json.JSONObject;
import org.json.XML;

public class XmlToJsonTransform {

	public static void main(String[] args) {
		JSONObject json = XML.toJSONObject("<root><name>John</name><age>30</age></root>");
		String jsonStr = json.toString(4);
		System.out.println(jsonStr);
	}
}
