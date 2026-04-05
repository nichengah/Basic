
public class IntegerNode extends Node
{
	private int integerNode;
	
	/**
	 * constructor 
	 * @param integerNode
	 */
	public IntegerNode(int integerNode)
	{
		this.integerNode = integerNode;
	}
	
	/**
	 * read-only accessor
	 * @return
	 */
	public int ReadintegerNode()
	{
		return integerNode;
	}
	
	@Override
	public String toString() 
	{
		return  integerNode+"";
	}

}
