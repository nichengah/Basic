import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;

import org.junit.jupiter.api.Test;

class CodeHandlertest {

	@Test
	void testPeek() throws IOException 
	{
		
		CodeHandler code = new CodeHandler("Basic.txt");
		assertEquals('\n',code.Peek(0));
		assertEquals('5',code.Peek(2));
		assertEquals('h',code.Peek(4));
	}
	
	@Test
	void testPeekString() throws IOException 
	{
		CodeHandler code = new CodeHandler("Basic.txt");
		assertEquals("\r\n"
				+ "5 hello",code.PeekString(9));
	}
	
	
	@Test
	void testGetChar() throws IOException 
	{
		CodeHandler code = new CodeHandler("Basic.txt");
		assertEquals('\n',code.GetChar());
		assertEquals('5',code.GetChar());
		assertEquals(' ',code.GetChar());
	}

	@Test
	void tesrIsDone() throws IOException 
	{
		CodeHandler code = new CodeHandler("Basic.txt");
		assertEquals( false ,code.IsDone());
	}
	
		
	@Test
	void Remainder() throws IOException 
	{
		CodeHandler code = new CodeHandler("Basic.txt");
		assertEquals("\r\n"
				+ "5 hello\r\n"
				+ "5.23  8.5  3\r\n"
				+ "8 4  99999\r\n"
				+ "7 4 3 1\r\n"
				+ "2 number 3\r\n",code.Remainder());

	}
}
