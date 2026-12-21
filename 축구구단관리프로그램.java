package 김민규;

import java.util.Scanner;

public class 축구구단관리프로그램 {
	Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		축구구단관리프로그램 a = new 축구구단관리프로그램();
		a.start();
	}

	구단 team[] = new 구단[100];
	int teamcount = 0;

	void start() 
	{
		boolean flag = true;
		while (flag) 
		{
			System.out.println("<축구선수 관리 프로그램>");
			System.out.println("1.구단 추가");
			System.out.println("2.구단 편집");
			System.out.println("3.구단 삭제");
			System.out.println("4.구단 보기");
			System.out.println("5.프로그램 종료");
			int chose;
			chose = sc.nextInt();sc.nextLine();
			switch (chose) 
			{
			case 1:
				구단추가();
				break;
				
			case 2:
				구단편집();
				break;
				
			case 3:
				구단삭제();
				break;
				
			case 4:
				구단보기();
				
			default:
				flag = false;
			}
		}

	}

	public void 구단추가() 
	{
		System.out.println("<<구단추가>>");
		System.out.print("구단이름 입력 : ");
		String name;
		name = sc.nextLine();
		team[teamcount] = new 구단(name);
		System.out.println("구단이 생성되었습니다.");
		teamcount++;
	}

	public void 구단편집() 
	{
		System.out.println("<<구단 편집>>");
		for (int i = 0; i < teamcount; i++)
			System.out.println(i + 1 + ". " + getTeam()[i].getName());
		System.out.println(teamcount + 1 + ". 나가기");
		System.out.print("편집 할 구단 입력 : ");
		int chose = sc.nextInt();sc.nextLine();
		if (chose == teamcount + 1)
			return;

		team[chose-1].edit();
	}

	public void 구단삭제() //3
	{
		System.out.println("<<구단삭제>>");
		for(int i = 0; i < teamcount; i++)
		{
			System.out.println(i+1 + "." + team[i].getName());
		}
		System.out.println(teamcount+1 + ".나가기");
		System.out.println("삭제 할 코치를 입력하세요.");
		int chose = sc.nextInt()-1;
		if(chose == teamcount)
			return;
		team[chose].delete();
		teamcount--;
		for(int i = chose; i < teamcount; i++)
		{
			team[i] = team[i+1];
		}
		team[teamcount] = null;
	}

	public void 구단보기() 
	{
		System.out.println("<<구단 보기>>");
		for(int i = 0; i < teamcount; i++)
		{
			System.out.println(i+1 + "." + " " + getTeam()[i].getName());
		}
		System.out.println(teamcount+1 + ". 나가기");
		int chose = sc.nextInt();
		if (chose == teamcount + 1)
			return;
		team[chose - 1].show();
	}

	public 구단[] getTeam() {
		return team;
	}

	public void setTeam(구단[] team) {
		this.team = team;
	}

	public int getTeamcount() {
		return teamcount;
	}

	public void setTeamcount(int teamcount) {
		this.teamcount = teamcount;
	}
}

class 구단 
{
	Scanner sc = new Scanner(System.in);
	String name;
	선수[] player = new 선수[100];
	int playercount = 0;
	감독[] coach = new 감독[100];
	int coachcount = 0;

	
	
	public void delete()
	{
		name = null;
		for(int i = 0; i < playercount; i ++)
		{
			player[i].delete();
			player[i] = null;
		}
		
		for(int i = 0; i < coachcount; i ++)
		{
			coach[i].delete();
			coach[i] = null;
		}
		
		player = null;
		coach = null;
	}
	public 구단(String name) 
	{
		this.name = name;
	}
	
	public String getName() {
		return name;
	}

	public void edit() 
	{
		boolean flag = true;
		while(flag)
		{
			System.out.println("<<<"+ getName() +"를 편집합니다>>>");
			System.out.println("1.코치추가");
			System.out.println("2.선수추가");
			System.out.println("3.코치삭제");
			System.out.println("4.선수삭제");
			System.out.println("5.나가기");
			int chose = sc.nextInt();sc.nextLine();
			switch(chose)
			{
				case 1:
					코치추가();
					break;
				case 2:
					선수추가();
					break;
				case 3:
					코치삭제();
					break;
				case 4:
					선수삭제();
					break;
				default:
					flag = false;
					
			}
		}
		
	}
	
	
	
	public void show()
	{
		System.out.println("감독");
		for(int i = 0; i < coachcount; i++)
			System.out.println(i+1 + ". " + coach[i].getName() + " 감독");
		
		System.out.println("선수");
		for(int i = 0; i < playercount; i++)
			System.out.println(i+1 + ". " + player[i].getName() + " 선수");
	}
	public void 코치추가() 
	{
		System.out.println("<<코치추가>>");
		System.out.print("코치이름을 입력해주세요 : ");
		String name = sc.next();
		System.out.print("코치연봉을 입력해주세요 : ");
		int income = sc.nextInt();
		coach[coachcount] = new 감독(name,income);
		System.out.println(">" + coach[coachcount].getName() +"님이 추가되었습니다.");
		coachcount++;
	}

	public void 선수추가() 
	{
		System.out.println("<<선수추가>>");
		System.out.print("선수이름 입력 : ");
		String name;
		name = sc.nextLine();
		System.out.print("선수연봉 입력(만원) : ");
		int income;
		income = sc.nextInt();sc.nextLine();
		player[playercount] = new 선수(name,income);
		System.out.println(name + "님이 추가되었습니다.");
		playercount++;
	}

	public void 코치삭제() //1
	{
		System.out.println("<<코치삭제>>");
		for(int i = 0; i < coachcount; i++)
		{
			System.out.println(i+1 + "." + coach[i].getName());
		}
		System.out.println(coachcount+1 + ".나가기");
		System.out.println("삭제 할 코치를 입력하세요.");
		int chose = sc.nextInt()-1;
		if(chose == coachcount)
			return;
		coach[chose].delete();
		coachcount--;
		for(int i = chose; i < coachcount; i++)
		{
			coach[i] = coach[i+1];
		}
		coach[coachcount] = null;
	}

	public void 선수삭제()//2
	{
		System.out.println("<<선수삭제>>");
		for(int i = 0; i < playercount; i++)
		{
			System.out.println(i+1 + "." + player[i].getName());
		}
		System.out.println(playercount+1 + ".나가기");
		System.out.println("삭제 할 선수를 입력하세요.");
		int chose = sc.nextInt()-1;
		if(chose == playercount)
			return;
		player[chose].delete();
		playercount--;
		for(int i = chose; i < playercount; i++)
		{
			player[i] = player[i+1];
		}
		player[playercount] = null;
	}
}

class 선수 
{
	String name;
	int income;
	
	public 선수(String name, int income)
	{
		this.name = name;
		this.income = income;
	}
	
	public String getName() {
		return name;
	}
	public int getIncome() {
		return income;
	}
	
	public void delete()
	{
		name = null;
	}
}

class 감독
{
	String name;
	int income;
	
	public 감독(String name, int income)
	{
		this.name = name;
		this.income = income;
	}

	public String getName() {
		return name;
	}

	public int getIncome() {
		return income;
	}
	
	public void delete()
	{
		name = null;
	}
}