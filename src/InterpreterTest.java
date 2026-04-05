import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;

import org.junit.jupiter.api.Test;

class InterpreterTest 
{
	LinkedList<Token> list = new LinkedList<Token>();
	
	//@Test
//	void testAcceptSeperators()
//	{
//		list.add(new Token(Token.TokenType.NUMBER, 0, 1,"3"));
//		list.add(new Token(Token.TokenType.PLUS, 0, 2));
//		list.add(new Token(Token.TokenType.NUMBER, 0, 3,"5"));
//		Interpreter interoreter = new Interpreter(list);
//		HashMap<String, LabeledStatementNode> result = interoreter.bulidLableMap();
//		assertEquals("Factor(3)+Factor(5)",result.toString());
//	}
	
	@Test
	void testleft()
	{
		String result = Interpreter.left("helloworld",5);
		assertEquals("hello",result.toString());
		
		result = Interpreter.left("albany",4);
		assertEquals("alba",result.toString());
		
		result = Interpreter.left("albany",2);
		assertEquals("al",result.toString());
		
		result = Interpreter.left("al",3);
		assertEquals(null,result);
	}
	
	@Test
	void testright()
	{
		String result = Interpreter.right("helloworld",5);
		assertEquals("world",result.toString());
		
		result = Interpreter.right("albany",4);
		assertEquals("bany",result.toString());
		
		result = Interpreter.right("albany",2);
		assertEquals("ny",result.toString());
		
		result = Interpreter.right("al",3);
		assertEquals(null,result);
	}
	
	@Test
	void testmid()
	{
		String result = Interpreter.mid("helloworld",0,5);
		assertEquals("hello",result.toString());
		
		result = Interpreter.mid("albany",2,2);
		assertEquals("ba",result.toString());
		
		result = Interpreter.mid("albany",3,2);
		assertEquals("an",result.toString());
		
		result = Interpreter.mid("albany",1,4);
		assertEquals("lban",result.toString());
		
		result = Interpreter.mid("al",1,2);
		assertEquals(null,result);
	}
	
	@Test
	void testnum1()
	{
		String result = Interpreter.integerTostring(12);
		assertEquals("12",result.toString());
		
		result = Interpreter.integerTostring(-1);
		assertEquals("-1",result.toString());
		
		result = Interpreter.integerTostring(1234);
		assertEquals("1234",result.toString());
	}
	
	@Test
	void testfloatTostring()
	{
		String result = Interpreter.floatTostring((float) 12.2);
		assertEquals("12.2",result.toString());
		
		result = Interpreter.floatTostring((float) 12.23);
		assertEquals("12.23",result.toString());
		
		result = Interpreter.floatTostring((float) -12.2);
		assertEquals("-12.2",result.toString());
	}
	
	@Test
	void teststringTointeger()
	{
		Integer result = Interpreter.stringTointeger("12");
		assertEquals("12",result.toString());
		
		result = Interpreter.stringTointeger("-5");
		assertEquals("-5",result.toString());
		
//		result = Interpreter.stringTointeger("a");
//		assertEquals(null,result);
	}

	@Test
	void teststringTofloat()
	{
		Float result = Interpreter.stringTofloat("12.2");
		assertEquals("12.2",result.toString());
		
		result = Interpreter.stringTofloat("-1.2");
		assertEquals("-1.2",result.toString());
		
//		result = Interpreter.stringTofloat("a");
//		assertEquals(null,result);
	}
	
