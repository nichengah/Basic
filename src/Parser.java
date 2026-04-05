import java.util.LinkedList;
import java.util.Optional;

public class Parser 
{
	private TokenManager tokenmanager;
	private Optional<Token> minusToken;
	private Optional<Token> numberToken;
	private Optional<Token> LPToken;
	private Optional<Token> MultiplyToken;
	private Optional<Token> DivideToken;
	private Optional<Token> PlusToken;
	private Optional<Token> MinusToken;
	private Optional<Token> wordToken;
	private Optional<Token> printToken;
	private Optional<Token> CommaToken;
	private Optional<Token> EQUALSToken;
	private Optional<Token> EndOFLineToken;
	private Optional<Token> StringLiteralToken;
	private Optional<Token> ReadToken;
	private Optional<Token> DataToken;
	private Optional<Token> InputToken;
	private Optional<Token> LableToken;
	private Optional<Token> GosubToken;
	private Optional<Token> ReturnToken;
	private Optional<Token> ForToken;
	private Optional<Token> NextToken;
	private Optional<Token> ToToken;
	private Optional<Token> StepToken;
	private Optional<Token> EndToken;
	private Optional<Token> IFToken;
	private Optional<Token> ThenToken;
	private Optional<Token> GTToken;
	private Optional<Token> LTToken;
	private Optional<Token> NOTEQUALSToken;
	private Optional<Token> LTEToken;
	private Optional<Token> GTEToken;
	private Optional<Token> WhileToken;
	private Optional<Token> AddToken;
	private Optional<Token> SubtractToken;
	private Optional<Token> FunctionToken;
	private boolean hasParentheses = false; // to check if there is a Parentheses
	
	/**
	 * constructor
	 * @param tokenlist
	 */
	public Parser( LinkedList<Token> tokenlist)
	{
		this.tokenmanager = new TokenManager(tokenlist);
	}
	
	/**
	 * it accepts any number of separators (EndOfLine) and returns true if it finds at least one. 
	 * @return
	 */
	public boolean AcceptSeperators()
	{
		boolean foundSperators = false;
		int i = 0;
		while (tokenmanager.MoreTokens()) // the token list is not empty
		{
			if(tokenmanager.Peek(i).get().getTokenType() == Token.TokenType.EndOFLine) // whether the token in the token list is EndOFLine
			{
				foundSperators = true;
				break;
			}
			i++;
		}
		
		return foundSperators;
	}
	
	/**
	 * return the AST node
	 * @return
	 */
	public Node parse()
	{
		return Statements();	
	}
	
