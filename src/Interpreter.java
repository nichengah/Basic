import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.Scanner;


public class Interpreter 
{
	private Parser parser;
	private LinkedList<Node> dataStatements;
	private TokenManager tokenmanager;
	private boolean testMode;
	private List<String> inputCollection;
	private List<String> outputCollection;
	
	public HashMap<String, Integer> IntegerVariables;// hash maps to keep track of the integer statements
	public HashMap<String, Float > FloatVariables;// hash maps to keep track of the float statements
	public HashMap<String, String> StringVariables;// hash maps to keep track of the string statements
	HashMap<String, String> InterpreterDataType ;// hash maps to keep track of the Label statements
	
	public Interpreter(LinkedList<Token> tokenlist,boolean testMode)
	{
		this.testMode = testMode;
		this.tokenmanager = new TokenManager(tokenlist);
		this.parser = new Parser(tokenlist);
		IntegerVariables = new HashMap<String, Integer>();
		FloatVariables = new HashMap<String, Float>();
		StringVariables = new HashMap<String, String>();
	}
	
	public void setinputCollection(List<String> inputCollection)
	{
		this.inputCollection = inputCollection;
	}
	
	public List<String> getoutputCollection()
	{
		return outputCollection;
	}
	
	/**
	 *  Walk the AST, searching for the DATA statements. 
	 * @return
	 */
	public LinkedList<Node> searchforDataStatements()
	{
		dataStatements = new LinkedList<Node>();
		while (tokenmanager.MoreTokens())
		{
			Node statement = parser.Statement();
			if(statement instanceof DATAstatement)// when encounter the DATA statements
			{
				DATAstatement data = (DATAstatement)statement;
				dataStatements.addAll(data.getSTRING());
				dataStatements.addAll(data.getIntegernodes());
				dataStatements.addAll(data.getFloatnodes());
			}
		}
		return dataStatements;
	}
	
	/**
	 * Create a hash map. Use a visitor pattern to walk the statementsnode searching for labeledstatements. 
	 * @param statements
	 * @return
	 */
	public HashMap<String, LabeledStatementNode> bulidLableMap()
	{
		StatementNode statements;
		LableVisitor lableVisitor = new LableVisitor(); // to visit the statements in the AST tree
		while(tokenmanager.MoreTokens())
		{
			if(tokenmanager.Peek(1).isEmpty())// at the end of the token list
			{
				break;
			}
			statements =  (StatementNode) parser.Statement();
			if(statements instanceof LabeledStatementNode)
			{
				statements.accept(lableVisitor); // collect the label statement into lableVisitor
			}
		}
		
		return lableVisitor.getlableMap();
	}
	
	/**
	 * set the hash map with integer
	 * @param variable
	 * @param value
	 */
	public void setIntergerVariable(String variable, int value)
	{
		IntegerVariables.put(variable, value);
	}
	
	/**
	 * set the hash map with float integer
	 * @param variable
	 * @param value
	 */
	public void setFloatVariable(String variable, float value)
	{
		FloatVariables.put(variable, value);
	}
	
	/**
	 * set the hash map with String integer
	 * @param variable
	 * @param value
	 */
	public void setStringVariable(String variable, String value)
	{
		StringVariables.put(variable, value);
	}
	
	/**
	 * returns a random integer
	 * @return
	 */
	public static int RANDOM()
	{
		Random randomNumber = new Random();
		int RandomNUmber = randomNumber.nextInt(); // to get the random integer
		return RandomNUmber;
	}
	
	/**
	 * returns the leftmost N characters from the string
	 * @param data
	 * @param characters
	 * @return
	 */
	public static String left (String data, int characters)
	{
		if(data.length() >= characters && data.length() != 0 && characters >= 0)
		{
			
			return data.substring(0, characters);
		}
		else
		{
			return null;
		}
		
	}
	
