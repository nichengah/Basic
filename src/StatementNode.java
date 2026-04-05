interface WalkStatementNodes
{
    void accept(StatementNodeVisitor visitor);
}
public abstract class StatementNode extends Node implements WalkStatementNodes
{	
	public abstract String toString();

}
