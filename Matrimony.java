class Matrimony
{
	public static void main(String[] args)
	{
		char gender='M';
		int age=21;
		if(gender == 'M')
		{
			System.out.println("You are male");
			if(age >=21)
			{
				System.out.println("You are eligible to get Married");
			}else{
				System.out.println("You are NOT eligible to get Married");
			}
		}else if(gender=='F'){
			System.out.println("You are Female");
			if(age >=18)
			{
				System.out.println("You are eligible to get Married");
			}else{
				System.out.println("You are NOT eligible to get Married");
			}
		}else{
			System.out.println("Enter correct gender!");
		}


	}

}