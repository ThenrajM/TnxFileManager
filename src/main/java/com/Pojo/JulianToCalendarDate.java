package com.Pojo;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.springframework.stereotype.Component;

@Component
public class JulianToCalendarDate 
{
	public String getDate(String input) throws ParseException 
	{
		DateFormat fmt1 = new SimpleDateFormat("yyDDD");
		Date date = fmt1.parse(input);
		DateFormat fmt2 = new SimpleDateFormat("dd-MM-yyyy");
		String output = fmt2.format(date);
		return output;
	}
}