	/**
	 * returns the rightmost N characters from the string
	 * @param data
	 * @param characters
	 * @return
	 */
	public static String right (String data, int characters)
	{
		if(data.length() >= characters && data.length() != 0 && characters >= 0)
		{
			
			return data.substring(data.length() - characters);
		}
		else
		{
			return null;
		}
	}
	
	/**
	 * returns the characters of the string, starting from the 2nd argument and taking the 3rd argument as the count; M
	 * @param data
	 * @param start
	 * @param length
	 * @return
	 */
	public static String mid (String data, int start, int length)
	{
		if(data.length() >= length+start && length>=0&& start >=0)
		{
			int end = start + length;
			return data.substring(start, end);
		}
		else
		{
			return null;
		}
		
	}
	
	/**
	 * converts a Integer number to a string
	 * @param number
	 * @return
	 */
	public static String integerTostring (int number)
	{
		String Number = Integer.toString(number);
		return Number;
	}
	
	/**
	 * converts a float number to a string
	 * @param number
	 * @return
	 */
	public static String floatTostring (float number)
	{
		String Number = Float.toString(number);
		return Number;
		
	}
	
	/**
	 * converts a string to an integer
	 * @param string
	 * @return
	 */
	public static Integer stringTointeger (String string)
	{
		String cleanString = string.replaceAll("\"", "");
		try 
		{
			int Number = Integer.parseInt(cleanString);
			return Number;
		}
		catch(NumberFormatException e)
		{
			System.out.println("NumberFormatException: " + e.getMessage());
			return null;
		}
		
	}
	
	/**
	 * converts a string to a float
	 * @param string
	 * @return
	 */
	public static Float stringTofloat (String string)
	{
		String cleanString = string.replaceAll("\"", "");
		try 
		{
			Float Number = Float.parseFloat(cleanString);
			return Number;
		}
		catch(NumberFormatException e)
		{
			return null;
		}

	}
	
	/**
	 *  evaluate the int node
	 * @param evaluateNode
	 * @return
	 */
	public int evaluateInt(Node evaluateNode)
	{
		if(evaluateNode instanceof VariableNode)// return the value of the variable
		{
			return lookupintVariable(((VariableNode)evaluateNode).getVariableNode());
		}
		else if(evaluateNode instanceof IntegerNode)// return the int number
		{
			return ((IntegerNode) evaluateNode).ReadintegerNode();
		}
		else if(evaluateNode instanceof MathOpNode)// return the value of the expression 
		{
			MathOpNode expression = (MathOpNode) evaluateNode;
			Node leftNode = expression.getLeftNode();
			Node RightNode = expression.getRightNode();
			MathOpNode.mathOperation MathOP = expression.getOP();
			
			int left = evaluateInt(leftNode);// get the value of the left side of the expression
			int right = evaluateInt(RightNode);// get the value of the right side of the expression

			switch(MathOP)
			{
			case PLUS:
				return left+right;
			case MINUS:
				return left-right;
			case DIVIDE:
				return left/right;
			case TIMES:
				return left*right;
			default:
				return 0;
			}
		}
		else
		{
			if(evaluateNode instanceof FunctionNode)
			{
				return evaluateIntFunction((FunctionNode)evaluateNode);//return the value of the function
			}
			else
			{
				return 0;
			}
		}
	}
	
	/**
	 * evaluate the int function(RANDOM() or stringTointeger())
	 * @param evaluateNode
	 * @return
	 */
	public int evaluateIntFunction(FunctionNode evaluateNode)
	{
		String functionName = evaluateNode.getfunctionName(); 
		if(functionName.equals("RANDOM"))
		{
			return RANDOM();
		}
		else if(functionName.equals("stringTointeger"))
		{
			String functionValue = evaluateNode.getvalue(0).toString();
			return stringTointeger(functionValue);
		}
		else
		{
			return 0;
		}
	}
	