	@Test
	void testsearchforDataStatements()
	{
		list.add(new Token(Token.TokenType.Data, 0, 1));
		list.add(new Token(Token.TokenType.STRINGLITERAL, 0, 2,"a"));
		list.add(new Token(Token.TokenType.NUMBER, 0, 3,"5"));
		list.add(new Token(Token.TokenType.NUMBER, 0, 4,"5.1"));
		list.add(new Token(Token.TokenType.WORD, 0, 1,"x"));
		list.add(new Token(Token.TokenType.EQUALS, 0, 2));
		list.add(new Token(Token.TokenType.NUMBER, 0, 3,"5"));
		Interpreter interoreter = new Interpreter(list,false);
		LinkedList<Node> result = interoreter.searchforDataStatements();
		assertEquals("[\"a\", 5, 5.1]",result.toString());
		
		
		list.add(new Token(Token.TokenType.WORD, 0, 1,"x"));
		list.add(new Token(Token.TokenType.EQUALS, 0, 2));
		list.add(new Token(Token.TokenType.NUMBER, 0, 3,"5"));
		list.add(new Token(Token.TokenType.Data, 0, 1));
		list.add(new Token(Token.TokenType.STRINGLITERAL, 0, 2,"a"));
		list.add(new Token(Token.TokenType.NUMBER, 0, 3,"5"));
		list.add(new Token(Token.TokenType.NUMBER, 0, 4,"5.1"));
		interoreter = new Interpreter(list,false);
		result = interoreter.searchforDataStatements();
		assertEquals("[\"a\", 5, 5.1]",result.toString());
		
		list.add(new Token(Token.TokenType.Data, 0, 1));
		list.add(new Token(Token.TokenType.STRINGLITERAL, 0, 2,"abc"));
		list.add(new Token(Token.TokenType.NUMBER, 0, 3,"23"));
		list.add(new Token(Token.TokenType.NUMBER, 0, 4,"5.7"));
		list.add(new Token(Token.TokenType.WORD, 0, 1,"x"));
		list.add(new Token(Token.TokenType.EQUALS, 0, 2));
		list.add(new Token(Token.TokenType.NUMBER, 0, 3,"5"));
		list.add(new Token(Token.TokenType.Data, 0, 1));
		list.add(new Token(Token.TokenType.STRINGLITERAL, 0, 2,"a"));
		list.add(new Token(Token.TokenType.NUMBER, 0, 3,"5"));
		list.add(new Token(Token.TokenType.NUMBER, 0, 4,"5.1"));
		interoreter = new Interpreter(list,false);
		result = interoreter.searchforDataStatements();
		assertEquals("[\"abc\", 23, 5.7, \"a\", 5, 5.1]",result.toString());

	}
	
	
	@Test
	void testbulidLableMap()
	{
		list.add(new Token(Token.TokenType.LABEL, 0, 1,"FtoC"));
		list.add(new Token(Token.TokenType.WORD, 0, 2, "a"));
		list.add(new Token(Token.TokenType.EQUALS, 0, 3));
		list.add(new Token(Token.TokenType.WORD, 0, 4, "b"));
		list.add(new Token(Token.TokenType.TIMES, 0, 5));
		list.add(new Token(Token.TokenType.NUMBER, 0, 6,"2"));
		list.add(new Token(Token.TokenType.Data, 0, 1));
		list.add(new Token(Token.TokenType.STRINGLITERAL, 0, 2,"a"));
		list.add(new Token(Token.TokenType.NUMBER, 0, 3,"5"));
		list.add(new Token(Token.TokenType.NUMBER, 0, 4,"5.1"));
		list.add(new Token(Token.TokenType.WORD, 0, 1,"x"));
		list.add(new Token(Token.TokenType.EQUALS, 0, 2));
		list.add(new Token(Token.TokenType.NUMBER, 0, 3,"5"));
		Interpreter interoreter = new Interpreter(list,false);
		HashMap<String, LabeledStatementNode> result = interoreter.bulidLableMap();
		assertEquals("{FtoC=FtoC:a=b*2}",result.toString());
		
		
		list.add(new Token(Token.TokenType.WORD, 0, 1,"x"));
		list.add(new Token(Token.TokenType.EQUALS, 0, 2));
		list.add(new Token(Token.TokenType.NUMBER, 0, 3,"5"));
		list.add(new Token(Token.TokenType.Data, 0, 1));
		list.add(new Token(Token.TokenType.STRINGLITERAL, 0, 2,"a"));
		list.add(new Token(Token.TokenType.NUMBER, 0, 3,"5"));
		list.add(new Token(Token.TokenType.NUMBER, 0, 4,"5.1"));
		list.add(new Token(Token.TokenType.LABEL, 0, 1,"FtoC"));
		list.add(new Token(Token.TokenType.WORD, 0, 2, "a"));
		list.add(new Token(Token.TokenType.EQUALS, 0, 3));
		list.add(new Token(Token.TokenType.WORD, 0, 4, "b"));
		list.add(new Token(Token.TokenType.PLUS, 0, 5));
		list.add(new Token(Token.TokenType.NUMBER, 0, 6,"2"));
		interoreter = new Interpreter(list,false);
		result = interoreter.bulidLableMap();
		assertEquals("{FtoC=FtoC:a=b+2}",result.toString());
		
		 list.add(new Token(Token.TokenType.LABEL, 0, 1,"F"));
		 list.add(new Token(Token.TokenType.Input, 0, 1));
		 list.add(new Token(Token.TokenType.STRINGLITERAL, 0, 2,"B$"));
		 list.add(new Token(Token.TokenType.WORD, 0, 3,"e%"));
		interoreter = new Interpreter(list,false);
		result = interoreter.bulidLableMap();
		assertEquals("{F=F:INPUT \"B$\",e%}",result.toString());

	}
	
