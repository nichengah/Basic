import static org.junit.jupiter.api.Assertions.*;

import java.util.LinkedList;
import java.util.Optional;

import org.junit.jupiter.api.Test;


class TokenManagerTest {
	LinkedList<Token> list = new LinkedList<Token>();
	Token a = new Token(Token.TokenType.NUMBER, 0, 0,"1");
	Token b = new Token(Token.TokenType.WORD, 0, 1,"z");

	@Test
	void testPeek() 
	{
		list.add(0,a);
		list.add(1,b);
		TokenManager tokenManager = new TokenManager(list);
		Optional<Token> peekResult = tokenManager.Peek(0);
		assertEquals("Optional[NUMBER(1)]",peekResult.toString());
	}
	
	@Test
	void testMoreTokens()
	{
		list.add(0,a);
		list.add(1,b);
		TokenManager tokenManager = new TokenManager(list);
		assertTrue(tokenManager.MoreTokens());
	}
	
	@Test
	void testMatchAndRemove() 
	{
		list.add(0,a);
		list.add(1,b);
		TokenManager tokenManager = new TokenManager(list);
		Optional<Token> peekResult1 = tokenManager.MatchAndRemove(Token.TokenType.NUMBER);
		Optional<Token> peekResult2 = tokenManager.MatchAndRemove(Token.TokenType.WORD);
		assertEquals("Optional[NUMBER(1)]",peekResult1.toString());
		assertEquals("Optional[WORD(z)]",peekResult2.toString());
	}
	

}
