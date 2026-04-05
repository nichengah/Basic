
public class BooleanExpression extends Node
{
	private Node left; 
	private Node right; 
	private String operation;
	
	/**
	 * constructor
	 * @param left
	 * @param right
	 * @param operation
	 */
	public BooleanExpression(Node left,  Node right, String operation)
	{
		this.operation = operation;
		this.left = left;
		this.right = right;
	}
	
	public Node getleft()
	{
		return left;
	}
	
	public Node getright()
	{
		return right;
	}
	
	public String getoperation()
	{
		return operation;
	}
	
	@Override
	public String toString() 
	{
		return "Booleanexpression("+left.toString() + operation +right.toString()+")";
	}

}
