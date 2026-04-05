import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.util.LinkedList;

import org.junit.Assert;
import org.junit.jupiter.api.Test;

class LexerTest {


	@Test
	public void lexertest() throws IOException 
	{
		Lexer lexer = new Lexer("Basic.txt");
		LinkedList<Token> tokens = lexer.lex();
		assertEquals("NUMBER(5)",tokens.get(1).toString());
		assertEquals("WORD(hello)",tokens.get(2).toString());
		assertEquals("EndOFLine"+'\n',tokens.get(3).toString());
		
		Lexer lexer2 = new Lexer("test.txt");
		LinkedList<Token> tokens2 = lexer2.lex();
		assertEquals("PLUS(+)",tokens2.get(1).toString());
		assertEquals("LOGICALAND(&&)",tokens2.get(2).toString());
		assertEquals("PLUSEQUAL(+=)",tokens2.get(3).toString());
		
		
	}
	
	@Test
	void testProcessWord() throws IOException 
	{
		Lexer lexer = new Lexer("Basic.txt");
		Token tokens = lexer.ProcessWord();
		assertEquals(Token.TokenType.WORD+"()",tokens.toString());
		
		Lexer lexer2 = new Lexer("test.txt");
		LinkedList<Token> tokens2 = lexer2.lex();
		assertEquals(Token.TokenType.For + " ",tokens2.get(5).toString());
		assertEquals(Token.TokenType.LABEL + "(hello)",tokens2.get(14).toString());

	}

	@Test
	void testProcessNumber() throws IOException 
	{
		Lexer lexer = new Lexer("Basic.txt");
		Token tokens = lexer.ProcessNumber();
		assertEquals(Token.TokenType.NUMBER+"()",tokens.toString());

	}
	
	@Test
	void testisDigit() throws IOException 
	{
		Lexer lexer = new Lexer("Basic.txt");
		assertEquals(true,lexer.isDigit('2'));
		assertEquals(false,lexer.isDigit('a'));

	}
	
	@Test
	void testisChracter() throws IOException 
	{
		Lexer lexer = new Lexer("Basic.txt");
		assertEquals(true,lexer.isChracter('T'));
		assertEquals(true,lexer.isChracter('t'));
		assertEquals(false,lexer.isChracter('1'));


	}
	
	@Test
	void testHandleStringLiteral() throws IOException 
	{
		Lexer lexer = new Lexer("test.txt");
		Token tokens = lexer.HandleStringLiteral();
		LinkedList<Token> tokens2 = lexer.lex();
		assertEquals(Token.TokenType.STRINGLITERAL+"(a)",tokens.toString());
		assertEquals(Token.TokenType.STRINGLITERAL+"(hello \" world)",tokens2.get(7).toString());

	}
	
	@Test
	void testProcessSymbol() throws IOException 
	{
		Lexer lexer = new Lexer("test.txt");
		LinkedList<Token> tokens = lexer.lex();
		assertEquals(Token.TokenType.INCREMENT + "(++)", tokens.get(0).toString());
		assertEquals(Token.TokenType.PLUS + "(+)", tokens.get(1).toString());
		assertEquals(Token.TokenType.LOGICALAND + "(&&)", tokens.get(2).toString());
		assertEquals(Token.TokenType.PLUSEQUAL + "(+=)", tokens.get(3).toString());


	}
	
}
