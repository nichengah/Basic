import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.util.LinkedList;

import org.junit.jupiter.api.Test;

class ParserTest 
{
	LinkedList<Token> list = new LinkedList<Token>();
	LinkedList<Node> Statementlist = new LinkedList<Node>();

	@Test
	void testAcceptSeperators()
	{
		Parser parser = new Parser(list);	
		list.add(new Token(Token.TokenType.EndOFLine, 0, 0));
		boolean result = parser.AcceptSeperators();
		assertTrue(result);
	}
	
	@Test
	void testexpression()
	{
		list.add(new Token(Token.TokenType.NUMBER, 0, 1,"3"));
		list.add(new Token(Token.TokenType.PLUS, 0, 2));
		list.add(new Token(Token.TokenType.NUMBER, 0, 3,"5"));
		Parser parser = new Parser(list);
		Node result = parser.expression();
		assertEquals("3+5",result.toString());
		
		list.add(new Token(Token.TokenType.NUMBER, 0, 1,"3"));
		list.add(new Token(Token.TokenType.MINUS, 0, 2));
		list.add(new Token(Token.TokenType.NUMBER, 0, 3,"5"));
		result = parser.expression();
		assertEquals("3-5",result.toString());
		
		list.add(new Token(Token.TokenType.NUMBER, 0, 1,"-3"));
		list.add(new Token(Token.TokenType.MINUS, 0, 2));
		list.add(new Token(Token.TokenType.NUMBER, 0, 3,"5"));
		result = parser.expression();
		assertEquals("-3-5",result.toString());
		
		list.add(new Token(Token.TokenType.NUMBER, 0, 1,"-3"));
		list.add(new Token(Token.TokenType.MINUS, 0, 2));
		list.add(new Token(Token.TokenType.NUMBER, 0, 3,"-5"));
		result = parser.expression();
		assertEquals("-3--5",result.toString());
		
		list.add(new Token(Token.TokenType.NUMBER, 0, 1,"-3"));
		list.add(new Token(Token.TokenType.MINUS, 0, 2));
		list.add(new Token(Token.TokenType.NUMBER, 0, 3,"-5"));
		list.add(new Token(Token.TokenType.PLUS, 0, 4));
		list.add(new Token(Token.TokenType.NUMBER, 0, 5,"1.5"));
		result = parser.expression();
		assertEquals("-3--5+1.5",result.toString());
	}
	
	@Test
	void testterm()
	{
		list.add(new Token(Token.TokenType.NUMBER, 0, 1,"3"));
		list.add(new Token(Token.TokenType.DIVIDE, 0, 2));
		list.add(new Token(Token.TokenType.NUMBER, 0, 3,"5"));
		Parser parser = new Parser(list);
		Node result = parser.expression();
		assertEquals("3/5",result.toString());
		
		list.add(new Token(Token.TokenType.NUMBER, 0, 1,"3"));
		list.add(new Token(Token.TokenType.TIMES, 0, 2));
		list.add(new Token(Token.TokenType.NUMBER, 0, 3,"5"));
		result = parser.expression();
		assertEquals("3*5",result.toString());
		
		list.add(new Token(Token.TokenType.NUMBER, 0, 1,"-3"));
		list.add(new Token(Token.TokenType.TIMES, 0, 2));
		list.add(new Token(Token.TokenType.NUMBER, 0, 3,"5"));
		result = parser.expression();
		assertEquals("-3*5",result.toString());
		
		list.add(new Token(Token.TokenType.NUMBER, 0, 1,"-3"));
		list.add(new Token(Token.TokenType.TIMES, 0, 2));
		list.add(new Token(Token.TokenType.NUMBER, 0, 3,"-5"));
		result = parser.expression();
		assertEquals("-3*-5",result.toString());
		
		list.add(new Token(Token.TokenType.NUMBER, 0, 1,"-3"));
		list.add(new Token(Token.TokenType.TIMES, 0, 2));
		list.add(new Token(Token.TokenType.NUMBER, 0, 3,"-5"));
		list.add(new Token(Token.TokenType.DIVIDE, 0, 4));
		list.add(new Token(Token.TokenType.NUMBER, 0, 5,"1.5"));
		result = parser.expression();
		assertEquals("-3*-5/1.5",result.toString());
	}
	
