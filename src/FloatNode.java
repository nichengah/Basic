
public class FloatNode extends Node
{
	private float floatNode;
	
	/**
	 * constructor
	 * @param floatNode
	 */
	public FloatNode(float floatNode)
	{
		this.floatNode = floatNode;
	}
	/**
	 * read-only accessor
	 * @return
	 */
	public float ReadfloatNode()
	{
		return floatNode;
	}
	
	@Override
	public String toString() 
	{
		return floatNode+"";
	}
	

}
