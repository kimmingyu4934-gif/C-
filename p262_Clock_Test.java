package 김민규;

import java.util.Calendar;
import java.util.Date;

public class p262_Clock_Test 
{	
	public static void main(String[] args) 
	{
		Clock[] clocks = new Clock[3];
		clocks[0] = new Clock();
		clocks[1] = new ForeignClock("Rome",9);
		clocks[2] = new ForeignClock("Tokyo",-7);
		
		for(Clock i : clocks)
		{
			System.out.println(i.getLocation() + ": " + i.getHours() + "시" +i.getMinutes() + "분" + i.getSeconds() + "초");
		}
		
		
//		System.out.println(korClock.getLocation() + ": " + korClock.getHours() + "시" +korClock.getMinutes() + "분" + korClock.getSeconds() + "초");
//		System.out.println(romeClock.getLocation() + ": " + romeClock.getHours() + "시" + romeClock.getMinutes() + "분" + romeClock.getSeconds() + "초");
//		System.out.println(tokyoClock.getLocation() + ": " + tokyoClock.getHours() + "시" +tokyoClock.getMinutes() + "분" + tokyoClock.getSeconds() + "초");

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
		long time = System.currentTimeMillis();
		Date date = new Date(time);
		int min = date.getMinutes();
		
		return min;
	}
	int getSeconds()
	{
		Date date = Calendar.getInstance().getTime();
		int sec = date.getSeconds();
		
		return sec;
	}
}

class ForeignClock extends Clock
{
	String location;
	int timeDiff;
	@Override
	public String getLocation() {return location;}
	public ForeignClock(String loc, int diff) {location = loc; timeDiff = diff;}
	@Override
	int getHours()
	{
		int local = super.getHours();
		
		int tmp = local + timeDiff;
		tmp = (tmp < 0) ? (24 + tmp) : tmp;
		return tmp;
	}
}