	@Test
	void testfactor()
	{
		list.add(new Token(Token.TokenType.NUMBER, 0, 1,"3"));
		Parser parser = new Parser(list);
		Node result = parser.expression();
		assertEquals("3",result.toString());
		
		list.add(new Token(Token.TokenType.NUMBER, 0, 1,"3.5"));
		result = parser.expression();
		assertEquals("3.5",result.toString());
		
		list.add(new Token(Token.TokenType.NUMBER, 0, 1,"-3"));
		result = parser.expression();
		assertEquals("-3",result.toString());
		
		list.add(new Token(Token.TokenType.NUMBER, 0, 1,"-3.5"));
		result = parser.expression();
		assertEquals("-3.5",result.toString());
		
		list.add(new Token(Token.TokenType.WORD, 0, 1,"a"));
		result = parser.factor();
		assertEquals("a",result.toString());
		
		// 1/-5*1.5
		list.add(new Token(Token.TokenType.LPAREN, 0, 1));
		list.add(new Token(Token.TokenType.NUMBER, 0, 2, "1"));
		list.add(new Token(Token.TokenType.DIVIDE, 0, 3));
		list.add(new Token(Token.TokenType.NUMBER, 0, 4,"-5"));
		list.add(new Token(Token.TokenType.TIMES, 0, 5));
		list.add(new Token(Token.TokenType.NUMBER, 0, 6,"1.5"));
		list.add(new Token(Token.TokenType.RPAREN, 0, 7));
		result = parser.expression();
		assertEquals("((1/-5)*1.5)",result.toString());
		
		// (1+2)*1.5
		list.add(new Token(Token.TokenType.LPAREN, 0, 1));
		list.add(new Token(Token.TokenType.NUMBER, 0, 2, "1"));
		list.add(new Token(Token.TokenType.PLUS, 0, 3));
		list.add(new Token(Token.TokenType.NUMBER, 0, 4,"-5"));
		list.add(new Token(Token.TokenType.RPAREN, 0, 5));
		list.add(new Token(Token.TokenType.TIMES, 0, 6));
		list.add(new Token(Token.TokenType.NUMBER, 0, 7,"1.5"));
		result = parser.expression();
		assertEquals("(1+-5)*1.5",result.toString());
		
		// 6/-5*(1.5+2)
		list.add(new Token(Token.TokenType.NUMBER, 0, 1, "6"));
		list.add(new Token(Token.TokenType.DIVIDE, 0, 2));
		list.add(new Token(Token.TokenType.NUMBER, 0, 3,"-5"));
		list.add(new Token(Token.TokenType.TIMES, 0, 4));
		list.add(new Token(Token.TokenType.LPAREN, 0, 5));
		list.add(new Token(Token.TokenType.NUMBER, 0, 6,"1.5"));
		list.add(new Token(Token.TokenType.PLUS, 0, 7));
		list.add(new Token(Token.TokenType.NUMBER, 0, 8,"2"));
		list.add(new Token(Token.TokenType.RPAREN, 0, 9));
		result = parser.expression();
		assertEquals("6/-5*(1.5+2)",result.toString());
	
		list.add(new Token(Token.TokenType.STRINGLITERAL, 0, 1, "a"));
		result = parser.expression();
		assertEquals("\"a\"",result.toString());
	}
	
	@Test
	void testStatements()
	{
		Parser parser = new Parser(list);
		LinkedList<Node> StatementNode = parser.PrintList();
		boolean isempty = true;
		if(StatementNode == null)
		{
			isempty = false;
		}
		assertTrue(isempty);
	}
	@Test
	void testStatement()
	{
		list.add(new Token(Token.TokenType.PRINT, 0, 1));
		list.add(new Token(Token.TokenType.WORD, 0, 2,"a"));
		Parser parser = new Parser(list);
		Node result = parser.Statement();
		assertEquals("PRINT a",result.toString());
		
		list.add(new Token(Token.TokenType.WORD, 0, 1,"x"));
		list.add(new Token(Token.TokenType.EQUALS, 0, 2));
		list.add(new Token(Token.TokenType.NUMBER, 0, 3,"5"));
		parser = new Parser(list);
		result = parser.Statement();
		assertEquals("x=5",result.toString());
		
		
	}
	@Test
	void testPrintStatement()
	{
		Parser parser = new Parser(list);
		LinkedList<Node> StatementNode = parser.PrintList();
		boolean isempty = true;
		if(StatementNode == null)
		{
			isempty = false;
		}
		assertTrue(isempty);
	}
	
	@Test
	void testPrintList()
	{
		list.add(new Token(Token.TokenType.PRINT, 0, 1));
		list.add(new Token(Token.TokenType.WORD, 0, 2,"a"));
		Parser parser = new Parser(list);
		Node result = parser.Statement();
		assertEquals("PRINT a",result.toString());
		// PRINT 5*2
		list.add(new Token(Token.TokenType.PRINT, 0, 1));
		list.add(new Token(Token.TokenType.NUMBER, 0, 2,"5"));
		list.add(new Token(Token.TokenType.TIMES, 0, 3));
		list.add(new Token(Token.TokenType.NUMBER, 0, 4,"2"));
		 parser = new Parser(list);
		 result = parser.Statement();
		assertEquals("PRINT 5*2",result.toString());
		
		//PRINT x=Factor(5)
		list.add(new Token(Token.TokenType.PRINT, 0, 1));
		list.add(new Token(Token.TokenType.WORD, 0, 2,"x"));
		list.add(new Token(Token.TokenType.EQUALS, 0, 3));
		list.add(new Token(Token.TokenType.NUMBER, 0, 4,"5"));
		 parser = new Parser(list);
		 result = parser.Statement();
		assertEquals("PRINT x=5",result.toString());
		
		//PRINT x,y
		list.add(new Token(Token.TokenType.PRINT, 0, 1));
		list.add(new Token(Token.TokenType.WORD, 0, 2,"x"));
		list.add(new Token(Token.TokenType.COMMA, 0, 3));
		list.add(new Token(Token.TokenType.WORD, 0, 4,"y"));
		 parser = new Parser(list);
		 result = parser.Statement();
		assertEquals("PRINT x,y",result.toString());
		
		//PRINT x,y=Factor(5)
		list.add(new Token(Token.TokenType.PRINT, 0, 1));
		list.add(new Token(Token.TokenType.WORD, 0, 2,"x"));
		list.add(new Token(Token.TokenType.COMMA, 0, 3));
		list.add(new Token(Token.TokenType.WORD, 0, 4,"y"));
		list.add(new Token(Token.TokenType.EQUALS, 0, 5));
		list.add(new Token(Token.TokenType.NUMBER, 0, 6,"5"));
		 parser = new Parser(list);
		 result = parser.Statement();
		assertEquals("PRINT x,y=5",result.toString());
		
		//PRINT "x"
		list.add(new Token(Token.TokenType.PRINT, 0, 1));
		list.add(new Token(Token.TokenType.STRINGLITERAL, 0, 2,"x"));
		 parser = new Parser(list);
		 result = parser.Statement();
		assertEquals("PRINT \"x\"",result.toString());
		
		//PRINT "x","y"
		list.add(new Token(Token.TokenType.PRINT, 0, 1));
		list.add(new Token(Token.TokenType.STRINGLITERAL, 0, 2,"x"));
		list.add(new Token(Token.TokenType.COMMA, 0, 2));
		list.add(new Token(Token.TokenType.STRINGLITERAL, 0, 4,"y"));
		 parser = new Parser(list);
		 result = parser.Statement();
		assertEquals("PRINT \"x\",\"y\"",result.toString());
	}
	
