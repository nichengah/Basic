
public class StringNode extends Node
{

	private String StringLiterals;
	
	public StringNode(String StringLiterals)
	{
		this.StringLiterals =StringLiterals;
	}
	
	public String getStringNode()
	{
		return StringLiterals;
	}
	
	@Override
	public String toString() 
	{
		return '"' + StringLiterals.toString()+ '"';
	}

}
