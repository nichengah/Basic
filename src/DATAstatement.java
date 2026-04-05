import java.util.LinkedList;

public class DATAstatement extends StatementNode
{
	private LinkedList<FloatNode> Floatnodes;
	private LinkedList<IntegerNode> Integernodes;
	private LinkedList<StringNode> STRING;
	
	/**
	 * constructor
	 * @param STRING
	 * @param Integernodes
	 * @param Floatnodes
	 */
	public DATAstatement(LinkedList<StringNode> STRING, LinkedList<IntegerNode> Integernodes, LinkedList<FloatNode> Floatnodes)
	{
		this.Floatnodes = Floatnodes;
		this.Integernodes = Integernodes;
		this.STRING = STRING;
	}
	
	/**
	 * read only accesor
	 * @return
	 */
	public LinkedList<FloatNode> getFloatnodes()
	{
		return Floatnodes;
	}
	
	/**
	 * read only accesor
	 * @return
	 */
	public LinkedList<IntegerNode> getIntegernodes()
	{
		return Integernodes;
	}
	
	
	/**
	 * read only accesor
	 * @return
	 */
	public LinkedList<StringNode> getSTRING()
	{
		return STRING;
	}
	
	@Override
	public String toString() 
	{
		StringBuffer nodes = new StringBuffer();
		for (Node STRINGnode : STRING)
		{
			nodes.append(STRINGnode.toString()).append(" ");
		}
		for (Node integernode : Integernodes)
		{
			nodes.append(integernode.toString()).append(" ");
		}
		for (Node floatnode : Floatnodes)
		{
			nodes.append(floatnode.toString()).append(" ");
		}
		return "DATA" + " " + nodes.toString();
	}

	@Override
	public void accept(StatementNodeVisitor visitor) {
		// TODO Auto-generated method stub
		
	}



}