	@Test
	void testevaluateInt()
	{
		list.add(new Token(Token.TokenType.WORD, 0, 1, "a"));
		Interpreter interpreter = new Interpreter(list,false);
		Parser parser = new Parser(list);
		Node AST = parser.factor();
		interpreter.setIntergerVariable("a", 2);
		int reasult = interpreter.evaluateInt(AST);
		assertEquals(2,reasult);
		
		// a+5 (a = 2)
		list.add(new Token(Token.TokenType.WORD, 0, 1, "a"));
		list.add(new Token(Token.TokenType.PLUS, 0, 2));
		list.add(new Token(Token.TokenType.NUMBER, 0, 3,"5"));
		interpreter = new Interpreter(list,false);
		interpreter.setIntergerVariable("a", 2);
		parser = new Parser(list);
		AST = parser.expression();
		reasult = interpreter.evaluateInt(AST);
		assertEquals(7,reasult);
		
		// 3+5 
		list.add(new Token(Token.TokenType.NUMBER, 0, 1, "3"));
		list.add(new Token(Token.TokenType.PLUS, 0, 2));
		list.add(new Token(Token.TokenType.NUMBER, 0, 3,"5"));
		interpreter = new Interpreter(list,false);
		parser = new Parser(list);
		AST = parser.expression();
		reasult = interpreter.evaluateInt(AST);
		assertEquals(8,reasult);
		
		// 5/2 
		list.add(new Token(Token.TokenType.NUMBER, 0, 1, "5"));
		list.add(new Token(Token.TokenType.DIVIDE, 0, 2));
		list.add(new Token(Token.TokenType.NUMBER, 0, 3,"2"));
		interpreter = new Interpreter(list,false);
		parser = new Parser(list);
		AST = parser.expression();
		reasult = interpreter.evaluateInt(AST);
		assertEquals(2.0,reasult);
		
		//3
		list.add(new Token(Token.TokenType.NUMBER, 0, 1, "3"));
		interpreter = new Interpreter(list,false);
		parser = new Parser(list);
		AST = parser.factor();
		reasult = interpreter.evaluateInt(AST);
		assertEquals(3,reasult);
		
		
		// function RANDOM()
		list.add(new Token(Token.TokenType.NUMBER, 0, 1, "0"));
		list.add(new Token(Token.TokenType.TIMES, 0, 2));
		list.add(new Token(Token.TokenType.Function, 0, 3));
		list.add(new Token(Token.TokenType.WORD, 0, 4,"RANDOM"));
		interpreter = new Interpreter(list,false);
		parser = new Parser(list);
		AST = parser.expression();
		reasult = interpreter.evaluateInt(AST);
		assertEquals(0,reasult);
		
		// function stringTointeger
		list.add(new Token(Token.TokenType.NUMBER, 0, 1, "1"));
		list.add(new Token(Token.TokenType.PLUS, 0, 2));
		list.add(new Token(Token.TokenType.Function, 0, 3));
		list.add(new Token(Token.TokenType.WORD, 0, 4,"stringTointeger"));
		list.add(new Token(Token.TokenType.WORD, 0, 5,"123"));
		interpreter = new Interpreter(list,false);
		parser = new Parser(list);
		AST = parser.expression();
		reasult = interpreter.evaluateInt(AST);
		assertEquals(124,reasult);
		
		// function stringTointeger
		list.add(new Token(Token.TokenType.Function, 0, 3));
		list.add(new Token(Token.TokenType.WORD, 0, 4,"stringTointeger"));
		list.add(new Token(Token.TokenType.WORD, 0, 5,"1"));
		interpreter = new Interpreter(list,false);
		parser = new Parser(list);
		AST = parser.expression();
		reasult = interpreter.evaluateInt(AST);
		assertEquals(1,reasult);

	}
	
