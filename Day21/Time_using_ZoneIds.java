package Day21;

import java.time.LocalTime;
import java.time.ZoneId;

public class Time_using_ZoneIds {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LocalTime t =LocalTime.now(ZoneId.of("America/Panama"));
		System.out.println(t);
		for(String i:ZoneId.getAvailableZoneIds())
		{
			System.out.println(i);
		}

	}

}
