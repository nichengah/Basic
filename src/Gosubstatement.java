
public class Gosubstatement extends StatementNode
{
	private String IDENTIFIER;
	
	/**
	 * constructor
	 * @param IDENTIFIER
	 */
	public Gosubstatement(String IDENTIFIER)
	{
		this.IDENTIFIER = IDENTIFIER;
	}
	
	/**
	 *  read-only accessor
	 * @return
	 */
	public String getIDENTIFIER()
	{
		return IDENTIFIER;
	}
	
	@Override
	public String toString() 
	{
		return "GOSUB " + IDENTIFIER;
	}

	@Override
	public void accept(StatementNodeVisitor visitor) {
		// TODO Auto-generated method stub
		
	}



}
