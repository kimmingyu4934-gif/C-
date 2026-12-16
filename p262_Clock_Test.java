package 김민규;

import java.util.Calendar;

public class p262_Clock_Test 
{	
	public static void main(String[] args) 
	{
		Clock korClock = new Clock();
		ForeignClock romeClock = new ForeignClock("Rome",9);
		ForeignClock tokyoClock = new ForeignClock("Tokyo",-7);
		
		System.out.println(korClock.getLocation() + ": " + korClock.getHours() + "시" +korClock.getMinutes() + "분" + korClock.getSeconds() + "초");
		System.out.println(romeClock.getLocation() + ": " + romeClock.getHours() + "시" + romeClock.getMinutes() + "분" + romeClock.getSeconds() + "초");
		System.out.println(tokyoClock.getLocation() + ": " + tokyoClock.getHours() + "시" +tokyoClock.getMinutes() + "분" + tokyoClock.getSeconds() + "초");

	}
}

class Clock
{
	public String getLocation() {return "한국";}
	int getHours()
	{
		int hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY);
		return hour;
	}
	int getMinutes()
	{
		long time = System.currentTimeMillis(); //263p
	}
}