	/**
	 * looks up the value of the variable in the IntegerVariables hash map
	 * @param evaluateVariableNode
	 * @return
	 */
	public int lookupintVariable(String evaluateVariableNode)
	{
		if(IntegerVariables.containsKey(evaluateVariableNode))
		{
			return IntegerVariables.get(evaluateVariableNode);
		}
		else
		{
			return 0;
		}
		
	}
	
	/**
	 * looks up the value of the variable in the IntegerVariables hash map
	 * @param evaluateVariableNode
	 * @return
	 */
	public float lookupFloatVariable(String evaluateVariableNode)
	{
		if(FloatVariables.containsKey(evaluateVariableNode))
		{
			return FloatVariables.get(evaluateVariableNode);
		}
		else
		{
			return 0;
		}
		
	}
	
	/**
	 * evaluate the float node
	 * @param evaluateNode
	 * @return
	 */
	public float evaluateFloat(Node evaluateNode)
	{
		if(evaluateNode instanceof VariableNode) // return the value of the variable
		{
			return lookupFloatVariable(((VariableNode)evaluateNode).getVariableNode());
		}
		else if(evaluateNode instanceof FloatNode) // return the float number 
		{
			return ((FloatNode) evaluateNode).ReadfloatNode();
		}
		else if(evaluateNode instanceof MathOpNode) // return the value of the expression 
		{
			MathOpNode expression = (MathOpNode) evaluateNode;
			Node leftNode = expression.getLeftNode();
			Node RightNode = expression.getRightNode();
			MathOpNode.mathOperation MathOP = expression.getOP();
			
			float left = evaluateFloat(leftNode); // get the value of the left side of the expression
			float right = evaluateFloat(RightNode);// get the value of the right side of the expression
			
			switch(MathOP)
			{
			case PLUS:
				return left+right;
			case MINUS:
				return left-right;
			case DIVIDE:
				return left/right;
			case TIMES:
				return left*right;
			default:
				return 0;
			}
		}
		else
		{
			if(evaluateNode instanceof FunctionNode) //return the value of the function 
			{
				return evaluateFloatFunction((FunctionNode)evaluateNode);
			}
			else
			{
				return 0;
			}
		}
		
	}
	
	/**
	 * evaluate the float function(stringTofloat)
	 * @param evaluateNode
	 * @return
	 */
	public float evaluateFloatFunction(FunctionNode evaluateNode)
	{
		String functionName = evaluateNode.getfunctionName(); 
		if(functionName.equals("stringTofloat"))
		{
			String functionValue = evaluateNode.getvalue(0).toString();
			return stringTofloat(functionValue);
		}
		else
		{
			return 0;
		}
	}
	
