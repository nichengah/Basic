import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class CodeHandler 
{
	private int position;
	private String document;
	
	/**
	 * constructor
	 * @param filename
	 * @throws IOException
	 */
	public CodeHandler(String filename) throws IOException
	{
		Path myPath = Paths.get(filename);
		document = new String(Files.readAllBytes (myPath));
		position = 0;
	}
	
	/**
	 * looks "i" characters ahead and return it
	 * @param i
	 * @return
	 */
	public char Peek(int i)
	{
		int index = i + position;
		if (index >= 0 && index < document.length()) 
		{
			char ch = document.charAt(index); 
			if(ch == '\n'||ch == '\r')
			{
				return '\n';
			}
			else
			{
				return ch;
			}
	    } 
		else
		{
			return '\r';
		}
	        
	}
	
	/**
	 * return a string of the next "i" characters
	 * @param i
	 * @return
	 */
	public String PeekString(int i)
	{
		StringBuilder peekstring = new StringBuilder(); // to store the characters
		for(int j = position;j < i + position ; j++ )
		{
			peekstring.append(document.charAt(j)); //store the characters
		}
		
		return peekstring.toString();
	}
	
	/**
	 *  returns the next character and moves the position
	 * @return
	 */
	public char GetChar() 
	{
		char nextcharacter;
		nextcharacter = document.charAt(position + 1); 
		position += 1; 
		return nextcharacter;
	}
	
	/**
	 * moves the position ahead "i" positions
	 * @param i
	 */
	public void swallow(int i)
	{
		position = position + i;
	}
	
	/**
	 * return true if is at the end of the document 
	 * @return
	 */
	public boolean IsDone()
	{
		if (position >= document.length())
		{
			return true;
		}
		else
		{
			return false;
		}
	}

	/**
	 * returns the rest of the document as a string
	 * @return
	 */
	public String Remainder()
	{
		StringBuffer remain = new StringBuffer(); // to store the characters
		for(int j = position;j < document.length() ; j++ )
		{
			remain.append(document.charAt(j)); //store the rest of the document
		}
		return remain.toString();

	}

}