	/**
	 * evaluate the expression of symbol("+" , "-")
	 * @return
	 */
	public Node expression()
	{
		Node function = functionInvocation(); // to check whether the expression is a function
		if(function != null)
		{
			return function;
		}
		else
		{
			Node left = term(); // parse the left term of the expression
			if(tokenmanager.MoreTokens()) // the token list is not empty
			{
				PlusToken = tokenmanager.MatchAndRemove(Token.TokenType.PLUS); // match and remove the PLUS token if it exist
				MinusToken = tokenmanager.MatchAndRemove(Token.TokenType.MINUS);// match and remove the MINUS token if it exist
				while(tokenmanager.MoreTokens()&&(PlusToken.isPresent()||MinusToken.isPresent()||AddToken.isPresent()||SubtractToken.isPresent())) // the token list is not empty and plus token or minus token is present
				{
					if(PlusToken.isPresent())// plus token is present
					{
						MathOpNode.mathOperation operator = MathOpNode.mathOperation.PLUS;
						Node right = term(); // parse the right term of the expression
						left =  new MathOpNode(left,right,operator.PLUS,hasParentheses); // create a MathOpNode for plus
						if(tokenmanager.MoreTokens()) // if there is more "+"or "-" in the token list
						{
							PlusToken = tokenmanager.MatchAndRemove(Token.TokenType.PLUS);
							MinusToken = tokenmanager.MatchAndRemove(Token.TokenType.MINUS);
						}		
						
					}
					else // minus token is present
					{
						MathOpNode.mathOperation operator = MathOpNode.mathOperation.MINUS;
						Node right = term();// parse the right term of the expression
						left =  new MathOpNode(left,right,operator.MINUS,hasParentheses); // create a MathOpNode for minus
						if(tokenmanager.MoreTokens()) // if there is more "+"or "-" in the token list
						{
							MinusToken = tokenmanager.MatchAndRemove(Token.TokenType.MINUS);
							PlusToken = tokenmanager.MatchAndRemove(Token.TokenType.PLUS);
						}
					}
				}
				return left;	
			}
			else
			{
				return left;
			}
		}
		
	}
	/**
	 * evaluate the expression of symbol("/" , "*")
	 * @return
	 */
	public Node term()
	{
		Node left = factor(); // parse the left term of the expression
		if(tokenmanager.MoreTokens())// the token list is not empty
		{
			MultiplyToken = tokenmanager.MatchAndRemove(Token.TokenType.TIMES);// match and remove the TIMES token if it exist
			DivideToken = tokenmanager.MatchAndRemove(Token.TokenType.DIVIDE);// match and remove the DIVIDE token if it exist
			while(tokenmanager.MoreTokens()&&(MultiplyToken.isPresent()||DivideToken.isPresent()))// the token list is not empty and TIMES token or DIVIDE token is present
			{
				if(MultiplyToken.isPresent())// times token is present
				{
					MathOpNode.mathOperation operator = MathOpNode.mathOperation.TIMES;
					Node right = factor();// parse the right factor of the term
					left =  new MathOpNode(left,right,operator.TIMES,hasParentheses);// create a MathOpNode for times
					if(tokenmanager.MoreTokens())// if there is more "*"or "/" in the token list
					{
						MultiplyToken = tokenmanager.MatchAndRemove(Token.TokenType.TIMES);
						DivideToken = tokenmanager.MatchAndRemove(Token.TokenType.DIVIDE);
					}
				}
				else // divide token is present
				{
					MathOpNode.mathOperation operator = MathOpNode.mathOperation.DIVIDE;
					Node right = factor();// parse the right factor of the term
					left =  new MathOpNode(left,right,operator.DIVIDE,hasParentheses);// create a MathOpNode for divide
					if(tokenmanager.MoreTokens())// if there is more "*"or "/" in the token list
					{
						DivideToken = tokenmanager.MatchAndRemove(Token.TokenType.DIVIDE);
						MultiplyToken = tokenmanager.MatchAndRemove(Token.TokenType.TIMES);
					}
				}
			}
			return left;	
		}
		else
		{
			return left;
		}
			
	}
	
