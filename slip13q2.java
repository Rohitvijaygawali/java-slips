

import java.time.*;
import java.time.format.DateTimeFormatter;
class TIME
{
	TIME()
	{
		ZonedDateTime now=ZonedDateTime.now(ZoneId.of("Asia/Kolkata"));
		System.out.println("CURRENT DATE IS : "+DateTimeFormatter.ofPattern("dd/MM/yy").format(now));
		System.out.println("CURRENT DATE IS : "+DateTimeFormatter.ofPattern("dd-MM-yy").format(now));
		System.out.println("CURRENT DATE IS : "+DateTimeFormatter.ofPattern("EEEE MMMM dd yyyy").format(now));
		System.out.println("CURRENT DATE IS : "+DateTimeFormatter.ofPattern("EE MMMM dd hh:mm:ss z yyyy").format(now));
		System.out.println("CURRENT DATE IS : "+DateTimeFormatter.ofPattern("dd/MM/yy hh:mm:ss a XXX").format(now));
	}
}
class slip13q2{
    public static void main(String arg[]){
        new TIME();
    }
}