	@Test
	void testAssignment()
	{
		list.add(new Token(Token.TokenType.WORD, 0, 1,"x"));
		list.add(new Token(Token.TokenType.EQUALS, 0, 2));
		list.add(new Token(Token.TokenType.NUMBER, 0, 3,"5"));
		Parser parser = new Parser(list);
		Node result = parser.Statement();
		assertEquals("x=5",result.toString());
		
		list.add(new Token(Token.TokenType.WORD, 0, 1,"x"));
		list.add(new Token(Token.TokenType.EQUALS, 0, 2));
		list.add(new Token(Token.TokenType.NUMBER, 0, 3,"5"));
		list.add(new Token(Token.TokenType.TIMES, 0, 4));
		list.add(new Token(Token.TokenType.NUMBER, 0, 5,"2"));
		 parser = new Parser(list);
		 result = parser.Statement();
		assertEquals("x=5*2",result.toString());
		
		list.add(new Token(Token.TokenType.WORD, 0, 1,"x"));
		list.add(new Token(Token.TokenType.EQUALS, 0, 2));
		list.add(new Token(Token.TokenType.WORD, 0, 3,"y"));
		 parser = new Parser(list);
		 result = parser.Statement();
		assertEquals("x=y",result.toString());
		
		//x=y+Factor(2)
		list.add(new Token(Token.TokenType.WORD, 0, 1,"x"));
		list.add(new Token(Token.TokenType.EQUALS, 0, 2));
		list.add(new Token(Token.TokenType.WORD, 0, 3,"y"));
		list.add(new Token(Token.TokenType.PLUS, 0, 4));
		list.add(new Token(Token.TokenType.NUMBER, 0, 5,"2"));
		parser = new Parser(list);
		 result = parser.Statement();
		assertEquals("x=y+2",result.toString());
	}
	
	@Test
	void testreadStatement()
	{
		list.add(new Token(Token.TokenType.Read, 0, 1));
		list.add(new Token(Token.TokenType.WORD, 0, 2,"a"));
		Parser parser = new Parser(list);
		Node result = parser.Statement();
		assertEquals("READ a ",result.toString());
		
		list.add(new Token(Token.TokenType.Read, 0, 1));
		list.add(new Token(Token.TokenType.WORD, 0, 2,"a"));
		list.add(new Token(Token.TokenType.WORD, 0, 3,"y"));	
		 parser = new Parser(list);
		 result = parser.Statement();
		assertEquals("READ a y ",result.toString());
		
		list.add(new Token(Token.TokenType.Read, 0, 1));
		list.add(new Token(Token.TokenType.WORD, 0, 2,"a"));
		list.add(new Token(Token.TokenType.WORD, 0, 3,"y1"));
		 parser = new Parser(list);
		 result = parser.Statement();
		 assertEquals("READ a y1 ",result.toString());
		 
		 list.add(new Token(Token.TokenType.Read, 0, 1));
		 list.add(new Token(Token.TokenType.WORD, 0, 2,"a"));
		 list.add(new Token(Token.TokenType.WORD, 0, 3,"y"));
	   	 list.add(new Token(Token.TokenType.WORD, 0, 4,"b"));
		 list.add(new Token(Token.TokenType.WORD, 0, 5,"abc"));
		 parser = new Parser(list);
		 result = parser.Statement();
		 assertEquals("READ a y b abc ",result.toString());
		
	}
	
	@Test
	void testReadList()
	{
		list.add(new Token(Token.TokenType.WORD, 0, 1,"abc"));
		Parser parser = new Parser(list);
		LinkedList<VariableNode> result = parser.ReadList();
		assertEquals("[abc]",result.toString());
		
		list.add(new Token(Token.TokenType.WORD, 0, 2,"a"));
		list.add(new Token(Token.TokenType.WORD, 0, 3,"y"));
		list.add(new Token(Token.TokenType.WORD, 0, 4,"b"));
		list.add(new Token(Token.TokenType.WORD, 0, 5,"abc"));
		 parser = new Parser(list);
		 result = parser.ReadList();
		assertEquals("[a, y, b, abc]",result.toString());
		
		list.add(new Token(Token.TokenType.WORD, 0, 2,"a1"));
		list.add(new Token(Token.TokenType.WORD, 0, 3,"y1"));
		 parser = new Parser(list);
		 result = parser.ReadList();
		 assertEquals("[a1, y1]",result.toString());
	}
	