	/**
	 * evaluate the factor(negative number, number, "()")
	 * @return
	 */
	public Node factor()
	{
		if(tokenmanager.MoreTokens())// the token list is not empty
		{
			minusToken = tokenmanager.MatchAndRemove(Token.TokenType.MINUS);// match and remove the MINUS token if it exist
			if(minusToken.isPresent()) // to check whether the number is negative 
			{
				numberToken = tokenmanager.MatchAndRemove(Token.TokenType.NUMBER);
				if(numberToken.isPresent())
				{
					String negetivevalue = numberToken.get().getvalue();
					if(negetivevalue.contains(".")) // if the number contain ".", the number is float
					{		
						float floatvalue = Float.parseFloat(negetivevalue);				
						return new FloatNode(-floatvalue);
					}
					else // if the number doesn't contain ".", the number is integer
					{
						int intvalue = Integer.parseInt(negetivevalue);
						return new IntegerNode(-intvalue);
					}
					
				}
			}
			
		}
		if(tokenmanager.MoreTokens())// the token list is not empty
		{
			numberToken = tokenmanager.MatchAndRemove(Token.TokenType.NUMBER); // match and remove the MINUS token if it exist
			if(numberToken.isPresent())
			{
				String value = numberToken.get().getvalue();
				if(value.contains(".")) // if the number contain ".", the number is float
				{
					float floatvalue = Float.parseFloat(value);
					return new FloatNode(floatvalue);
				}
				else // if the number doesn't contain ".", the number is integer
				{
					int intvalue = Integer.parseInt(value);
					return new IntegerNode(intvalue);
				}
			}
			
		}
		if(tokenmanager.MoreTokens()) // to check whether has Parentheses
		{
			LPToken = tokenmanager.MatchAndRemove(Token.TokenType.LPAREN);// match and remove the LPAREN token if it exist
			if(LPToken.isPresent())
			{
				hasParentheses = true; 
				Node expressionNode = expression(); // parse the expression contained within parentheses 
				tokenmanager.MatchAndRemove(Token.TokenType.RPAREN); // match and remove the RPAREN token if it exist
				hasParentheses = false;
				
				return expressionNode;
			}
			
		}
		
		if(tokenmanager.MoreTokens())// the token list is not empty
		{
			wordToken = tokenmanager.MatchAndRemove(Token.TokenType.WORD);// match and remove the Word token if it exist
			if(wordToken.isPresent())
			{
					String Wordvalue = wordToken.get().getvalue();
					return new VariableNode(Wordvalue);
			}
		}
		
		if(tokenmanager.MoreTokens())// the token list is not empty
		{
			StringLiteralToken = tokenmanager.MatchAndRemove(Token.TokenType.STRINGLITERAL);// match and remove the Word token if it exist
			if(StringLiteralToken.isPresent())
			{
					String StringLiteralvalue = StringLiteralToken.get().getvalue();
					return new StringNode(StringLiteralvalue);
			}
		}
		if(tokenmanager.MoreTokens())// the token list is not empty
		{
			FunctionToken = tokenmanager.MatchAndRemove(Token.TokenType.Function);// match and remove the Word token if it exist
			if(FunctionToken.isPresent())
			{
				Node functionname = factor();
				LinkedList<Node> ParameterList = parameterList(); 
				return new FunctionNode(functionname.toString(),ParameterList);
				
			}
		}
		if(tokenmanager.MoreTokens()&& AcceptSeperators())// the token list is not empty and is at the end of the line
		{
			EndOFLineToken = tokenmanager.MatchAndRemove(Token.TokenType.EndOFLine);// match and remove the EndOFLine token if it exist
			if(StringLiteralToken.isPresent()) 
			{
				String EndOFLinevalue = EndOFLineToken.get().toString();
				return new VariableNode(EndOFLinevalue);	
			}
			else
			{
				return null;
			}
		}
		
		return null;	
	}
	
	/**
	 * parses and accept any number of statements then return a list of Statements
	 * @return
	 */
	public StatementsNode Statements() 
	{
		LinkedList<Node> StatementNode = new LinkedList<Node>();
		Node  statement = Statement();
		while(statement != null)
		{
			StatementNode.add(statement);
			if (tokenmanager.MoreTokens())
			{
				statement = Statement(); // if there is more tokens, parse the next statement
			}
			else
			{
				break;
			}
		}
		
		return new StatementsNode(StatementNode);
	}
	
