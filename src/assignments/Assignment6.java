package assignments;
public class Assignment6 {
	int balance = 1000;

	public static void main(String[] args) {
		Assignment6 obj = new Assignment6();
		try {
			obj.withdraw(1000);	
		}
		catch(InsufficientBalance e)
		{
			 System.out.println(e.getMessage());
		}
		}
	
	public void withdraw(int draw) throws InsufficientBalance{
			if(draw==balance || draw<balance)
			{
				System.out.println("get money");
			}
			else
			{
				throw new InsufficientBalance();
			}
		
			
		}
	}

