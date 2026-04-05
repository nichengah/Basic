import java.io.IOException;
import java.util.LinkedList;
import java.util.HashMap;


public class Lexer 
{
	private String filename;
	private int characterposition;
	private int linenumber;	
	private CodeHandler data;	
	private int countmove = 0; // to count the move of character position 
	HashMap<String, Token.TokenType> knownWords; // hash maps to keep track of the known “words”
	HashMap<String, Token.TokenType> twocharactersymbol; //hash maps to keep track of the symbol with two character
	HashMap<String, Token.TokenType> onecharactersymbol; //hash maps to keep track of the symbol with one character
	HashMap<String, Token.TokenType> functioncharactersymbol;//hash maps to keep track of the symbol with function
	
	/**
	 * constructor
	 * @param filename
	 * @throws IOException
	 */
	public Lexer(String filename) throws IOException
	{
		this.filename = filename;
		this.data = new CodeHandler(this.filename);
		this.characterposition = 0;
		this.linenumber = 0;
		this.knownWords = new HashMap<>();
		this.onecharactersymbol = new HashMap<>();
		this.twocharactersymbol = new HashMap<>();
		this.functioncharactersymbol = new HashMap<>();
	}
	
	/**
	 * initialize the hash map containing the symbol with one character
	 */
	public void initializeONEcharactersymbolhashmap() 
	{
		onecharactersymbol.put("=", Token.TokenType.EQUALS);
		onecharactersymbol.put("<", Token.TokenType.LT);
		onecharactersymbol.put(">", Token.TokenType.GT);
		onecharactersymbol.put("(", Token.TokenType.LPAREN);
		onecharactersymbol.put(")", Token.TokenType.RPAREN);
		onecharactersymbol.put("+", Token.TokenType.PLUS);
		onecharactersymbol.put("-", Token.TokenType.MINUS);
		onecharactersymbol.put("*", Token.TokenType.TIMES);
		onecharactersymbol.put("/", Token.TokenType.DIVIDE);
		onecharactersymbol.put(":", Token.TokenType.LABEL);
		onecharactersymbol.put(",", Token.TokenType.COMMA);
        
	}
	
	/**
	 * initialize the hash map containing the symbol with two character
	 */
	public void initializeoTWOcharactersymbolhashmap() 
	{
		twocharactersymbol.put("<=", Token.TokenType.LTE);
		twocharactersymbol.put(">=", Token.TokenType.GTE);
		twocharactersymbol.put("<>", Token.TokenType.NOTEQUALS);
		twocharactersymbol.put("==", Token.TokenType.DOUBLEEQUALS);
		twocharactersymbol.put("+=", Token.TokenType.PLUSEQUAL);
		twocharactersymbol.put("-=", Token.TokenType.MINUSEQUAL);
		twocharactersymbol.put("*=", Token.TokenType.TIMESEQUAL);
		twocharactersymbol.put("/=", Token.TokenType.DIVIDEEQUAL);
		twocharactersymbol.put("&&", Token.TokenType.LOGICALAND);
		twocharactersymbol.put("++", Token.TokenType.INCREMENT);
		twocharactersymbol.put("--", Token.TokenType.DECREMENT);
        

	}
	
	/**
	 * initialize the hash map containing the symbol with "known" words
	 */
	public void initializehashmap() 
	{
		knownWords.put("PRINT", Token.TokenType.PRINT);
        knownWords.put("read", Token.TokenType.Read);
        knownWords.put("input", Token.TokenType.Input);
        knownWords.put("data", Token.TokenType.Data);
        knownWords.put("gosub", Token.TokenType.Gosub);
        knownWords.put("for", Token.TokenType.For);
        knownWords.put("to", Token.TokenType.To);
        knownWords.put("step", Token.TokenType.Step);
        knownWords.put("next", Token.TokenType.Next);
        knownWords.put("return", Token.TokenType.Return);
        knownWords.put("if", Token.TokenType.If);
        knownWords.put("then", Token.TokenType.Then);
        knownWords.put("function", Token.TokenType.Function);
        knownWords.put("while", Token.TokenType.While);
        knownWords.put("end", Token.TokenType.End);
        knownWords.put("do", Token.TokenType.DO);
	}
	
	/**
	 * initialize the hash map containing the symbol with "Function" words
	 */
	public void initializeFunctionhashmap() 
	{
		functioncharactersymbol.put("add", Token.TokenType.ADD);
		functioncharactersymbol.put("subtract", Token.TokenType.SUBTRACT);
        
	}
	