	/**
	 * parses and return the print statement or assignment statement
	 * @return
	 */
	public Node Statement() 
	{
		if((tokenmanager.MoreTokens()))
		{
			LableToken = tokenmanager.MatchAndRemove(Token.TokenType.LABEL);			
			if(LableToken.isPresent())
			{
				return lableStatement();
			}
			else
			{
				InputToken = tokenmanager.MatchAndRemove(Token.TokenType.Input);
				printToken = tokenmanager.MatchAndRemove(Token.TokenType.PRINT);
				ReadToken = tokenmanager.MatchAndRemove(Token.TokenType.Read);
				DataToken = tokenmanager.MatchAndRemove(Token.TokenType.Data);
				GosubToken = tokenmanager.MatchAndRemove(Token.TokenType.Gosub);
				ReturnToken = tokenmanager.MatchAndRemove(Token.TokenType.Return);
				ForToken = tokenmanager.MatchAndRemove(Token.TokenType.For);
				NextToken = tokenmanager.MatchAndRemove(Token.TokenType.Next);
				EndToken = tokenmanager.MatchAndRemove(Token.TokenType.End);
				IFToken = tokenmanager.MatchAndRemove(Token.TokenType.If);
				WhileToken = tokenmanager.MatchAndRemove(Token.TokenType.While);
				EndOFLineToken = tokenmanager.MatchAndRemove(Token.TokenType.EndOFLine);
				if( printToken.isPresent()) // the statement is print statement
				{
					return PrintStatement(); 
				}
				else if(ReadToken.isPresent()) // the statement is read statement
				{
					return readStatement();
				}
				else if(DataToken.isPresent())// the statement is data statement
				{
					return dataStatement();
				}
				else if(InputToken.isPresent())	// the statement is input statement
				{
					return inputStatement();
				}
				else if(GosubToken.isPresent()) // the statement is gosub statement
				{
					return GosubStatement();
				}
				else if(ReturnToken.isPresent()) // the statement is return statement
				{
					return ReturnStatement();
				}
				else if(ForToken.isPresent()) // the statement is for statement
				{
					return ForStatement();
				}
				else if(NextToken.isPresent()) // the statement is next statement
				{
					return NextStatement();
				}
				else if(EndToken.isPresent()) // the statement is end statement
				{
					return EndStatement();
				}
				else if(IFToken.isPresent()) // the statement is if statement
				{
					return IFStatement();
				}
				else if(WhileToken.isPresent()) // the statement is while statement
				{
					return WhileStatement();
				}
				else if(EndOFLineToken.isPresent())
				{
					tokenmanager.ChangeLinePosition(); // change to a new line
					return Statement();
				}
				else // the statement is assignment statement
				{
					Node variablenode = expression();
					if(variablenode instanceof VariableNode) // to check the node is the instance of the VariableNode
					{
						if(variablenode.toString().equals(Token.TokenType.EndOFLine.toString()+"\n")) //  to check if it is at the end of the line
						{
							tokenmanager.ChangeLinePosition(); // change to a new line
							return Statement();
						}
						
						VariableNode variableNode = (VariableNode) variablenode;
						return Assignment(variableNode,null);
					}
					else if (variablenode instanceof FunctionNode) // to check the node is the instance of the FunctionNode
					{
						if(variablenode.toString().equals(Token.TokenType.EndOFLine.toString()+"\n")) //  to check if it is at the end of the line
						{
							tokenmanager.ChangeLinePosition(); // change to a new line
							return Statement();
						}
						
						return variablenode;
					}
					else 
					{
						return null;
					}
				}
			}
		}
		else
		{
			return null;
		}
		
		
	}
	
	/**
	 * return the print statement 
	 * @return
	 */
	public PrintNode PrintStatement()
	{
		LinkedList<Node> StatementNode = PrintList();
		if(StatementNode.isEmpty())
		{
			return null;
		}
		else 
		{
			return new PrintNode(StatementNode);
		}
		
	}
	
	/**
	 * accepts a print list, which contains comma to separated list of expressions
	 * @return
	 */
	public LinkedList<Node> PrintList ()
	{
		LinkedList<Node> Printlist = new LinkedList<Node>();
		if(tokenmanager.MoreTokens())
		{
			Node NormalExpressionStatement= expression(); // normal statement like a+b
			AssignmentNode assignmentStatement; //assignmentStatement like x = 1 
			if(NormalExpressionStatement instanceof MathOpNode )// to check the node is the instance of the MathOpNode
			{
				Printlist.add(NormalExpressionStatement);
			}
			else if(NormalExpressionStatement instanceof FloatNode)//to check the node is the instance of the FloatNode
			{
				Printlist.add(NormalExpressionStatement);
			}
			else if(NormalExpressionStatement instanceof IntegerNode) //to check the node is the instance of the IntegerNode
			{
				Printlist.add(NormalExpressionStatement);
			}
			else if (NormalExpressionStatement instanceof StringNode ) //to check the node is the instance of the StringNode
			{
				Printlist.add(NormalExpressionStatement);
			}
			else 
			{
				assignmentStatement = Assignment((VariableNode)NormalExpressionStatement,null);
				if(assignmentStatement != null)// to check if the statement is assignmentStatement
				{
					Printlist.add(assignmentStatement);
				}
				else // or the node is the instance of the VariableNode 
				{
					Printlist.add(NormalExpressionStatement);
				}
			}
			if(tokenmanager.MoreTokens())
			{
				CommaToken = tokenmanager.MatchAndRemove(Token.TokenType.COMMA);
				while(tokenmanager.MoreTokens() && CommaToken.isPresent())
				{
					Printlist.add(new VariableNode(","));
					NormalExpressionStatement= expression();
					if(NormalExpressionStatement instanceof MathOpNode ) //to check the node is the instance of the MathOpNode
					{
						Printlist.add(NormalExpressionStatement);
					}
					else if(NormalExpressionStatement instanceof FloatNode)//to check the node is the instance of the FloatNode
					{
						Printlist.add(NormalExpressionStatement);
					}
					else if(NormalExpressionStatement instanceof IntegerNode)//to check the node is the instance of the IntegerNode
					{
						Printlist.add(NormalExpressionStatement);
					}
					else if (NormalExpressionStatement instanceof StringNode )//to check the node is the instance of the StringNode
					{
						Printlist.add(NormalExpressionStatement);
					}
					else
					{
						assignmentStatement = Assignment((VariableNode)NormalExpressionStatement,null);
						if(assignmentStatement != null)// to check if the statement is assignmentStatement
						{
							Printlist.add(assignmentStatement);
						}
						else // or the node is the instance of the VariableNode 
						{
							Printlist.add(NormalExpressionStatement);
						}
					}
					if(tokenmanager.MoreTokens())// to check if there is still comma in the token list
					{
						CommaToken = tokenmanager.MatchAndRemove(Token.TokenType.COMMA);
					}
				}
			}
		}
		return Printlist;
		
	}
	
