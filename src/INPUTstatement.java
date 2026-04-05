import java.util.LinkedList;

public class INPUTstatement extends StatementNode
{
	private String Firstparameter;
	private LinkedList<VariableNode> parameters;
	
	/**
	 * constructor
	 * @param Firstparameter
	 * @param parameters
	 */
	public INPUTstatement(String Firstparameter,LinkedList<VariableNode> parameters)
	{
		this.Firstparameter = Firstparameter;
		this.parameters = parameters;
	}
	
	public String getFirstparameter()
	{
		return Firstparameter;
	}
	
	public LinkedList<VariableNode> getparameters()
	{
		return parameters;
	}
	@Override
	public String toString()
	{
		StringBuffer nodes = new StringBuffer();
		nodes.append(Firstparameter).append(',');
		for (int i = 0; i < parameters.size();i++)
		{
			Node parameter = parameters.get(i);
			nodes.append(parameter.toString());
			if(i < parameters.size()-1)
			{
				nodes.append(",");
			}
			
		}
		return "INPUT" + " " + nodes.toString();
	}

	@Override
	public void accept(StatementNodeVisitor visitor) {
		// TODO Auto-generated method stub
		
	}



}