	@Test
	void testdataStatement()
	{
		list.add(new Token(Token.TokenType.Data, 0, 1));
		list.add(new Token(Token.TokenType.STRINGLITERAL, 0, 2,"a"));
		list.add(new Token(Token.TokenType.NUMBER, 0, 3,"5"));
		list.add(new Token(Token.TokenType.NUMBER, 0, 4,"5.1"));
		Parser parser = new Parser(list);
		Node result = parser.Statement();
		assertEquals("DATA \"a\" 5 5.1 ",result.toString());
		
		list.add(new Token(Token.TokenType.Data, 0, 1));
		list.add(new Token(Token.TokenType.STRINGLITERAL, 0, 2,"a"));
		list.add(new Token(Token.TokenType.NUMBER, 0, 3,"5"));
		list.add(new Token(Token.TokenType.NUMBER, 0, 4,"-5.1"));
		 parser = new Parser(list);
		 result = parser.Statement();
		 assertEquals("DATA \"a\" 5 -5.1 ",result.toString());
		
		 list.add(new Token(Token.TokenType.Data, 0, 1));
		 list.add(new Token(Token.TokenType.STRINGLITERAL, 0, 2,"a"));
		 list.add(new Token(Token.TokenType.NUMBER, 0, 3,"5"));
		 list.add(new Token(Token.TokenType.NUMBER, 0, 4,"2"));
		 list.add(new Token(Token.TokenType.NUMBER, 0, 5,"-5.1"));
		 parser = new Parser(list);
		 result = parser.Statement();
		 assertEquals("DATA \"a\" 5 2 -5.1 ",result.toString());
		
		 list.add(new Token(Token.TokenType.Data, 0, 1));
		 list.add(new Token(Token.TokenType.STRINGLITERAL, 0, 2,"a"));
		 list.add(new Token(Token.TokenType.NUMBER, 0, 3,"5"));
		 list.add(new Token(Token.TokenType.NUMBER, 0, 4,"2"));
		 list.add(new Token(Token.TokenType.NUMBER, 0, 5,"-5.1"));
		 list.add(new Token(Token.TokenType.NUMBER, 0, 6,"6.2"));
		 list.add(new Token(Token.TokenType.NUMBER, 0, 7,"-2.1"));
		 parser = new Parser(list);
		 result = parser.Statement();
		 assertEquals("DATA \"a\" 5 2 -5.1 6.2 -2.1 ",result.toString());
	
		 list.add(new Token(Token.TokenType.Data, 0, 1));
		 list.add(new Token(Token.TokenType.STRINGLITERAL, 0, 2,"a"));
		 list.add(new Token(Token.TokenType.STRINGLITERAL, 0, 3,"bc"));
		 list.add(new Token(Token.TokenType.NUMBER, 0, 4,"5"));
		 list.add(new Token(Token.TokenType.NUMBER, 0, 5,"2"));
		 list.add(new Token(Token.TokenType.NUMBER, 0, 6,"-5.1"));
		 list.add(new Token(Token.TokenType.NUMBER, 0, 7,"6.2"));
		 list.add(new Token(Token.TokenType.NUMBER, 0, 8,"-2.1"));
		 parser = new Parser(list);
		 result = parser.Statement();
		 assertEquals("DATA \"a\" \"bc\" 5 2 -5.1 6.2 -2.1 ",result.toString());
		 
		
	}
	
	@Test
	void testStringList()
	{
		 list.add(new Token(Token.TokenType.STRINGLITERAL, 0, 1,"a"));
		 list.add(new Token(Token.TokenType.STRINGLITERAL, 0, 2,"bc"));
		 Parser parser = new Parser(list);
		 LinkedList<StringNode> result = parser.StringList();
		 assertEquals("[\"a\", \"bc\"]",result.toString());
		 
		 list.add(new Token(Token.TokenType.STRINGLITERAL, 0, 1,"a"));
		 parser = new Parser(list);
		 result = parser.StringList();
		 assertEquals("[\"a\"]",result.toString());
		 
		 list.add(new Token(Token.TokenType.STRINGLITERAL, 0, 1,"a"));
		 list.add(new Token(Token.TokenType.STRINGLITERAL, 0, 2,"hello world"));
		 parser = new Parser(list);
		 result = parser.StringList();
		 assertEquals("[\"a\", \"hello world\"]",result.toString());
		 
		 list.add(new Token(Token.TokenType.STRINGLITERAL, 0, 1,"a"));
		 list.add(new Token(Token.TokenType.STRINGLITERAL, 0, 2,"hello world"));
		 list.add(new Token(Token.TokenType.STRINGLITERAL, 0, 2,"hello"));
		 parser = new Parser(list);
		 result = parser.StringList();
		 assertEquals("[\"a\", \"hello world\", \"hello\"]",result.toString());
	}
	
	@Test
	void testIntegerList()
	{
		 list.add(new Token(Token.TokenType.NUMBER, 0, 1,"1"));
		 list.add(new Token(Token.TokenType.NUMBER, 0, 2,"2"));
		 Parser parser = new Parser(list);
		 LinkedList<IntegerNode> result = parser.IntegerList();
		 assertEquals("[1, 2]",result.toString());
		 
		 list.add(new Token(Token.TokenType.NUMBER, 0, 1,"1"));
		 list.add(new Token(Token.TokenType.NUMBER, 0, 2,"22"));
		 parser = new Parser(list);
		 result = parser.IntegerList();
		 assertEquals("[1, 22]",result.toString());
		 
		 list.add(new Token(Token.TokenType.NUMBER, 0, 1,"1"));
		 list.add(new Token(Token.TokenType.NUMBER, 0, 2,"22"));
		 list.add(new Token(Token.TokenType.NUMBER, 0, 2,"-123"));
		 parser = new Parser(list);
		 result = parser.IntegerList();
		 assertEquals("[1, 22, -123]",result.toString());
		 
		
	}
	@Test
	void testFloatList()
	{
		list.add(new Token(Token.TokenType.NUMBER, 0, 1,"1.0"));
		 list.add(new Token(Token.TokenType.NUMBER, 0, 2,"2.0"));
		 Parser parser = new Parser(list);
		 LinkedList<FloatNode> result = parser.FloatList();
		 assertEquals("[1.0, 2.0]",result.toString());
		 
		 list.add(new Token(Token.TokenType.NUMBER, 0, 1,"1.2"));
		 list.add(new Token(Token.TokenType.NUMBER, 0, 2,"22.3"));
		 parser = new Parser(list);
		 result = parser.FloatList();
		 assertEquals("[1.2, 22.3]",result.toString());
		 
		 list.add(new Token(Token.TokenType.NUMBER, 0, 1,"1.0"));
		 list.add(new Token(Token.TokenType.NUMBER, 0, 2,"22.5"));
		 list.add(new Token(Token.TokenType.NUMBER, 0, 2,"-123.7"));
		 parser = new Parser(list);
		 result = parser.FloatList();
		 assertEquals("[1.0, 22.5, -123.7]",result.toString());
	}
	
