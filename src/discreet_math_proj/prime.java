package discreet_math_proj;

import java.math.BigInteger;

public class prime {

	int num1;
	public void setNum(int num1)
	{
		this.num1=num1;
	}
	public int isPrime(BigInteger result_1)
	{
		for(int i=2 ; i<result_1.bitLength();i++)
		{
			if(result_1.mod(result_1)%i==0)
			{
				return 0;
			}
			
		}
		return 1;
	}
	
}
