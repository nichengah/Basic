//import java.util.HashMap;

import java.util.Optional;

public class MathOpNode extends Node
{
	enum mathOperation {PLUS,MINUS,TIMES,DIVIDE}
	
	private Node left;
	private Node right;
	private mathOperation operation;
	private MathOpNode node;
	private boolean hasParentheses;
	
	/**
	 * Constructor 
	 * @param left
	 * @param right
	 * @param operation
	 */
	public MathOpNode(Node left,Node right, mathOperation operation,boolean hasPrantheses)
	{
		this.left = left;
		this.right = right;
		this.operation = operation;
		this.hasParentheses = hasPrantheses;
	}
	
	/**
	 * read only accessor
	 * @return
	 */
	public Node getLeftNode()
	{
		return left;
	}
	
	/**
	 * read only accessor
	 * @return
	 */
	public Node getRightNode()
	{
		return right;
	}
	
	/**
	 * read only accessor
	 * @return
	 */
	public MathOpNode.mathOperation getOP()
	{
		return operation;
	}
	/**
	 * symbolize the token type(PLUS,MINUS,TIMES,DIVIDE) 
	 * @param operation
	 * @return
	 */
	public String operationSymbole(mathOperation operation)
	{
		switch(operation)
		{
		case PLUS:
			return "+";
		case MINUS:
			return "-";
		case DIVIDE:
			return "/";
		case TIMES:
			return "*";
		default:
			return "";
		}
	}
	
	@Override
	public String toString() 
	{
		if(hasParentheses) //if there has a Parentheses 
		{
			return "(" + left+ "" + operationSymbole(operation)+ "" +right + ")" ;
		}
		else 
		{
			return  left.toString() + operationSymbole(operation) +right.toString();
		}
	}
	
	
}
