import java.util.LinkedList;

public class StatementsNode extends Node 
{
	private LinkedList<Node> Statementsnode; 
	/**
	 * constructor
	 * @param Statementsnode
	 */
	public StatementsNode(LinkedList<Node> Statementsnode)
	{
		this.Statementsnode = Statementsnode;
	}

	@Override
	public String toString()
	{
		StringBuffer nodes = new StringBuffer();
		for (Node Statementsnodes : Statementsnode)
		{
			nodes.append(Statementsnodes.toString());
			nodes.append("\n");
		}
		return nodes.toString();
	}



}
