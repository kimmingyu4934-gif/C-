package 김민규;

import java.util.Random;

public class p256_SharedData 
{
	public static void main(String[] args) 
	{
		SharedData2 buf = new SharedData2();
		Consumer c = new Consumer(buf);
		Producer p = new Producer(buf);
		
		for(int i = 0; i < 3; i++)
		{
			p.produce();
			c.consume();
		}
	}
}

class SharedData2
{
	private int count = 0;
	public final int MaxSize = 100;
	private int[] buffer = new int[MaxSize];
	public int getVal()
	{
		if(count != 0) return buffer[--count];
		else return -1;
	}
	public int setVal(int s)
	{
		if(count != MaxSize)
		{
			buffer[count++] = s;
			return count;
		}
		else return -1;
	}
}

class Producer
{
	private Random generator = new Random();
	private SharedData2 buffer;
	public Producer(SharedData2 s) {buffer = s;}
	public void produce()
	{
		int loop = generator.nextInt(4) + 2;
		int res, val;
		for(int i = 0; i < loop; i++)
		{
			val = generator.nextInt(101);
			res = buffer.setVal(val);
			if(res < 0) System.out.println("write : 버피가 꽉 차 데이터를 추가할 수 없습니다.");
			System.out.println("write : " + val);
		}
	}
}
class Consumer
{
	private Random generator = new Random();
	private SharedData2 buffer;
	public Consumer(SharedData2 s) {buffer = s;}
	public void consume() 
	{
		int loop = generator.nextInt(4) + 2;
		int res;
		for(int i = 0; i < loop; i++)
		{
			res = buffer.getVal();
			if(res < 0) System.out.println("read : 데이터가 없습니다.");
			else System.out.println("read : " + res);
		}
	}
}