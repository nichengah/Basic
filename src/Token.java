
public class Token 
{	
	enum TokenType {WORD,NUMBER,EndOFLine,PRINT,
		Read,Input,Data,Gosub,For,To,Step,Next,Return,If,Then,Function,While,End,DO,STRINGLITERAL,
		EQUALS,RPAREN,LPAREN,LT,GT,PLUS,MINUS,TIMES,DIVIDE,LABEL,COMMA,
		LTE,GTE,NOTEQUALS,DOUBLEEQUALS,PLUSEQUAL,MINUSEQUAL,TIMESEQUAL,DIVIDEEQUAL,LOGICALAND,INCREMENT,DECREMENT,
		ADD, SUBTRACT}
	

	private TokenType token;
	private String tokenvalue;
	private int linenumber = 0;
	private int characterposition = 0;

	/**
	 * constructor
	 * @param token
	 * @param linenumber
	 * @param characterposition
	 */
	public Token(TokenType token, int linenumber, int characterposition)
	{
		this.token = token;
		this.linenumber = linenumber;
		this.characterposition = characterposition;
	}
	
	/**
	 * constructor
	 * @param token
	 * @param linenumber
	 * @param characterposition
	 * @param tokenvalue
	 */
	public Token(TokenType token, int linenumber, int characterposition, String tokenvalue)
	{
		this.token = token;
		this.linenumber = linenumber;
		this.characterposition = characterposition;
		this.tokenvalue = tokenvalue;
		
	}
	
	/**
	 * override toString method
	 */
	@Override	
	public String toString()
	{		
		if(tokenvalue != null)
		{
		  return  token + "(" + tokenvalue + ")" ; // print out the token type NUMBER or WORD
		}
		else if(token.equals(Token.TokenType.EndOFLine))
		{
			return token.toString()+'\n'; // print out the token type EndOFLine
		}
		else
		{
			return token.toString()+" ";
		}
	}
	
	/**
	 *  to get the token type
	 * @return
	 */
	public Token.TokenType getTokenType()
	{
		return token;
	}

	/**
	 * to get the value of the token
	 * @return
	 */
	public String getvalue() 
	{
		return tokenvalue;
	}
}