	/**
	 * accepts an assignment and returns an AssignmentNode or returns NULL
	 * @param Variablenode
	 * @param AssignedvalueNode
	 * @return
	 */
	public AssignmentNode Assignment(VariableNode Variablenode,Node AssignedvalueNode)
	{
		if(tokenmanager.MoreTokens())
		{
			EQUALSToken = tokenmanager.MatchAndRemove(Token.TokenType.EQUALS);
			if(EQUALSToken.isPresent())
			{
				AssignedvalueNode = expression(); // to get the assigned statement
				return new AssignmentNode(Variablenode,AssignedvalueNode);
			}
			else
			{
				return null;
			}
		}
		else
		{
			return null;
		}
		
	}
	
	/**
	 * parses the READ statement, which takes a list of variables
	 * @return
	 */
	public READstatement readStatement()
	{
		LinkedList<VariableNode> readNode = ReadList();
		if(readNode.isEmpty())
		{
			return null;
		}
		else 
		{
			return new READstatement(readNode);
		}
		
	}
	
	/**
	 * parses the list of variables in the READ statement
	 * @return
	 */
	public LinkedList<VariableNode> ReadList()
	{
		LinkedList<VariableNode> variableslist = new LinkedList<VariableNode>();
		Node Variablenode = factor();
		while(Variablenode instanceof VariableNode) //to check the node is the instance of the VariableNode
		{
			if(Variablenode.toString().compareTo(Token.TokenType.EndOFLine.toString()) == 1) //  to check if it is at the end of the line
			{
				tokenmanager.ChangeLinePosition(); // change to a new line
				break;
			}
			variableslist.add((VariableNode) Variablenode);
			if(tokenmanager.MoreTokens())
			{
				CommaToken = tokenmanager.MatchAndRemove(Token.TokenType.COMMA);
				if(CommaToken.isPresent())
				{
					Variablenode = factor();
				}
				else
				{
					Variablenode = factor();
				}
			}	
			else
			{
				break;
			}
		}
		
		return variableslist;
	}
	
