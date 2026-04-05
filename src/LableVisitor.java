import java.util.HashMap;

interface StatementNodeVisitor
{
	void visit( LabeledStatementNode visitor);
}

public class LableVisitor implements StatementNodeVisitor
{
	HashMap<String, LabeledStatementNode> Labeles;// hash maps to keep track of the Label statements
	
	/**
	 * constructor
	 */
	public LableVisitor()
	{
		this.Labeles = new HashMap<>();
	}
	
	/**
	 * get the hash map
	 * @return
	 */
	public HashMap<String, LabeledStatementNode> getlableMap()
	{
		return Labeles;
	}
	
	/**
	 * add the LabeledStatementNode to the hash map
	 */
	@Override
	public void visit(LabeledStatementNode visitor) 
	{
		Labeles.put(visitor.getMemberOfLable(), visitor);		
	}


}
