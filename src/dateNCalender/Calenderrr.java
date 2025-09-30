package dateNCalender;

import java.text.SimpleDateFormat;
import java.util.Calendar;

public class Calenderrr {

	public static void main(String[] args) {
		// Calender class provides more functions than date class.
		
		Calendar cal = Calendar.getInstance();
		
		SimpleDateFormat sdf = new SimpleDateFormat();
		
		System.out.println(Calendar.DAY_OF_MONTH);
		System.out.println(Calendar.HOUR_OF_DAY);
		System.out.println(Calendar.AM);
		System.out.println(Calendar.MINUTE);
		
	}

}