	/**
	 * parses the READ statement, which takes a list of  STRING, IntegerNode and FloatNode
	 * @return
	 */
	public DATAstatement dataStatement()
	{
		LinkedList<StringNode> STRING = StringList();
		LinkedList<IntegerNode> Integernodes = IntegerList();
		LinkedList<FloatNode> Floatnodes = FloatList();
		if(Floatnodes.isEmpty()&&Integernodes.isEmpty()&&STRING.isEmpty())
		{
			return null;
		}
		else 
		{
			return new DATAstatement(STRING,Integernodes,Floatnodes);
		}
		
	}
	/**
	 * parses the list of STRING in the DATA statement
	 * @return
	 */
	public LinkedList<StringNode> StringList()
	{
		LinkedList<StringNode> stringlist = new LinkedList<StringNode>();
		Node stringnode = factor();
		while(stringnode instanceof StringNode) //to check the node is the instance of the VariableNode
		{
			if(stringnode.toString().equals(Token.TokenType.EndOFLine.toString())) //  to check if it is at the end of the line
			{
				tokenmanager.ChangeLinePosition(); // change to a new line
				break;
			}
			stringlist.add((StringNode) stringnode);
			if(tokenmanager.MoreTokens())
			{
				Optional<Token> nextNode = tokenmanager.Peek(0);// to check whether the next token is string node
				if(nextNode.toString().contains(Token.TokenType.COMMA.toString()))
				{
					CommaToken = tokenmanager.MatchAndRemove(Token.TokenType.COMMA);
					Optional<Token> NextNode = tokenmanager.Peek(0);// to check whether the next token is string node
					if(NextNode.toString().contains(Token.TokenType.STRINGLITERAL.toString()))
					{
						stringnode = factor();
					}
					else
					{
						break;
					}
					
				}
				else if(nextNode.toString().contains(Token.TokenType.STRINGLITERAL.toString()))
				{
					stringnode = factor();
				}
				else
				{
					break;
				}
			}
			else
			{
				break;
			}
		}
		
		return stringlist;
	}
	
	/**
	 * parses the list of IntegerNode in the DATA statement
	 * @return
	 */
	public LinkedList<IntegerNode> IntegerList()
	{
		LinkedList<IntegerNode> intlist = new LinkedList<IntegerNode>();
		Node intnode = factor();
		while(intnode instanceof IntegerNode) //to check the node is the instance of the IntegerNode
		{
			if(intnode.toString().equals(Token.TokenType.EndOFLine.toString())) //  to check if it is at the end of the line
			{
				tokenmanager.ChangeLinePosition(); // change to a new line
				break;
			}
			intlist.add((IntegerNode) intnode);
			if(tokenmanager.MoreTokens())
			{
				Optional<Token> nextNode = tokenmanager.Peek(0); // to check whether the next token is integer node
				if(nextNode.toString().contains(Token.TokenType.COMMA.toString()))
				{
					CommaToken = tokenmanager.MatchAndRemove(Token.TokenType.COMMA);
					Optional<Token> NextNode = tokenmanager.Peek(0);
					if(NextNode.toString().contains(Token.TokenType.NUMBER.toString()))
					{
						if(NextNode.toString().contains("."))// to check the number token is float node or integer node
						{
							break;
						}
						else
						{
							intnode = factor();
						}
					}
					else
					{
						break;
					}
					
				}
				else if(nextNode.toString().contains("."))// to check the number token is float node or integer node
				{
					break;
				}
				else
				{
					intnode = factor();
				}
			}
			else
			{
				break;
			}

		}
		
		return intlist;
	}
	
	/**
	 * parses the list of FloatNode in the DATA statement
	 * @return
	 */
	public LinkedList<FloatNode> FloatList()
	{
		LinkedList<FloatNode> floatlist = new LinkedList<FloatNode>();
		Node floatenode = factor();
		while(floatenode instanceof FloatNode ) //to check the node is the instance of the FloatNode
		{
			if(floatenode.toString().equals(Token.TokenType.EndOFLine.toString())) //  to check if it is at the end of the line
			{
				tokenmanager.ChangeLinePosition(); // change to a new line
				break;
			}
			floatlist.add((FloatNode) floatenode);
			if(tokenmanager.MoreTokens())
			{
				Optional<Token> nextNode = tokenmanager.Peek(0); // to check whether the next token is integer node
				if(nextNode.toString().contains(Token.TokenType.COMMA.toString()))
				{
					CommaToken = tokenmanager.MatchAndRemove(Token.TokenType.COMMA);
					Optional<Token> NextNode = tokenmanager.Peek(0);
					if(NextNode.toString().contains(Token.TokenType.NUMBER.toString())&& NextNode.toString().contains("."))
					{
						floatenode = factor();
					}
					else
					{
						break;
					}
				}
				else if (nextNode.toString().contains(Token.TokenType.NUMBER.toString()) && nextNode.toString().contains(".")) // to check if the number token is float node 
				{
					floatenode = factor();
				}
				else
				{
					break;
				}
			}
			else
			{
				break;
			}

		}
		return floatlist;
	}
	
