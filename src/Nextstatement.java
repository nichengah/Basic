
public class Nextstatement extends StatementNode
{
	private String variable;

	/**
	 * constructor
	 * @param variable
	 */
	public Nextstatement(String variable)
	{
		this.variable = variable;
	}
	
	/**
	 *  read-only accessor
	 * @return
	 */
	public String getvariable()
	{
		return variable;
	}
	
	@Override
	public String toString() 
	{
		
		return "NEXT " + variable;
	}

	@Override
	public void accept(StatementNodeVisitor visitor) {
		// TODO Auto-generated method stub
		
	}

}
