import java.util.Scanner;
class SwitchDemo
{
	public static void main(String[] args) 
	{
	   // int n = 1;
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter the n value :");
//		int n = sc.nextInt();
//
//			switch(n)
//		{
//			case 1:
//			System.out.println("Value is 1");
//			break;
//
//			case 2:
//			System.out.println("Value is 2");
//			break;
//
//			case 3:
//			System.out.println("Value is 3");
//			break;
//
//			case 4:
//			System.out.println("Value is 4");
//			break;
//
//			default:
//				System.out.println("Value does not exist");
//	}
				
	       
				
		//Homework
		//1.Take string value from user
		
//		Scanner sc = new Scanner(System.in);
//
//		System.out.println("Enter the user name :" );
//		String name = sc.nextLine();
//
//		System.out.println("User name is :"+name);
		//2.Ask user which subject we want to choose
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Subject name :" );
		String subject = sc.nextLine();
		
		switch (subject)
		{
		case "math":
		     System.out.println("User choose th math" );
		break;
		case "english":
		     System.out.println("User choose th english" );
		 break;
		case "hindi":
		     System.out.println("User choose th hindi" );
		break;
		case "computer network":
		     System.out.println("User choose th computer network" );
		break;
		case "iot":
		     System.out.println("User choose th iot" );
		break;
		case "cloud":
		     System.out.println("User chooses th cloud" );
		break;
		default:
			System.out.println("this subject doesn't not exist");
		}
	}
}
