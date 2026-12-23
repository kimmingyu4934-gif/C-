package ±ËπŒ±‘;

interface Greeting
{
	String message();
}
public class p281_AnonymousTest 
{
	public void display(Greeting g)
	{
		System.out.println(g.message());//3,5
	}
	
	public static void main(String[] args) 
	{
		p281_AnonymousTest ob = new p281_AnonymousTest();//1
		ob.display(new Greeting() {//2
			
			@Override
			public String message() {
				// TODO Auto-generated method stub
				return "æ»≥Á«œººø‰";//4
			}
		});
		//ob.display(new Greeting() {public String message() {return "æ»≥Á«œººø‰";}});
	}
}
