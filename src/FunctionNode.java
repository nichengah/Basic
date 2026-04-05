import java.util.LinkedList;

public class FunctionNode extends Node
{
	private String functionName;
	private LinkedList<Node> list; 
	
	/**
	 * constructor
	 * @param functionName
	 * @param list
	 */
	public FunctionNode(String functionName,LinkedList<Node> list)
	{
		this.functionName = functionName;
		this.list = list;
	}
	
	/**
	 *  read-only accessor
	 * @return
	 */
	public String getfunctionName()
	{
		return functionName;
	}
	
	/**
	 *  read-only accessor
	 * @return
	 */
	public LinkedList<Node> getlist()
	{
		return list;
	}
	
	/**
	 *  read-only accessor
	 * @return
	 */
	public Node getvalue(int index)
	{
		if(index < 0 || index >= list.size())
		{
			return null;
		}
		else
		{
			return list.get(index);
		}
		
	}
	
	@Override
	public String toString() 
	{
		StringBuffer nodes = new StringBuffer();
		if(list == null)// the list can be empty
		{
			return "FANCTION " + functionName + "("+")";
		}
		for (int i = 0; i < list.size();i++)
		{
			Node parameter = list.get(i);
			nodes.append(parameter.toString());
			if(i < list.size()-1)
			{
				nodes.append(",");
			}
			
		}
		return "FANCTION " + functionName + "("+ nodes.toString() +")";
	}

}
