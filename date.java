package Project1;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

public class date {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*
		 
		
		String pattern ="dd-MM-yyyy";
		SimpleDateFormat simpleDateFormate = new SimpleDateFormat(pattern);
		
		String date = simpleDateFormate.format(new Date());
		System.out.println(date);
		
		 */
		//Print time 
		String pattern = "hh:mm a";
		SimpleDateFormat simpleTimeformat = new SimpleDateFormat(pattern);
		simpleTimeformat.setTimeZone(TimeZone.getTimeZone("America/New_York"));
		
		String time= simpleTimeformat.format(new Date());
		
		System.out.println("Current time in US formate:" + time);
	}

}