	/**
	 * parses the INPUT statement, which have a list of parameters, all variables and the first "parameter" to INPUT is a constant string or a variable
	 * @return
	 */
	public INPUTstatement inputStatement()
	{
		Node firstParameter = factor();
		CommaToken = tokenmanager.MatchAndRemove(Token.TokenType.COMMA);
		LinkedList<VariableNode> inputNode = ReadList();
		if(inputNode.isEmpty())
		{
			return null;
		}
		else 
		{
			return new INPUTstatement(firstParameter.toString(),inputNode);
		}
		
	}
	
	/**
	 * parse the label node
	 * @return
	 */
	public LabeledStatementNode lableStatement()
	{
		if(LableToken.isPresent())
		{
			String Lable = LableToken.get().getvalue();
			Node statementnode = Statement(); // get the single statement that is labeled
			return new LabeledStatementNode(Lable,(StatementNode) statementnode);	
		}
		else
		{
			return null;
		}	
	}
	
	/**
	 * parse the gosub statement
	 * @return
	 */
	public Gosubstatement GosubStatement()
	{
		Node IDENTIFIER;
		IDENTIFIER = factor();
		if(IDENTIFIER != null)
		{
			return new Gosubstatement(IDENTIFIER.toString());
		}
		else
		{
			return null;
		}
		
	}
	
	/**
	 * parse the return statement
	 * @return
	 */
	public Retrunstatement ReturnStatement()
	{
		return new Retrunstatement();		
	}
	
	/**
	 * parse the for statement
	 * @return
	 */
	public Forstatement ForStatement()
	{
		Node statement = Statement();
		ToToken = tokenmanager.MatchAndRemove(Token.TokenType.To);
		if(ToToken.isPresent())
		{
			Node limit = factor();
			if(limit instanceof IntegerNode)
			{
				if(tokenmanager.MoreTokens())
				{
					StepToken = tokenmanager.MatchAndRemove(Token.TokenType.Step);
					if(StepToken.isPresent())
					{
						Node increment = factor();
						return new Forstatement(statement.toString(),limit.toString(),increment.toString());
					}
					else //Without a step, the increment should be set to 1
					{
						return new Forstatement(statement.toString(),limit.toString(),"1");
					}
				}
				else //Without a step, the increment should be set to 1
				{
					return new Forstatement(statement.toString(),limit.toString(),"1");
				}
				
			}
			else 
			{
				return null;
			}
				
		}
		else 
		{
			return null;
		}
		
	}
	
	/**
	 * parse next statement
	 * @return
	 */
	public Nextstatement NextStatement()
	{
		Node variable = factor();
		if(variable instanceof VariableNode)
		{
			return new Nextstatement(variable.toString());
		}
		else
		{
			return null;
		}
	}
	
	/**
	 *  parse end statement
	 * @return
	 */
	public Endstatement EndStatement()
	{
		return new Endstatement();
	}
	
	/**
	 * parse if statement
	 * @return
	 */
	public IFstatement IFStatement()
	{
		Node booleanexpression = Booleanexpression();
		if(booleanexpression != null)
		{
			ThenToken = tokenmanager.MatchAndRemove(Token.TokenType.Then);
			if(ThenToken.isPresent())
			{
				Node iflable = factor();
				if(iflable != null)
				{
					return new IFstatement(booleanexpression.toString(),iflable.toString());	
				}
				else
				{
					return null;
				}
			}
			else
			{
				return null;
			}
			
		}
		else
		{
			return null;
		}
	}
	