	@Test
	void testevaluateFloat()
	{
		list.add(new Token(Token.TokenType.WORD, 0, 1, "a"));
		Interpreter interpreter = new Interpreter(list,false);
		Parser parser = new Parser(list);
		Node AST = parser.factor();
		interpreter.setFloatVariable("a", (float)2.0);
		float reasult = interpreter.evaluateFloat(AST);
		assertEquals(2.0,reasult);
		
		// a+5.0 (a = 2.0)
		list.add(new Token(Token.TokenType.WORD, 0, 1, "a"));
		list.add(new Token(Token.TokenType.PLUS, 0, 2));
		list.add(new Token(Token.TokenType.NUMBER, 0, 3,"5.0"));
		interpreter = new Interpreter(list,false);
		parser = new Parser(list);
		AST = parser.expression();
		interpreter.setFloatVariable("a", (float)2.0);
		reasult = interpreter.evaluateFloat(AST);
		assertEquals(7.0,reasult);
		
		// 3.5+5.5 
		list.add(new Token(Token.TokenType.NUMBER, 0, 1, "3.5"));
		list.add(new Token(Token.TokenType.PLUS, 0, 2));
		list.add(new Token(Token.TokenType.NUMBER, 0, 3,"5.5"));
		interpreter = new Interpreter(list,false);
		parser = new Parser(list);
		AST = parser.expression();
		reasult = interpreter.evaluateFloat(AST);
		assertEquals(9.0,reasult);
		// 5.0/2.0 
		list.add(new Token(Token.TokenType.NUMBER, 0, 1, "5.0"));
		list.add(new Token(Token.TokenType.DIVIDE, 0, 2));
		list.add(new Token(Token.TokenType.NUMBER, 0, 3,"2.0"));
		interpreter = new Interpreter(list,false);
		parser = new Parser(list);
		AST = parser.expression();
		reasult = interpreter.evaluateFloat(AST);
		assertEquals(2.5,reasult);
		
		//3.5
		list.add(new Token(Token.TokenType.NUMBER, 0, 1, "3.5"));
		interpreter = new Interpreter(list,false);
		parser = new Parser(list);
		AST = parser.factor();
		reasult = interpreter.evaluateFloat(AST);
		assertEquals(3.5,reasult);
		
		
		// function stringTofloat
		list.add(new Token(Token.TokenType.NUMBER, 0, 1, "3.0"));
		list.add(new Token(Token.TokenType.PLUS, 0, 2));
		list.add(new Token(Token.TokenType.Function, 0, 3));
		list.add(new Token(Token.TokenType.WORD, 0, 4,"stringTofloat"));
		list.add(new Token(Token.TokenType.WORD, 0, 5,"123.5"));
		interpreter = new Interpreter(list,false);
		parser = new Parser(list);
		AST = parser.expression();
		reasult = interpreter.evaluateFloat(AST);
		assertEquals(126.5,reasult);
		
		// function stringTofloat
		list.add(new Token(Token.TokenType.Function, 0, 3));
		list.add(new Token(Token.TokenType.WORD, 0, 4,"stringTofloat"));
		list.add(new Token(Token.TokenType.WORD, 0, 5,"123.5"));
		interpreter = new Interpreter(list,false);
		parser = new Parser(list);
		AST = parser.expression();
		reasult = interpreter.evaluateFloat(AST);
		assertEquals(123.5,reasult);
		

	}
	
	@Test
	void testeevaluateFloatFunction()
	{
		// function stringTofloat
		list.add(new Token(Token.TokenType.NUMBER, 0, 1, "3.0"));
		list.add(new Token(Token.TokenType.PLUS, 0, 2));
		list.add(new Token(Token.TokenType.Function, 0, 3));
		list.add(new Token(Token.TokenType.WORD, 0, 4,"stringTofloat"));
		list.add(new Token(Token.TokenType.WORD, 0, 5,"123.5"));
		Interpreter interpreter = new Interpreter(list,false);
		Parser parser = new Parser(list);
		Node AST = parser.expression();
		float reasult = interpreter.evaluateFloat(AST);
		assertEquals(126.5,reasult);
		
		// function stringTofloat
		list.add(new Token(Token.TokenType.Function, 0, 3));
		list.add(new Token(Token.TokenType.WORD, 0, 4,"stringTofloat"));
		list.add(new Token(Token.TokenType.WORD, 0, 5,"3.5"));
		interpreter = new Interpreter(list,false);
		parser = new Parser(list);
		AST = parser.expression();
		reasult = interpreter.evaluateFloat(AST);
		assertEquals(3.5,reasult);		

	}
	