	public void Interpret(StatementNode statementnode)
	{
		if(statementnode instanceof READstatement)
		{
			if(dataStatements == null)
			{
				dataStatements = searchforDataStatements();		
			}
			READstatement readnode = (READstatement) statementnode;
			LinkedList<VariableNode> Readnodes = readnode.getReadnodes();
			while(!dataStatements.isEmpty() && !Readnodes.isEmpty())
			{
				Node datavalue = dataStatements.removeFirst();
				Node Readvalue = Readnodes.removeFirst();
				
				if(datavalue instanceof IntegerNode)
				{
					int value = Integer.parseInt(datavalue.toString());
					if(Readvalue instanceof VariableNode)
					{
						if(Readvalue.toString().contains("%") || Readvalue.toString().contains("$"))
						{
							throw new RuntimeException("Variable type doesn't match with data value type");
						}
						else
						{
							setIntergerVariable(Readvalue.toString(),value);
						}
					}
					else
					{
						throw new RuntimeException("Variable type doesn't match with data value type");
					}
					
				}
				else if(datavalue instanceof FloatNode)
				{
					float value = Float.parseFloat(datavalue.toString());
					if(Readvalue instanceof VariableNode)
					{
						if(Readvalue.toString().contains("%") )
						{
							setFloatVariable(Readvalue.toString(),value);
						}
						else
						{
							throw new RuntimeException("Variable type doesn't match with data value type");
						}
					}
					else
					{
						throw new RuntimeException("Variable type doesn't match with data value type");
					}
				}
				else if(datavalue instanceof StringNode)
				{
					String value = datavalue.toString();
					if(Readvalue instanceof VariableNode)
					{
						if(Readvalue.toString().contains("$") )
						{
							setStringVariable(Readvalue.toString(),value);
						}
						else
						{
							throw new RuntimeException("Variable type doesn't match with data value type");
						}
					}
					else
					{
						throw new RuntimeException("Variable type doesn't match with data value type");
					}
					
				}
				else
				{
					throw new RuntimeException("Variable type doesn't match with data value type");
				}

			}

		}
		else if(statementnode instanceof AssignmentNode)
		{
			AssignmentNode assignmentnode = (AssignmentNode) statementnode;
			Node left = assignmentnode.getVariableNode();
			Node right = assignmentnode.getPrintnodes();
			if(right instanceof IntegerNode)
			{
				setIntergerVariable(left.toString(),evaluateInt(right));
			}
			else if(right instanceof FloatNode)
			{
				setFloatVariable(left.toString(),evaluateFloat(right));
			}
			else if(right instanceof MathOpNode )
			{
				int value =evaluateInt(right);
				setIntergerVariable(left.toString(),value);
				if(IntegerVariables.get(right.toString()) == null)
				{				
					float floatvalue =evaluateFloat(right);
					setFloatVariable(left.toString(),floatvalue);
					
				}				
				
			}
			else if(right instanceof VariableNode)
			{
				try 
				{
					float value = lookupFloatVariable(right.toString());
					float floatvalue = Float.parseFloat(String.valueOf(value));
					setFloatVariable(left.toString(),floatvalue);
					
				}
				catch(NumberFormatException e)
				{
					int value = lookupintVariable(right.toString());
					setIntergerVariable(left.toString(),value);
				}
				
			}
			else
			{
				setStringVariable(left.toString(),right.toString());
			}
			
		}
		else if(statementnode instanceof INPUTstatement)
		{
			INPUTstatement inputnode = (INPUTstatement) statementnode;
			LinkedList<VariableNode> inputStaments = inputnode.getparameters();
			System.out.print(inputnode.getFirstparameter() +" "); // print the prompt
			Scanner keyboard = new Scanner(System.in);
			if(!testMode)
			{
				while(!inputStaments.isEmpty())
				{
					Node inputvalue = inputStaments.removeFirst();
					System.out.print(inputvalue.toString()); // print the prompt
					String userInput = keyboard.nextLine(); // get the input from the user
					if(inputvalue instanceof VariableNode)
					{
						if(inputvalue.toString().contains("%")) // if input is float
						{
							try 
							{
								float value = Float.parseFloat(userInput.toString());
								setFloatVariable(inputvalue.toString(),value);
							}
							catch(NumberFormatException e)
							{
								System.out.println("NumberFormatException: " + e.getMessage());
							}
							
						}
						else if(inputvalue.toString().contains("$")) // if input is string
						{
							setStringVariable(inputvalue.toString(),userInput);
						}
						else // if input is integer
						{
							try 
							{
								int value = Integer.parseInt(userInput.toString());
								setIntergerVariable(inputvalue.toString(),value);
							}
							catch(NumberFormatException e)
							{
								System.out.println("NumberFormatException: " + e.getMessage());
							}
							
						}
					}
				}
			}
			else // test mode on
			{
				while(!inputStaments.isEmpty())
				{
					Node inputvalue = inputStaments.removeFirst();
					System.out.print(inputvalue.toString()); // print the prompt
					String userInput =inputCollection.remove(0); // get the input from the user
					if(inputvalue instanceof VariableNode)
					{
						if(inputvalue.toString().contains("%")) // if input is float
						{
							try 
							{
								float value = Float.parseFloat(userInput.toString());
								setFloatVariable(inputvalue.toString(),value);
								System.out.print(value +" ");
							}
							catch(NumberFormatException e)
							{
								System.out.println("NumberFormatException: " + e.getMessage());
							}
							
						}
						else if(inputvalue.toString().contains("$")) // if input is string
						{
							setStringVariable(inputvalue.toString(),userInput);
							System.out.print(userInput+" ");
						}
						else // if input is integer
						{
							try 
							{
								int value = Integer.parseInt(userInput.toString());
								setIntergerVariable(inputvalue.toString(),value);
								System.out.print(value+" ");
							}
							catch(NumberFormatException e)
							{
								System.out.println("NumberFormatException: " + e.getMessage());
							}
							
						}
					}
					
				}
			}
			
		}
		else if(statementnode instanceof PrintNode)
		{
			if(!testMode)//  test mode off
			{
				PrintNode printnode = (PrintNode)statementnode;
				LinkedList<Node> printstatements = printnode.getPrintnodes();
				for(Node printvalue : printstatements)
				{
					if(printvalue instanceof MathOpNode)
					{
						 	Node left = ((MathOpNode) printvalue).getLeftNode();
						 	Node right = ((MathOpNode) printvalue).getRightNode();
						 	if(left instanceof IntegerNode || right instanceof IntegerNode)
						 	{
						 		int result = evaluateInt(printvalue);
								System.out.print(result +" ");
						 	}
						 	else // left instanceof FloatNode
						 	{
						 		float result = evaluateFloat(printvalue);
								System.out.print(result +" ");
						 	}
					}
					else if(printvalue instanceof VariableNode)
					{
						int result =evaluateInt(printvalue);
						if( IntegerVariables.get(printvalue.toString()) == null)
						{
							float floatresult = evaluateFloat(printvalue);
							if(FloatVariables.get(printvalue.toString()) == null)
							{
								String stringresult = StringVariables.get(printvalue.toString());
								if(stringresult == null)
								{
									System.out.print(printvalue.toString() +" ");
								}
								else
								{
									System.out.print(stringresult +" ");
								}
							}
							else
							{
								System.out.print(floatresult +" ");
							}
						}
						else
						{
							System.out.print(result +" ");
						}
						
					}
					else
					{
						System.out.print(printvalue.toString()+" ");
					}
				}
				
				System.out.println("\n");
			}
			else // test mode on
			{
				outputCollection = new ArrayList<>();
				PrintNode printnode = (PrintNode)statementnode;
				LinkedList<Node> printstatements = printnode.getPrintnodes();
				StringBuffer output = new StringBuffer();
				for(Node printvalue : printstatements)
				{
					if(printvalue instanceof MathOpNode )
					{
							Node left = ((MathOpNode) printvalue).getLeftNode();
							Node right = ((MathOpNode) printvalue).getRightNode();
						 	if(left instanceof IntegerNode || right instanceof IntegerNode)
						 	{
						 		int result = evaluateInt(printvalue);
						 		output.append(result);
						 	}
						 	else // left instanceof FloatNode
						 	{
						 		float result = evaluateFloat(printvalue);
						 		output.append(result);
								
						 	}
						
					}
					else if(printvalue instanceof VariableNode)
					{
						int result =evaluateInt(printvalue);
						if( IntegerVariables.get(printvalue.toString()) == null)
						{
							float floatresult = evaluateFloat(printvalue);
							if(FloatVariables.get(printvalue.toString()) == null)
							{
								String stringresult = StringVariables.get(printvalue.toString());
								if(stringresult == null)
								{
									output.append(printvalue.toString()).append(" ");
								}
								else
								{
									output.append(stringresult).append(" ");
								}
							}
							else
							{
								output.append(floatresult).append(" ");
							}
						}
						else
						{
							output.append(result).append(" ");
						}
					}	
					else
					{
						output.append(printvalue.toString()).append(" ");
					}
				}
				String outputString = output.toString();
				outputCollection.add(outputString);
			}
			
		}
		
		else
		{
			return;
		}
			
	}
	
}