	@Test
	void testinputStatement()
	{
		list.add(new Token(Token.TokenType.Input, 0, 1));
		list.add(new Token(Token.TokenType.STRINGLITERAL, 0, 2,"a"));
		list.add(new Token(Token.TokenType.WORD, 0, 3,"a"));
		Parser parser = new Parser(list);
		Node result = parser.Statement();
		assertEquals("INPUT \"a\",a",result.toString());
		
		list.add(new Token(Token.TokenType.Input, 0, 1));
		list.add(new Token(Token.TokenType.STRINGLITERAL, 0, 2,"hello world"));
		list.add(new Token(Token.TokenType.WORD, 0, 3,"a"));
		list.add(new Token(Token.TokenType.WORD, 0, 4,"ab"));
		parser = new Parser(list);
		result = parser.Statement();
		assertEquals("INPUT \"hello world\",a,ab",result.toString());
		
		list.add(new Token(Token.TokenType.Input, 0, 1));
		list.add(new Token(Token.TokenType.WORD, 0, 2,"hello"));
		list.add(new Token(Token.TokenType.WORD, 0, 3,"a"));
		list.add(new Token(Token.TokenType.WORD, 0, 4,"ab"));
		parser = new Parser(list);
		result = parser.Statement();
		assertEquals("INPUT hello,a,ab",result.toString());
		
		list.add(new Token(Token.TokenType.Input, 0, 1));
		list.add(new Token(Token.TokenType.STRINGLITERAL, 0, 2,"hello world"));
		list.add(new Token(Token.TokenType.WORD, 0, 3,"a"));
		list.add(new Token(Token.TokenType.WORD, 0, 4,"ab"));
		list.add(new Token(Token.TokenType.WORD, 0, 5,"hello"));
		parser = new Parser(list);
		result = parser.Statement();
		assertEquals("INPUT \"hello world\",a,ab,hello",result.toString());
	}
	
	@Test
	void testLabeledStatementNode()
	{
		list.add(new Token(Token.TokenType.LABEL, 0, 1,"FtoC"));
		 list.add(new Token(Token.TokenType.WORD, 0, 2, "a"));
		 list.add(new Token(Token.TokenType.EQUALS, 0, 3));
		 list.add(new Token(Token.TokenType.WORD, 0, 4, "b"));
		 list.add(new Token(Token.TokenType.TIMES, 0, 5));
		 list.add(new Token(Token.TokenType.NUMBER, 0, 6,"2"));
		 Parser parser = new Parser(list);
		 Node result = parser.Statement();
		 LabeledStatementNode statementnode = (LabeledStatementNode) result;
		 assertEquals("FtoC:a=b*2",statementnode.toString());		
		 
		 list.add(new Token(Token.TokenType.LABEL, 0, 1,"FtoC"));
		 list.add(new Token(Token.TokenType.Input, 0, 1));
		 list.add(new Token(Token.TokenType.STRINGLITERAL, 0, 2,"a"));
		 list.add(new Token(Token.TokenType.WORD, 0, 3,"a"));
		 parser = new Parser(list);
		 result = parser.Statement();
		 assertEquals("FtoC:INPUT \"a\",a",result.toString());
		 
		 list.add(new Token(Token.TokenType.LABEL, 0, 1,"FtoC"));
		 list.add(new Token(Token.TokenType.Data, 0, 1));
		 list.add(new Token(Token.TokenType.STRINGLITERAL, 0, 2,"a"));
		 list.add(new Token(Token.TokenType.NUMBER, 0, 3,"5"));
 		 list.add(new Token(Token.TokenType.NUMBER, 0, 4,"-5.1"));
		 parser = new Parser(list);
		 result = parser.Statement();
		 assertEquals("FtoC:DATA \"a\" 5 -5.1 ",result.toString());
		 
		 list.add(new Token(Token.TokenType.LABEL, 0, 1,"FtoC"));
		 list.add(new Token(Token.TokenType.Read, 0, 1));
		 list.add(new Token(Token.TokenType.WORD, 0, 2,"a"));
		 list.add(new Token(Token.TokenType.WORD, 0, 3,"y"));
		 parser = new Parser(list);
		 result = parser.Statement();
		 assertEquals("FtoC:READ a y ",result.toString());
	}
	
	@Test
	void testGosubStatement()
	{
		 list.add(new Token(Token.TokenType.Gosub, 0, 1));
		 list.add(new Token(Token.TokenType.WORD, 0, 2, "a"));
		 Parser parser = new Parser(list);
		 Node result = parser.Statement();
		 assertEquals("GOSUB a",result.toString());		
		 
		 list.add(new Token(Token.TokenType.Gosub, 0, 1));
		 list.add(new Token(Token.TokenType.WORD, 0, 2, "FtoC"));
		 parser = new Parser(list);
		 result = parser.Statement();
		 assertEquals("GOSUB FtoC",result.toString());
		 
		 list.add(new Token(Token.TokenType.Gosub, 0, 1));
		 list.add(new Token(Token.TokenType.WORD, 0, 2,"Parser1"));
		 parser = new Parser(list);
		 result = parser.Statement();
		 assertEquals("GOSUB Parser1",result.toString());

	}
	
