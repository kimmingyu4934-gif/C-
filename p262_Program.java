package 김민규;

public class p262_Program 
{
	public static void main(String[] args) 
	{
		ParentClass obj = new ChildClass();
		obj.print();
	}
}

class ParentClass
{
	public void print()
	{
		System.out.println("부모 클래스의 print() 맴버 함수");
	}
}

class ChildClass extends ParentClass
{
//	private int data;
	@Override
	public void print()
	{
		super.print();
		System.out.println("자식클래스의 print() 맴버 함수");
	}
	
	public void print2()
	{
		
	}
}