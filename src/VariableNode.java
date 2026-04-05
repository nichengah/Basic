
public class VariableNode extends Node
{
	private String variableName;
	
	/**
	 * constructor
	 * @param variableName
	 */
	public VariableNode(String variableName)
	{
		this.variableName = variableName;
	}
	
	/**
	 * read only accesor
	 * @return
	 */
	public String getVariableNode()
	{
		return variableName;
	}
	
	@Override
	public String toString()
	{
		return variableName;
	}
}