	@Test
	void testReturnStatement()
	{
		 list.add(new Token(Token.TokenType.Return, 0, 1));
		 Parser parser = new Parser(list);
		 Node result = parser.Statement();
		 assertEquals("RETURN",result.toString());		
	}
	
	@Test
	void testEndStatement()
	{
		 list.add(new Token(Token.TokenType.End, 0, 1));
		 Parser parser = new Parser(list);
		 Node result = parser.Statement();
		 assertEquals("END",result.toString());		
	}
	
	@Test
	void testForstatement()
	{
		 list.add(new Token(Token.TokenType.For, 0, 1));
		 list.add(new Token(Token.TokenType.WORD, 0, 2, "A"));
		 list.add(new Token(Token.TokenType.EQUALS, 0, 3));
		 list.add(new Token(Token.TokenType.NUMBER, 0, 4, "2"));
		 list.add(new Token(Token.TokenType.To, 0, 5));
		 list.add(new Token(Token.TokenType.NUMBER, 0, 6, "10"));
		 Parser parser = new Parser(list);
		 Node result = parser.Statement();
		 assertEquals("FOR A=2to 10STEP 1",result.toString());		
		 
		 list.add(new Token(Token.TokenType.For, 0, 1));
		 list.add(new Token(Token.TokenType.WORD, 0, 2, "A"));
		 list.add(new Token(Token.TokenType.EQUALS, 0, 3));
		 list.add(new Token(Token.TokenType.NUMBER, 0, 4, "2"));
		 list.add(new Token(Token.TokenType.To, 0, 5));
		 list.add(new Token(Token.TokenType.NUMBER, 0, 6, "10"));
		 list.add(new Token(Token.TokenType.Step, 0, 7));
		 list.add(new Token(Token.TokenType.NUMBER, 0, 6, "3"));
		 parser = new Parser(list);
		 result = parser.Statement();
		 assertEquals("FOR A=2to 10STEP 3",result.toString());
		 
		 list.add(new Token(Token.TokenType.For, 0, 1));
		 list.add(new Token(Token.TokenType.WORD, 0, 2, "x"));
		 list.add(new Token(Token.TokenType.EQUALS, 0, 3));
		 list.add(new Token(Token.TokenType.NUMBER, 0, 4, "5"));
		 list.add(new Token(Token.TokenType.To, 0, 5));
		 list.add(new Token(Token.TokenType.NUMBER, 0, 6, "24"));
		 list.add(new Token(Token.TokenType.Step, 0, 7));
		 list.add(new Token(Token.TokenType.NUMBER, 0, 6, "1"));
		 parser = new Parser(list);
		 result = parser.Statement();
		 assertEquals("FOR x=5to 24STEP 1",result.toString());

	}
	
	@Test
	void testNextstatement()
	{
		 list.add(new Token(Token.TokenType.Next, 0, 1));
		 list.add(new Token(Token.TokenType.WORD, 0, 2, "A"));
		 Parser parser = new Parser(list);
		 Node result = parser.Statement();
		 assertEquals("NEXT A",result.toString());		
		 
		 list.add(new Token(Token.TokenType.Next, 0, 1));
		 list.add(new Token(Token.TokenType.WORD, 0, 2, "number"));
		 parser = new Parser(list);
		 result = parser.Statement();
		 assertEquals("NEXT number",result.toString());		 

	}
	
	@Test
	void testIFstatement()
	{
		 list.add(new Token(Token.TokenType.If, 0, 1));
		 list.add(new Token(Token.TokenType.WORD, 0, 2, "x"));
		 list.add(new Token(Token.TokenType.LT, 0, 2,"<"));
		 list.add(new Token(Token.TokenType.NUMBER, 0, 2, "5"));
		 list.add(new Token(Token.TokenType.Then, 0, 2));
		 list.add(new Token(Token.TokenType.WORD, 0, 2, "xIsSmall"));
		 Parser parser = new Parser(list);
		 Node result = parser.Statement();
		 assertEquals("IF Booleanexpression(x<5) THEN xIsSmall",result.toString());		
		 
		 list.add(new Token(Token.TokenType.If, 0, 1));
		 list.add(new Token(Token.TokenType.WORD, 0, 2, "x"));
		 list.add(new Token(Token.TokenType.GT, 0, 2,">"));
		 list.add(new Token(Token.TokenType.NUMBER, 0, 2, "5"));
		 list.add(new Token(Token.TokenType.Then, 0, 2));
		 list.add(new Token(Token.TokenType.WORD, 0, 2, "xIsSmall"));
		 parser = new Parser(list);
		 result = parser.Statement();
		 assertEquals("IF Booleanexpression(x>5) THEN xIsSmall",result.toString());	
		 
		 list.add(new Token(Token.TokenType.If, 0, 1));
		 list.add(new Token(Token.TokenType.WORD, 0, 2, "x"));
		 list.add(new Token(Token.TokenType.EQUALS, 0, 2,"="));
		 list.add(new Token(Token.TokenType.NUMBER, 0, 2, "5"));
		 list.add(new Token(Token.TokenType.Then, 0, 2));
		 list.add(new Token(Token.TokenType.WORD, 0, 2, "xIsSmall"));
		 parser = new Parser(list);
		 result = parser.Statement();
		 assertEquals("IF Booleanexpression(x=5) THEN xIsSmall",result.toString());
		 
		 list.add(new Token(Token.TokenType.If, 0, 1));
		 list.add(new Token(Token.TokenType.WORD, 0, 2, "y"));
		 list.add(new Token(Token.TokenType.LTE, 0, 2,"<="));
		 list.add(new Token(Token.TokenType.NUMBER, 0, 2, "10"));
		 list.add(new Token(Token.TokenType.Then, 0, 2));
		 list.add(new Token(Token.TokenType.WORD, 0, 2, "xIsSmall"));
		 parser = new Parser(list);
		 result = parser.Statement();
		 assertEquals("IF Booleanexpression(y<=10) THEN xIsSmall",result.toString());

	}
	
