package dateNCalender;

import java.text.SimpleDateFormat;
import java.util.Date;

public class date {

	public static void main(String[] args) {
		
		Date date = new Date(); //Date is class to print date
		SimpleDateFormat sdf = new SimpleDateFormat("M/d/yyyy"); //by using this class you can print date in your own format
		
		System.out.println(sdf.format(date));
		
		System.out.println(date.getDate());
		System.out.println(date.toString()); //whole date and time Print;

	}

}
