import java.util.LinkedList;

public class READstatement extends StatementNode
{
	private LinkedList<VariableNode> Readnodes;
	
	/**
	 * constructor
	 * @param Readnodes
	 */
	public READstatement(LinkedList<VariableNode> Readnodes)
	{
		this.Readnodes = Readnodes;
	}
	
	/**
	 * read only accesor
	 * @return
	 */
	public LinkedList<VariableNode> getReadnodes()
	{
		return Readnodes;
	}
	
	@Override
	public String toString() 
	{
		StringBuffer nodes = new StringBuffer();
		for (Node readnode : Readnodes)
		{
			nodes.append(readnode.toString()).append(" ");
		}
		return "READ" + " " + nodes.toString();
	}

	@Override
	public void accept(StatementNodeVisitor visitor) {
		// TODO Auto-generated method stub
		
	}

}
