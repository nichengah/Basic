
public class LabeledStatementNode extends StatementNode implements WalkStatementNodes
{
	private String MemberOfLable;
	private StatementNode statementNode;
	
	public LabeledStatementNode(String MemberOfLable,StatementNode statementNode)
	{
		this.MemberOfLable = MemberOfLable;
		this.statementNode = statementNode;
	}
	
	public StatementNode getStatementNode()
	{
		return statementNode;
	}
	
	public String getMemberOfLable()
	{
		return MemberOfLable;
	}
	
	@Override
	public String toString() 
	{
		if(statementNode == null)
		{
			return MemberOfLable + ":" ;
		}
		else
		{
			return MemberOfLable + ":" + statementNode.toString();
		}
		
	}


	@Override
	public void accept(StatementNodeVisitor visitor) 
	{
		visitor.visit(this);
	}
	

}
