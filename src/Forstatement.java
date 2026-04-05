
public class Forstatement extends StatementNode
{
	private String increment ;
	private String statement;
	private String limit ;
	
	/**
	 * constructor
	 * @param statement
	 * @param limit
	 * @param increment
	 */
	public Forstatement(String statement,String limit ,String increment )
	{
		this.increment = increment ;
		this.statement = statement;
		this.limit  = limit ;
	}
	
	public String getlimit ()
	{
		return limit ;
	}
	
	public String getstatement()
	{
		return statement;
	}
	
	public String getincreceNumber()
	{
		return increment;
	}
	@Override
	public String toString() 
	{
		return "FOR " + statement + "to " + limit  + "STEP " + increment ;
	}

	@Override
	public void accept(StatementNodeVisitor visitor) {
		// TODO Auto-generated method stub
		
	}



}
