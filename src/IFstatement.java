
public class IFstatement extends StatementNode
{
	private String statement;
	private String lable;
	
	/**
	 * constructor
	 * @param statement
	 * @param lable
	 */
	public IFstatement(String statement,String lable)
	{
		this.statement = statement;
		this.lable = lable;
	}
	
	/**
	 *  read-only accessor
	 * @return
	 */
	public String getlable()
	{
		return lable;
	}
	
	/**
	 *  read-only accessor
	 * @return
	 */
	public String getstatement()
	{
		return statement;
	}
	@Override
	public String toString() 
	{
		// TODO Auto-generated method stub
		return "IF " + statement + " THEN " + lable ;
	}

	@Override
	public void accept(StatementNodeVisitor visitor) {
		// TODO Auto-generated method stub
		
	}



}