	@Test
	void testeevaluateintFunction()
	{
		// function RANDOM()
		list.add(new Token(Token.TokenType.NUMBER, 0, 1, "0"));
		list.add(new Token(Token.TokenType.TIMES, 0, 2));
		list.add(new Token(Token.TokenType.Function, 0, 3));
		list.add(new Token(Token.TokenType.WORD, 0, 4,"RANDOM"));
		Interpreter interpreter = new Interpreter(list,false);
		Parser parser = new Parser(list);
		Node AST = parser.expression();
		int reasult = interpreter.evaluateInt(AST);
		assertEquals(0,reasult);
		
		// function stringTointeger
		list.add(new Token(Token.TokenType.NUMBER, 0, 1, "6"));
		list.add(new Token(Token.TokenType.TIMES, 0, 2));
		list.add(new Token(Token.TokenType.Function, 0, 3));
		list.add(new Token(Token.TokenType.WORD, 0, 4,"stringTointeger"));
		list.add(new Token(Token.TokenType.WORD, 0, 5,"13"));
		interpreter = new Interpreter(list,false);
		parser = new Parser(list);
		AST = parser.expression();
		reasult = interpreter.evaluateInt(AST);
		assertEquals(78,reasult);
		
		// function stringTointeger
		list.add(new Token(Token.TokenType.Function, 0, 3));
		list.add(new Token(Token.TokenType.WORD, 0, 4,"stringTointeger"));
		list.add(new Token(Token.TokenType.WORD, 0, 5,"16"));
		interpreter = new Interpreter(list,false);
		parser = new Parser(list);
		AST = parser.expression();
		reasult = interpreter.evaluateInt(AST);
		assertEquals(16,reasult);
	}
	
	@Test
	void testlookupintVariable()
	{
		list.add(new Token(Token.TokenType.WORD, 0, 1, "a"));
		Interpreter interpreter = new Interpreter(list,false);
		Parser parser = new Parser(list);
		Node AST = parser.factor();
		interpreter.setIntergerVariable("a", 2);
		int reasult = interpreter.evaluateInt(AST);
		assertEquals(2,reasult);	

	}
	
	@Test
	void testlookupfloatVariable()
	{
		list.add(new Token(Token.TokenType.WORD, 0, 1, "a"));
		Interpreter interpreter = new Interpreter(list,false);
		Parser parser = new Parser(list);
		Node AST = parser.factor();
		interpreter.setFloatVariable("a", (float)9.5);
		float reasult = interpreter.evaluateFloat(AST);
		assertEquals(9.5,reasult);

	}
	