	/**
	 *  accepts a single string (the filename) and return a linked list of Tokens
	 * @return 
	 * @throws IOException
	 */
	public LinkedList<Token> lex() throws IOException
	{
		initializehashmap();
		initializeONEcharactersymbolhashmap();
		initializeoTWOcharactersymbolhashmap();
		initializeFunctionhashmap();
		
		LinkedList<Token> list = new LinkedList<Token> (); 
		
		while(!data.IsDone()) // to test if it is at the end of the document
		{
			char character = data.Peek(countmove - characterposition); // return the current character
			if (character == ' ' || character == '	') // increase the character position
			{
				trackPosition(linenumber,characterposition); // track the character position and line number
				countmove++;
				data.swallow(countmove - characterposition); // move the character position in document
				characterposition = characterposition + 1;
			}
			else if (character == '\n') // create a new EndOfLine token with no "value" and add it to token list. 
			{
				list.add(new Token(Token.TokenType.EndOFLine, linenumber, characterposition));
				trackPosition(linenumber,characterposition); // track the character position and line number
				linenumber = linenumber + 1; // increment the line number
				characterposition = 0; 
				countmove = 0;
				data.swallow(2); // move the character position in document
			}
			else if (character == '\r') // ignore when the character == '\r'
			{
				continue;
			}
			else if(isChracter(character) ) //create a WORD token
			{
				list.add(ProcessWord());
			}
			else if(isDigit(character)) //create a NUMBER token
			{
				list.add(ProcessNumber());
			}
			else if(character == '"') // create a STRINGLITERAL token
			{
				list.add(HandleStringLiteral());
			}
			else  
			{
				Token Symbol = ProcessSymbol();
				if( Symbol == null) // when encounter a character don’t recognize throw an exception
				{
					trackPosition(linenumber,characterposition); // track the character position and line number
					countmove++; 
					data.swallow(countmove - characterposition);// move the character position in document
					characterposition++; 
					System.out.println("Exception thrown");
				}
				else // when encounter a symbol character
				{
					list.add(Symbol);
				}

			}

		}
		
		
		return list;
	}

	/**
	 * accept letters, digits and underscores, and return a token of known words if the word is in hash map
	 * otherwise return a "Word" token when encounters a character is not one of these
	 * @return
	 */
	public Token ProcessWord()
	{
		StringBuilder word = new StringBuilder();
		while (!data.IsDone())// to test if it is at the end of the document
		{
			char character = data.Peek(countmove - characterposition);// return the current character
			if( isChracter(character)||isDigit(character)||character=='_')
			{
				word.append(character); // store the character to "WORD" token value
				trackPosition(linenumber,characterposition); // track the character position and line number
				countmove++;
				data.swallow(countmove - characterposition);
				characterposition++;
			}
			else if(word.length()>0 && character == '$' ) // the word end with "$"
			{
				word.append(character); // store the character to "WORD" token value
				trackPosition(linenumber,characterposition); // track the character position and line number
				countmove++;
				data.swallow(countmove - characterposition);// move the character position in document
				characterposition++;
				break;
			}
			else if(word.length()>0  && character == '%' )// the word end with "%"
			{
				word.append(character); // store the character to "WORD" token value
				trackPosition(linenumber,characterposition); // track the character position and line number
				countmove++;
				data.swallow(countmove - characterposition);// move the character position in document
				characterposition++;
				break;
			}
			else if(word.length()>0  && character == ':' )
			{
				trackPosition(linenumber,characterposition); // track the character position and line number
				countmove++;
				data.swallow(countmove - characterposition);// move the character position in document
				characterposition++;
				break;
			}
			else
			{
				break;
			}
		}
			if(knownWords.containsKey(word.toString())) //if the word is in hash map, create a token of known words
			{
				Token words= new Token(knownWords.get(word.toString()), linenumber, characterposition);
				return words;
			}
			else if(functioncharactersymbol.containsKey(word.toString()))
			{
				Token words= new Token(functioncharactersymbol.get(word.toString()), linenumber, characterposition);
				return words;
			}
			else if(data.Peek(-1) == ':')
			{
				Token words= new Token(Token.TokenType.LABEL, linenumber, characterposition,word.toString());//create a "WORD" token
				return words;
			}
			else // the word isn't in hash map, create a token of normal words
			{
				Token words= new Token(Token.TokenType.WORD, linenumber, characterposition,word.toString());//create a "WORD" token
				return words;
			}
		
	}
	
	/**
	 * accept digits and ".", and return a "NUMBER" token when encounters a character is not one of these
	 * @return
	 */
	public Token ProcessNumber()
	{
		boolean encounter = false;
		StringBuffer number = new StringBuffer(); 
		while (!data.IsDone()) // to test if it is at the end of the document
		{

			char character = data.Peek(countmove - characterposition);// return the current character
			if(isDigit(character))
			{
				number.append(character);// store the character to "NUMBER" token value
				trackPosition(linenumber,characterposition); // track the character position and line number
				countmove++;
				data.swallow(countmove - characterposition);// move the character position in document
				characterposition++;
			}
			else if (character=='.') // to make sure the "." only exist once
			{
				if(encounter)
				{
					break;
				}
				else
				{					
					number.append(character); // store the character to "NUMBER" token value
					trackPosition(linenumber,characterposition); // track the character position and line number
					countmove++;
					data.swallow(countmove - characterposition);// move the character position in document
					characterposition++;
					encounter = true;// set encounter to true when "." exist once
				}
			}
			else
			{
				break;
			}
		}
		
		Token numbers= new Token(Token.TokenType.NUMBER,linenumber, characterposition ,number.toString()); // create a "NUMBER" token 

		return numbers;
		
	}
	