	@Test
	void testBooleanExpression()
	{
		 list.add(new Token(Token.TokenType.WORD, 0, 2, "x"));
		 list.add(new Token(Token.TokenType.LT, 0, 2,"<"));
		 list.add(new Token(Token.TokenType.NUMBER, 0, 2, "5"));
		 Parser parser = new Parser(list);
		 Node result = parser.Booleanexpression();
		 assertEquals("Booleanexpression(x<5)",result.toString());		
		 
		 list.add(new Token(Token.TokenType.WORD, 0, 2, "x"));
		 list.add(new Token(Token.TokenType.GT, 0, 2,">"));
		 list.add(new Token(Token.TokenType.NUMBER, 0, 2, "5"));
		 parser = new Parser(list);
		 result = parser.Booleanexpression();
		 assertEquals("Booleanexpression(x>5)",result.toString());	
		 
		 list.add(new Token(Token.TokenType.WORD, 0, 2, "x"));
		 list.add(new Token(Token.TokenType.EQUALS, 0, 2,"="));
		 list.add(new Token(Token.TokenType.NUMBER, 0, 2, "5"));
		 parser = new Parser(list);
		 result = parser.Booleanexpression();
		 assertEquals("Booleanexpression(x=5)",result.toString());	
		 
		 list.add(new Token(Token.TokenType.WORD, 0, 2, "y"));
		 list.add(new Token(Token.TokenType.LTE, 0, 2,"<="));
		 list.add(new Token(Token.TokenType.NUMBER, 0, 2, "10"));
		 parser = new Parser(list);
		 result = parser.Booleanexpression();
		 assertEquals("Booleanexpression(y<=10)",result.toString());	
		 
		 list.add(new Token(Token.TokenType.WORD, 0, 2, "y"));
		 list.add(new Token(Token.TokenType.GTE, 0, 2,">="));
		 list.add(new Token(Token.TokenType.NUMBER, 0, 2, "10"));
		 parser = new Parser(list);
		 result = parser.Booleanexpression();
		 assertEquals("Booleanexpression(y>=10)",result.toString());
		 
		 list.add(new Token(Token.TokenType.WORD, 0, 2, "y"));
		 list.add(new Token(Token.TokenType.NOTEQUALS, 0, 2,"<>"));
		 list.add(new Token(Token.TokenType.NUMBER, 0, 2, "10"));
		 parser = new Parser(list);
		 result = parser.Booleanexpression();
		 assertEquals("Booleanexpression(y<>10)",result.toString());
		 
		 list.add(new Token(Token.TokenType.WORD, 0, 2, "x"));
		 list.add(new Token(Token.TokenType.TIMES, 0, 2));
		 list.add(new Token(Token.TokenType.NUMBER, 0, 2, "5"));
		 list.add(new Token(Token.TokenType.EQUALS, 0, 2,"="));
		 list.add(new Token(Token.TokenType.NUMBER, 0, 2, "5"));
		 list.add(new Token(Token.TokenType.TIMES, 0, 2));
		 list.add(new Token(Token.TokenType.NUMBER, 0, 2, "4"));
		 
		 parser = new Parser(list);
		 result = parser.Booleanexpression();
		 assertEquals("Booleanexpression(x*5=5*4)",result.toString());	
		 
		 list.add(new Token(Token.TokenType.WORD, 0, 2, "x"));
		 list.add(new Token(Token.TokenType.TIMES, 0, 2));
		 list.add(new Token(Token.TokenType.WORD, 0, 2, "y"));
		 list.add(new Token(Token.TokenType.NOTEQUALS, 0, 2,"<>"));
		 list.add(new Token(Token.TokenType.WORD, 0, 2, "a"));
		 list.add(new Token(Token.TokenType.TIMES, 0, 2));
		 list.add(new Token(Token.TokenType.WORD, 0, 2, "b"));
		 
		 parser = new Parser(list);
		 result = parser.Booleanexpression();
		 assertEquals("Booleanexpression(x*y<>a*b)",result.toString());

	}
	