	@Test
	void testInterpret()
	{
		
		// read statement
		list.add(new Token(Token.TokenType.Read, 0, 1));
		list.add(new Token(Token.TokenType.WORD, 0, 2,"a$"));
		list.add(new Token(Token.TokenType.WORD, 0, 3,"b"));
	    list.add(new Token(Token.TokenType.WORD, 0, 4,"c%"));
	    list.add(new Token(Token.TokenType.EndOFLine, 0, 5));
	    list.add(new Token(Token.TokenType.Data, 1, 1));
		list.add(new Token(Token.TokenType.STRINGLITERAL, 1, 2,"a"));
		list.add(new Token(Token.TokenType.NUMBER, 1, 3,"5"));
		list.add(new Token(Token.TokenType.NUMBER, 1, 4,"3.0"));

		Interpreter interpreter = new Interpreter(list,false);
		Parser parser = new Parser(list);
		Node AST = parser.Statement();
		interpreter.Interpret((StatementNode) AST);
		//System.out.println(interpreter.IntegerVariables.get("a$"));
		
		assertEquals(5,interpreter.IntegerVariables.get("b"));
		assertEquals("\"a\"",interpreter.StringVariables.get("a$"));
		assertEquals((float)3.0,interpreter.FloatVariables.get("c%"));
		
		// read statement
		list.add(new Token(Token.TokenType.Read, 0, 1));
		list.add(new Token(Token.TokenType.WORD, 0, 2,"a$"));
		list.add(new Token(Token.TokenType.WORD, 0, 3,"b"));
	    list.add(new Token(Token.TokenType.EndOFLine, 0, 5));
	    list.add(new Token(Token.TokenType.Data, 1, 1));
		list.add(new Token(Token.TokenType.STRINGLITERAL, 1, 2,"a"));
		list.add(new Token(Token.TokenType.NUMBER, 1, 3,"5"));

		interpreter = new Interpreter(list,false);
		parser = new Parser(list);
		AST = parser.Statement();
		interpreter.Interpret((StatementNode) AST);
		
		assertEquals(5,interpreter.IntegerVariables.get("b"));
		assertEquals("\"a\"",interpreter.StringVariables.get("a$"));
		
		list.add(new Token(Token.TokenType.Read, 0, 1));
		list.add(new Token(Token.TokenType.WORD, 0, 2,"a$"));
		list.add(new Token(Token.TokenType.COMMA, 0, 2));
		list.add(new Token(Token.TokenType.WORD, 0, 3,"b"));
	    list.add(new Token(Token.TokenType.EndOFLine, 0, 5));
	    list.add(new Token(Token.TokenType.Data, 1, 1));
		list.add(new Token(Token.TokenType.STRINGLITERAL, 1, 2,"a"));
		list.add(new Token(Token.TokenType.COMMA, 0, 2));
		list.add(new Token(Token.TokenType.NUMBER, 1, 3,"5"));

		interpreter = new Interpreter(list,false);
		parser = new Parser(list);
		AST = parser.Statement();
		interpreter.Interpret((StatementNode) AST);
		
		assertEquals(5,interpreter.IntegerVariables.get("b"));
		assertEquals("\"a\"",interpreter.StringVariables.get("a$"));
		
		// read statement
		list.add(new Token(Token.TokenType.Read, 0, 1));
		list.add(new Token(Token.TokenType.WORD, 0, 2,"a$"));
	    list.add(new Token(Token.TokenType.EndOFLine, 0, 5));
	    list.add(new Token(Token.TokenType.Read, 0, 1));
		list.add(new Token(Token.TokenType.WORD, 0, 2,"b"));
		list.add(new Token(Token.TokenType.EndOFLine, 0, 5));
	    list.add(new Token(Token.TokenType.Data, 1, 1));
		list.add(new Token(Token.TokenType.STRINGLITERAL, 1, 2,"a"));
		list.add(new Token(Token.TokenType.NUMBER, 1, 3,"5"));
		list.add(new Token(Token.TokenType.NUMBER, 1, 4,"3.0"));

		interpreter = new Interpreter(list,false);
		parser = new Parser(list);
		AST = parser.Statement();
		Node AST2 = parser.Statement();
		interpreter.Interpret((StatementNode) AST);
		interpreter.Interpret((StatementNode) AST2);
		assertEquals(5,interpreter.IntegerVariables.get("b"));
		assertEquals("\"a\"",interpreter.StringVariables.get("a$"));
		
		
		//AssignmentNode a = 5
		list.add(new Token(Token.TokenType.WORD, 0, 2,"a"));
	    list.add(new Token(Token.TokenType.EQUALS, 0, 3));
		list.add(new Token(Token.TokenType.NUMBER, 0, 4,"5"));

		interpreter = new Interpreter(list,false);
		parser = new Parser(list);
		AST = parser.Statement();
		interpreter.Interpret((StatementNode) AST);
		assertEquals(5,interpreter.IntegerVariables.get("a"));
		
		//AssignmentNode a = 5.5
		list.add(new Token(Token.TokenType.WORD, 0, 2,"a"));
	    list.add(new Token(Token.TokenType.EQUALS, 0, 3));
		list.add(new Token(Token.TokenType.NUMBER, 0, 4,"5.5"));

		interpreter = new Interpreter(list,false);
		parser = new Parser(list);
		AST = parser.Statement();
		interpreter.Interpret((StatementNode) AST);
		
		assertEquals((float)5.5,interpreter.FloatVariables.get("a"));
		
		//AssignmentNode a = 2 + 1
		list.add(new Token(Token.TokenType.WORD, 0, 2,"a"));
	    list.add(new Token(Token.TokenType.EQUALS, 0, 3));
	    list.add(new Token(Token.TokenType.NUMBER, 0, 2,"2"));
	    list.add(new Token(Token.TokenType.PLUS, 0, 3));
		list.add(new Token(Token.TokenType.NUMBER, 0, 4,"1"));

		interpreter = new Interpreter(list,false);
		parser = new Parser(list);
		AST = parser.Statement();
		interpreter.Interpret((StatementNode) AST);
		
		assertEquals(3,interpreter.IntegerVariables.get("a"));
		
		//AssignmentNode a = 2.5 + 1.5
		list.add(new Token(Token.TokenType.WORD, 0, 2,"a"));
	    list.add(new Token(Token.TokenType.EQUALS, 0, 3));
	    list.add(new Token(Token.TokenType.NUMBER, 0, 2,"2.5"));
	    list.add(new Token(Token.TokenType.PLUS, 0, 3));
		list.add(new Token(Token.TokenType.NUMBER, 0, 4,"1.5"));

		interpreter = new Interpreter(list,false);
		parser = new Parser(list);
		AST = parser.Statement();
		interpreter.Interpret((StatementNode) AST);
		
		assertEquals((float)4,interpreter.FloatVariables.get("a"));
		
		//AssignmentNode a = a + 1 (a = 2)
		list.add(new Token(Token.TokenType.WORD, 0, 2,"a"));
	    list.add(new Token(Token.TokenType.EQUALS, 0, 3));
	    list.add(new Token(Token.TokenType.WORD, 0, 2,"a"));
	    list.add(new Token(Token.TokenType.PLUS, 0, 3));
		list.add(new Token(Token.TokenType.NUMBER, 0, 4,"1"));

		interpreter = new Interpreter(list,false);
		parser = new Parser(list);
		AST = parser.Statement();
		interpreter.setIntergerVariable("a", 2);
		interpreter.Interpret((StatementNode) AST);
		
		assertEquals(3,interpreter.IntegerVariables.get("a"));
		
		//AssignmentNode a = a + 1.5 (a = 2.5)
		list.add(new Token(Token.TokenType.WORD, 0, 2,"a"));
	    list.add(new Token(Token.TokenType.EQUALS, 0, 3));
	    list.add(new Token(Token.TokenType.WORD, 0, 2,"a"));
	    list.add(new Token(Token.TokenType.PLUS, 0, 3));
		list.add(new Token(Token.TokenType.NUMBER, 0, 4,"1.5"));

		interpreter = new Interpreter(list,false);
		parser = new Parser(list);
		AST = parser.Statement();
		interpreter.setFloatVariable("a", (float)2.5);
		interpreter.Interpret((StatementNode) AST);
		
		assertEquals((float)4,interpreter.FloatVariables.get("a"));
		
		//AssignmentNode a = b (b = 2.5)
		list.add(new Token(Token.TokenType.WORD, 0, 2,"a"));
	    list.add(new Token(Token.TokenType.EQUALS, 0, 3));
	    list.add(new Token(Token.TokenType.WORD, 0, 2,"b"));

		interpreter = new Interpreter(list,false);
		parser = new Parser(list);
		AST = parser.Statement();
		interpreter.setFloatVariable("b", (float)2.5);
		interpreter.Interpret((StatementNode) AST);
		
		assertEquals((float)2.5,interpreter.FloatVariables.get("a"));
		
//		//INPUTstatement and print statement when test mode off
//		list.add(new Token(Token.TokenType.Input, 0, 1));
//		list.add(new Token(Token.TokenType.STRINGLITERAL, 0, 2,"hello, name?"));
//		list.add(new Token(Token.TokenType.WORD, 0, 3,"name$"));
//		list.add(new Token(Token.TokenType.EndOFLine, 0, 5));
//		list.add(new Token(Token.TokenType.PRINT, 1, 1));
//		list.add(new Token(Token.TokenType.STRINGLITERAL, 1, 2,"Hi"));
//		list.add(new Token(Token.TokenType.COMMA, 1, 2));
//		list.add(new Token(Token.TokenType.WORD, 1, 3,"name$"));
//		interpreter = new Interpreter(list,false);
//		parser = new Parser(list);
//		AST = parser.Statement();
//		interpreter.Interpret((StatementNode) AST);
//		AST = parser.Statement();
//		interpreter.Interpret((StatementNode) AST);
//		assertEquals("nicheng",interpreter.StringVariables.get("name$"));
//		
//		//INPUTstatement and print statement when test mode off
//		list.add(new Token(Token.TokenType.Input, 0, 1));
//		list.add(new Token(Token.TokenType.STRINGLITERAL, 0, 2,"hello, age and adress?"));
//		list.add(new Token(Token.TokenType.WORD, 0, 3,"age"));
//		list.add(new Token(Token.TokenType.WORD, 0, 4,"adress$"));
//		list.add(new Token(Token.TokenType.EndOFLine, 0, 5));
//		list.add(new Token(Token.TokenType.PRINT, 1, 1));
//		list.add(new Token(Token.TokenType.STRINGLITERAL, 1, 2,"Hi"));
//		list.add(new Token(Token.TokenType.COMMA, 1, 2));
//		list.add(new Token(Token.TokenType.WORD, 1, 3,"age"));
//		list.add(new Token(Token.TokenType.COMMA, 1, 2));
//		list.add(new Token(Token.TokenType.WORD, 1, 4,"adress$"));
//		interpreter = new Interpreter(list,false);
//		parser = new Parser(list);
//		AST = parser.Statement();
//		interpreter.Interpret((StatementNode) AST);
//		AST = parser.Statement();
//		interpreter.Interpret((StatementNode) AST);
//		assertEquals("earth",interpreter.StringVariables.get("adress$"));
		
		

		//INPUTstatement when test mode on
		list.add(new Token(Token.TokenType.Input, 0, 1));
		list.add(new Token(Token.TokenType.STRINGLITERAL, 0, 2,"hello world,name and age?"));
		list.add(new Token(Token.TokenType.WORD, 0, 3,"name$"));
		list.add(new Token(Token.TokenType.WORD, 0, 3,"age"));
		
		
		interpreter = new Interpreter(list,true);
		parser = new Parser(list);
		List<String> inputlist = new ArrayList<>();
		inputlist.add("nicheng");
		inputlist.add("16");
		interpreter.setinputCollection(inputlist);
		AST = parser.Statement();
		interpreter.Interpret((StatementNode) AST);
		assertEquals("nicheng",interpreter.StringVariables.get("name$").toString());
		assertEquals("16",interpreter.IntegerVariables.get("age").toString());
		System.out.print("\n");
		
		//INPUTstatement when test mode on
		list.add(new Token(Token.TokenType.Input, 0, 1));
		list.add(new Token(Token.TokenType.STRINGLITERAL, 0, 2,"hello world,name and age? and choose a float number"));
		list.add(new Token(Token.TokenType.WORD, 0, 3,"name$"));
		list.add(new Token(Token.TokenType.WORD, 0, 3,"age"));
		list.add(new Token(Token.TokenType.WORD, 0, 3,"floatnumber%"));
		
		interpreter = new Interpreter(list,true);
		parser = new Parser(list);
		inputlist = new ArrayList<>();
		inputlist.add("nicheng");
		inputlist.add("16");
		inputlist.add("1.6");
		interpreter.setinputCollection(inputlist);
		AST = parser.Statement();
		interpreter.Interpret((StatementNode) AST);
		assertEquals("nicheng",interpreter.StringVariables.get("name$").toString());
		assertEquals("16",interpreter.IntegerVariables.get("age").toString());
		assertEquals("1.6",interpreter.FloatVariables.get("floatnumber%").toString());
		System.out.print("\n");
		
		//Print statement when test mode on
		// print 1+1
		list.add(new Token(Token.TokenType.PRINT, 0, 1));
		list.add(new Token(Token.TokenType.NUMBER, 0, 3,"1"));
		list.add(new Token(Token.TokenType.PLUS, 0, 3));
		list.add(new Token(Token.TokenType.NUMBER, 0, 3,"1"));
		interpreter = new Interpreter(list,true);
		parser = new Parser(list);
		AST = parser.Statement();
		interpreter.Interpret((StatementNode) AST);
		interpreter.getoutputCollection();
		assertEquals("[2]",interpreter.getoutputCollection().toString());
		
		//Print statement when test mode on
		// print 2.0*4.0
		list.add(new Token(Token.TokenType.PRINT, 0, 1));
		list.add(new Token(Token.TokenType.NUMBER, 0, 3,"2.0"));
		list.add(new Token(Token.TokenType.TIMES, 0, 3));
		list.add(new Token(Token.TokenType.NUMBER, 0, 3,"4.0"));
		interpreter = new Interpreter(list,true);
		parser = new Parser(list);
		AST = parser.Statement();
		interpreter.Interpret((StatementNode) AST);
		interpreter.getoutputCollection();
		assertEquals("[8.0]",interpreter.getoutputCollection().toString());
		System.out.print("\n");
		
		//Print statement when test mode on
		// print 2.0*4.0
		list.add(new Token(Token.TokenType.PRINT, 0, 1));
		list.add(new Token(Token.TokenType.STRINGLITERAL, 0, 2,"hello world,name and age?"));
		list.add(new Token(Token.TokenType.COMMA, 1, 2));
		list.add(new Token(Token.TokenType.WORD, 0, 3,"name$"));
		list.add(new Token(Token.TokenType.COMMA, 1, 2));
		list.add(new Token(Token.TokenType.WORD, 0, 3,"age"));
		interpreter = new Interpreter(list,true);
		interpreter.setStringVariable("name$", "nicheng");
		interpreter.setIntergerVariable("age", 19);
		parser = new Parser(list);
		AST = parser.Statement();
		interpreter.Interpret((StatementNode) AST);
		assertEquals("[\"hello world,name and age?\" , nicheng , 19 ]",interpreter.getoutputCollection().toString());
		System.out.print("\n");

	}
	
	
}