	/**
	 * to test if the character is word
	 * @param number
	 * @return
	 */
	public boolean isDigit(char number)
	{
		if (number >= '0' && number <= '9')
		{
			return true;
		}
		else
		{
			return false;
		}
	}
	
	/**
	 * to test if the character is word
	 * @param character
	 * @return
	 */
	public boolean isChracter(char character)
	{
		if ((character >= 'A'&&character <= 'Z')||(character >= 'a'&&character <= 'z'))
		{
			return true;
		}
		else
		{
			return false;
		}
	}
	

	/**
	 * to update the character position
	 * @param linenumber
	 * @param characterposition
	 */
	public void trackPosition(int linenumber, int characterposition)
	{
		this.linenumber = linenumber;
		this.characterposition = characterposition;
	}
		
	/**
	 * when you encounter a “, reads up through the matching “ and creates a string literal token 
	 * @return
	 */
	public Token HandleStringLiteral()
	{
		boolean encounter = false; 
		StringBuilder quotation = new StringBuilder();
		while (!data.IsDone())// to test if it is at the end of the document
		{
			char character = data.Peek(countmove - characterposition);// return the current character
			if(character == '"' ) // 
			{
				if(!encounter) //to make sure the ' " ' only exist once
				{
					trackPosition(linenumber,characterposition); // track the character position and line number
					countmove++;
					data.swallow(countmove - characterposition);// move the character position in document
					characterposition++;
					encounter = true;
				}
				
				else
				{
						trackPosition(linenumber,characterposition); // track the character position and line number
						countmove++;
						data.swallow(countmove - characterposition);// move the character position in document
						characterposition++;
						break;
					
				}
				
			}
			else if(encounter) 
			{
				if (character == '\\' && data.Peek(1) == '"')
				{
					quotation.append(data.Peek(1));
					trackPosition(linenumber,characterposition); // track the character position and line number
					countmove = countmove + 2;
					data.swallow(countmove - characterposition);
					characterposition = characterposition +2;
				}
				else
				{
					quotation.append(character); // store the character to "STRINGLITERAL" token value
					trackPosition(linenumber,characterposition); // track the character position and line number
					countmove++;
					data.swallow(countmove - characterposition);
					characterposition++;
				}
			}
			else
			{
				trackPosition(linenumber,characterposition); // track the character position and line number
				countmove++;
				data.swallow(countmove - characterposition);
				characterposition++;
			}
		}
		
			Token quotations= new Token(Token.TokenType.STRINGLITERAL, linenumber, characterposition, quotation.toString());
			return quotations;

	}

	/**
	 * creates two character symbols token or creates one character symbols token
	 * @return
	 */
	public Token ProcessSymbol()
	{
		while (!data.IsDone()) 
		{
			char character = data.Peek(countmove - characterposition);
			String keyString = String.valueOf(character);
			if(onecharactersymbol.containsKey(keyString)) // the string match the token type in one character symbol hash map
			{
				if(data.Remainder().length()>=2) // make sure there are more than 1 character left in the document
				{
					keyString = data.PeekString(2); // peek the string of two character 
					
				}
				if(twocharactersymbol.containsKey(keyString)) // consider if the string match the token type in two character symbol first
				{
					trackPosition(linenumber,characterposition); // track the character position and line number
					countmove = countmove + 2; 
					data.swallow(countmove - characterposition);// move the character position in document
					characterposition = characterposition + 2; 
					return (new Token(twocharactersymbol.get(keyString), linenumber, characterposition,keyString));
				}
				else //if the previous argument doesn't match then return the token in one character symbol
				{
					keyString = data.PeekString(1);
					trackPosition(linenumber,characterposition); // track the character position and line number
					countmove++; 
					data.swallow(countmove - characterposition);// move the character position in document
					characterposition++; 
					return (new Token(onecharactersymbol.get(keyString), linenumber, characterposition,keyString));
				}
			}
			else // the string match the token type in one character symbol hash map
			{
				if(data.Remainder().length()>=2)
				{
					keyString = data.PeekString(2);
					
				}
				if(twocharactersymbol.containsKey(keyString))
				{
					trackPosition(linenumber,characterposition); // track the character position and line number
					countmove = countmove + 2; 
					data.swallow(countmove - characterposition);// move the character position in document
					characterposition = characterposition + 2; 
					return (new Token(twocharactersymbol.get(keyString), linenumber, characterposition,keyString));
				}
				else
				{
					break;
				}

			}
		}
		return null;

	}
	
	
}
