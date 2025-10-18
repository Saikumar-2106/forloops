package javaproblems;

public class forloops {
	
	public static void main(String[] args) {
		
		divisibleby7();  // Print numbers from 1 to 100, but skip all numbers divisible by 7 (continue). Stop completely if the number is greater than 70 (break).
		
		multiplies4();   // Print numbers from 1 to 50 → skip multiples of 4 (continue) but stop if the number is divisible by 25 (break).

		divisibecheck(); // Read numbers from 10 to 100 → print numbers divisible by 2 or 3, skip others (continue), but stop (break) if a number is divisible by both 2 and 3

		
	}
	
	public static void divisibleby7()
	{
		for(int i=1;i<=100;i++)
		{
			if(i<=70)
			{
				if(i%7==0)
				{
					continue;
				}
				else
				{
					System.out.print(i+" ");
				}
			}
			
		}
		System.out.println();
	}
	public static void multiplies4()
	{
		for(int i=1;i<=50;i++)
		{
			if(i%4==0)
			{
				continue;
			}
			else if(i%25==0)
			{
				break;
			}
			System.out.print(i+" ");
		}
		System.out.println();
		
	}
	public static void divisibecheck()
	{
		for (int i = 10; i <= 100; i++) {

            if (i % 2 != 0 && i % 3 != 0) {
                continue;
            }
            else if (i % 2 == 0 && i % 3 == 0) {
                break;
            }
            System.out.println(i);
        }
	}

}