	@Test
	void testWhilestatement()
	{
		 list.add(new Token(Token.TokenType.While, 0, 1));
		 list.add(new Token(Token.TokenType.WORD, 0, 2, "x"));
		 list.add(new Token(Token.TokenType.LT, 0, 2,"<"));
		 list.add(new Token(Token.TokenType.NUMBER, 0, 2, "5"));
		 list.add(new Token(Token.TokenType.WORD, 0, 2, "endWhileLabel"));
		 Parser parser = new Parser(list);
		 Node result = parser.Statement();
		 assertEquals("WHILE Booleanexpression(x<5) endWhileLabel",result.toString());		
		 
		 list.add(new Token(Token.TokenType.While, 0, 1));
		 list.add(new Token(Token.TokenType.WORD, 0, 2, "x"));
		 list.add(new Token(Token.TokenType.GT, 0, 2,">"));
		 list.add(new Token(Token.TokenType.NUMBER, 0, 2, "15"));
		 list.add(new Token(Token.TokenType.WORD, 0, 2, "endWhileLabel"));
		 parser = new Parser(list);
		 result = parser.Statement();
		 assertEquals("WHILE Booleanexpression(x>15) endWhileLabel",result.toString());	
		 
		 list.add(new Token(Token.TokenType.While, 0, 1));
		 list.add(new Token(Token.TokenType.WORD, 0, 2, "x"));
		 list.add(new Token(Token.TokenType.EQUALS, 0, 2,"="));
		 list.add(new Token(Token.TokenType.NUMBER, 0, 2, "5"));
		 list.add(new Token(Token.TokenType.WORD, 0, 2, "endWhileLabel"));
		 parser = new Parser(list);
		 result = parser.Statement();
		 assertEquals("WHILE Booleanexpression(x=5) endWhileLabel",result.toString());
		 

	}
	
	@Test
	void testFunctionNode()
	{
		 list.add(new Token(Token.TokenType.Function, 0, 1));
		 list.add(new Token(Token.TokenType.WORD, 0, 2, "a"));
		 Parser parser = new Parser(list);
		 Node result = parser.Statement();
		 assertEquals("FANCTION a()",result.toString());		
		 
		 list.add(new Token(Token.TokenType.Function, 0, 1));
		 list.add(new Token(Token.TokenType.WORD, 0, 2, "x"));
		 list.add(new Token(Token.TokenType.WORD, 0, 2, "FTOC"));
		 parser = new Parser(list);
		 result = parser.Statement();
		 assertEquals("FANCTION x(FTOC)",result.toString());	
		 
		 list.add(new Token(Token.TokenType.Function, 0, 1));
		 list.add(new Token(Token.TokenType.WORD, 0, 2, "x"));
		 list.add(new Token(Token.TokenType.NUMBER, 0, 2, "2"));
		 parser = new Parser(list);
		 result = parser.Statement();
		 assertEquals("FANCTION x(2)",result.toString());
		 
		 list.add(new Token(Token.TokenType.Function, 0, 1));
		 list.add(new Token(Token.TokenType.WORD, 0, 2, "x"));
		 list.add(new Token(Token.TokenType.NUMBER, 0, 2, "10"));
		 list.add(new Token(Token.TokenType.PLUS, 0, 2));
		 list.add(new Token(Token.TokenType.WORD, 0, 2, "y"));
		 parser = new Parser(list);
		 result = parser.Statement();
		 assertEquals("FANCTION x(10+y)",result.toString());	
		 
		 list.add(new Token(Token.TokenType.Function, 0, 1));
		 list.add(new Token(Token.TokenType.ADD, 0, 2));
		 list.add(new Token(Token.TokenType.NUMBER, 0, 2, "10"));
		 list.add(new Token(Token.TokenType.NUMBER, 0, 2, "2"));
		 parser = new Parser(list);
		 result = parser.Statement();
		 assertEquals("FANCTION ADD(10,2)",result.toString());
		 
		 list.add(new Token(Token.TokenType.Function, 0, 1));
		 list.add(new Token(Token.TokenType.SUBTRACT, 0, 2));
		 list.add(new Token(Token.TokenType.NUMBER, 0, 2, "10"));
		 list.add(new Token(Token.TokenType.NUMBER, 0, 2, "2"));
		 parser = new Parser(list);
		 result = parser.Statement();
		 assertEquals("FANCTION SUBTRACT(10,2)",result.toString());
		 

	}
	
	@Test
	void testparameterList()
	{
		 list.add(new Token(Token.TokenType.WORD, 0, 2, "x"));
		 list.add(new Token(Token.TokenType.NUMBER, 0, 2, "10"));
		 list.add(new Token(Token.TokenType.PLUS, 0, 2));
		 list.add(new Token(Token.TokenType.WORD, 0, 2, "y"));
		 Parser parser = new Parser(list);
		 LinkedList<Node> result = parser.parameterList();
		 assertEquals("[x, 10+y]",result.toString());
		 

		 list.add(new Token(Token.TokenType.STRINGLITERAL, 0, 3, "abc"));
		 list.add(new Token(Token.TokenType.NUMBER, 0, 2, "10"));
		 list.add(new Token(Token.TokenType.PLUS, 0, 2));
		 list.add(new Token(Token.TokenType.WORD, 0, 2, "y"));
		 parser = new Parser(list);
		 result = parser.parameterList();
		 assertEquals("[\"abc\", 10+y]",result.toString());
		 
		 list.add(new Token(Token.TokenType.NUMBER, 0, 1,"1.0"));
		 list.add(new Token(Token.TokenType.NUMBER, 0, 2,"22.5"));
		 list.add(new Token(Token.TokenType.NUMBER, 0, 2,"-123.7"));
		 parser = new Parser(list);
		 result = parser.parameterList();
		 assertEquals("[1.0, 22.5, -123.7]",result.toString());
		 
		 list.add(new Token(Token.TokenType.STRINGLITERAL, 0, 3, "abc"));
		 list.add(new Token(Token.TokenType.WORD, 0, 2, "word"));
		 list.add(new Token(Token.TokenType.NUMBER, 0, 2, "10"));
		 list.add(new Token(Token.TokenType.PLUS, 0, 2));
		 list.add(new Token(Token.TokenType.WORD, 0, 2, "y"));
		 parser = new Parser(list);
		 result = parser.parameterList();
		 assertEquals("[\"abc\", word, 10+y]",result.toString());
		 
		 
	}
	
}
