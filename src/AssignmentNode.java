import java.util.LinkedList;

public class AssignmentNode extends StatementNode
{
	private VariableNode Variablenode;
	private Node AssignedvalueNode;
	
	/**
	 * constructor
	 * @param Variablenode
	 * @param AssignedvalueNode
	 */
	public AssignmentNode(VariableNode Variablenode,Node AssignedvalueNode)
	{
		this.Variablenode = Variablenode;
		this.AssignedvalueNode = AssignedvalueNode;
	}
	
	/**
	 * read only accesor
	 * @return
	 */
	public VariableNode getVariableNode()
	{
		return Variablenode;
	}
	
	/**
	 * read only accesor
	 * @return
	 */
	public Node getPrintnodes()
	{
		return AssignedvalueNode;
	}
	
	@Override
	public String toString()
	{
		return Variablenode.toString() + "=" + AssignedvalueNode.toString();
	}

	@Override
	public void accept(StatementNodeVisitor visitor) {
		// TODO Auto-generated method stub
		
	}


}