	/**
	 * parse Boolean Expression  and keep the pattern : Expression operator Expression
	 * @return
	 */
	public BooleanExpression Booleanexpression()
	{
		Node leftExpression = expression();
		GTToken = tokenmanager.MatchAndRemove(Token.TokenType.GT);
		LTToken = tokenmanager.MatchAndRemove(Token.TokenType.LT);
		NOTEQUALSToken = tokenmanager.MatchAndRemove(Token.TokenType.NOTEQUALS);
		LTEToken = tokenmanager.MatchAndRemove(Token.TokenType.LTE);
		GTEToken = tokenmanager.MatchAndRemove(Token.TokenType.GTE);
		EQUALSToken = tokenmanager.MatchAndRemove(Token.TokenType.EQUALS);
		if(EQUALSToken.isPresent()||GTEToken.isPresent()||LTEToken.isPresent()||NOTEQUALSToken.isPresent()||LTToken.isPresent()||GTToken.isPresent())
		{
			if(EQUALSToken.isPresent())
			{
				Node rightExpression = expression();
				return new BooleanExpression(leftExpression,rightExpression,EQUALSToken.get().getvalue());
			}
			else if(GTEToken.isPresent())
			{
				Node rightExpression = expression();
				return new BooleanExpression(leftExpression,rightExpression,GTEToken.get().getvalue());
			}
			else if(LTEToken.isPresent())
			{
				Node rightExpression = expression();
				return new BooleanExpression(leftExpression,rightExpression,LTEToken.get().getvalue());
			}
			else if(NOTEQUALSToken.isPresent())
			{
				Node rightExpression = expression();
				return new BooleanExpression(leftExpression,rightExpression,NOTEQUALSToken.get().getvalue());
			}
			else if(LTToken.isPresent())
			{
				Node rightExpression = expression();
				return new BooleanExpression(leftExpression,rightExpression,LTToken.get().getvalue());
			}
			else
			{
				Node rightExpression = expression();
				return new BooleanExpression(leftExpression,rightExpression,GTToken.get().getvalue());
			}
		}
		else
		{
			return null;
		}
	}
	
	/**
	 * parse while statement
	 * @return
	 */
	public Whilestatement WhileStatement()
	{
		Node booleanexpression = Booleanexpression();
		if(booleanexpression != null)
		{
			Node endWhileLabel = factor();
			if(endWhileLabel != null)
			{
				return new 	Whilestatement(booleanexpression.toString(),endWhileLabel.toString());
			}
			else
			{
				return null;
			}					
		}
		else
		{
			return null;
		}
	}
	
	/**
	 * parse the function node
	 * @return
	 */
	public FunctionNode functionInvocation ()
	{
		if(tokenmanager.MoreTokens())
		{
			FunctionToken = tokenmanager.MatchAndRemove(Token.TokenType.Function);// match and remove the Function token if it exist
			AddToken =  tokenmanager.MatchAndRemove(Token.TokenType.ADD);// match and remove the Add token if it exist
			SubtractToken = tokenmanager.MatchAndRemove(Token.TokenType.SUBTRACT);// match and remove the SUBTRACT token if it exist
			if(AddToken.isPresent()&&FunctionToken.isPresent())
			{
				LinkedList<Node> ParameterList = parameterList();
				return new FunctionNode("ADD",ParameterList);
			}
			else if(SubtractToken.isPresent()&&FunctionToken.isPresent())
			{
				LinkedList<Node> ParameterList = parameterList(); 
				return new FunctionNode("SUBTRACT",ParameterList);
			}
			else if(FunctionToken.isPresent())
			{
				Node functionname = factor();
				LinkedList<Node> ParameterList = parameterList(); 
				return new FunctionNode(functionname.toString(),ParameterList);
			}
			else
			{
				return null;
			}
		}
		else
		{
			return null;
		}
	}
	
	/**
	 *  parse the A parameterList and parameterList is empty OR a list (1 or more) of EXPRESSION or STRING
	 * @return
	 */
	public LinkedList<Node> parameterList()
	{
		LinkedList<Node> ParameterList = new LinkedList<Node>();
		Node Parameternode = expression();
		if(Parameternode == null)
		{
			return null;
		}
		while(Parameternode != null)
		{
			if(Parameternode.toString().equals(Token.TokenType.EndOFLine.toString()+"\n")) //  to check if it is at the end of the line
			{
				tokenmanager.ChangeLinePosition(); // change to a new line
				break;
			}
			ParameterList.add(Parameternode);
			Optional<Token> nextNode = tokenmanager.Peek(0); // to check whether the next token can be Parameter node
			if (nextNode.toString().contains(Token.TokenType.NUMBER.toString())||nextNode.toString().contains(Token.TokenType.WORD.toString())||nextNode.toString().contains(Token.TokenType.STRINGLITERAL.toString())) 
			{
				Parameternode = expression();
			}
			else
			{
				break;
			}
		}
		return ParameterList;
	}
}
