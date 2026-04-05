import java.util.LinkedList;
import java.util.Optional;

public class TokenManager 
{
	private LinkedList<Token> tokenlist;
	private int currentPosition;
	private int LinePosition;
	
	
	/**
	 * constructor
	 * @param tokenlist
	 */
	public TokenManager(LinkedList<Token> tokenlist)
	{
		this.tokenlist = tokenlist;
		this.currentPosition = 0;
		this.LinePosition = 0;
	}
	
	/**
	 * peek "j" tokens ahead and return the token if it is not at the end of the token list.
	 * @param j
	 * @return
	 */
	public Optional<Token> Peek(int j)
	{
		int index = j + currentPosition; 
		if(index < tokenlist.size())
		{
			return Optional.of(tokenlist.get(j)); //return the token 
		}
		else
		{
			//System.out.println("Out of range");
			return Optional.empty();
		}
	}
	
	/**
	 * returns true if the token list is not empty
	 * @return
	 */
	public boolean MoreTokens()
	{
		if(currentPosition < tokenlist.size())
		{
			return true;
		}
		else
		{
			return false;
		}
	}
	
	/**
	 * looks at the head of the list. 
	 * If the token type of the head is the same as what was passed in, remove that token from the list and return it. 
	 * @param t
	 * @return
	 */
	public Optional<Token> MatchAndRemove(Token.TokenType t) 
	{
		if(MoreTokens())
		{
			if(tokenlist.get(0).getTokenType() == t)
			{
				return Optional.of(tokenlist.remove(0));
			}
			else
			{
				return Optional.empty();
			}
		}
		else
		{
			return Optional.empty();
		}
	}
	
	/**
	 * change to the next line
	 */
	public void ChangeLinePosition()
	{
		LinePosition++;
	}
	
}
