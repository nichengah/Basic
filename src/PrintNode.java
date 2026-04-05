import java.util.LinkedList;

public class PrintNode extends StatementNode
{
	private LinkedList<Node> Printnodes; 
	
	/**
	 * constructor
	 * @param Printnodes
	 */
	public PrintNode(LinkedList<Node> Printnodes)
	{
		this.Printnodes = Printnodes;
	}
	
	/**
	 * read only accesor
	 * @return
	 */
	public LinkedList<Node> getPrintnodes()
	{
		return Printnodes;
	}
	
	@Override
	public String toString()
	{
		StringBuffer nodes = new StringBuffer();
		for (Node printnode : Printnodes)
		{
			nodes.append(printnode.toString());
		}
		return "PRINT" + " " + nodes.toString();
	}

	@Override
	public void accept(StatementNodeVisitor visitor) {
		// TODO Auto-generated method stub
		
	}
}
