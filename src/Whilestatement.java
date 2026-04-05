
public class Whilestatement extends StatementNode
{
	String booleanexpression;
	String endWhileLabel;
	
	/**
	 * constructor
	 * @param booleanexpression
	 * @param endWhileLabel
	 */
	public Whilestatement(String booleanexpression,String endWhileLabel)
	{
		this.booleanexpression = booleanexpression;
		this.endWhileLabel = endWhileLabel;
	}
	
	/**
	 *  read-only accessor
	 * @return
	 */
	public String getbooleanexpression()
	{
		return booleanexpression;
	}
	
	/**
	 *  read-only accessor
	 * @return
	 */
	public String getEndlable()
	{
		return endWhileLabel;
	}
	
	@Override
	public String toString() 
	{
		return "WHILE " + booleanexpression + " "+ endWhileLabel;
	}

	@Override
	public void accept(StatementNodeVisitor visitor) {
		// TODO Auto-generated method stub
		
	}

}
