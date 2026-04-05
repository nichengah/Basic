import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;

public class Basic 
{
	public static void main(String[] args) throws IOException
	{	
		if (args.length == 0|| args.length > 1) // exit the system when there is more than one argument
		{
			System.out.println("Error, there is more than one argument");
			System.exit(1);
		}
		
		String filename = args[0]; // read the "Basic.txt" file
		Lexer lexer = new Lexer(filename); 
		LinkedList<Token> list = lexer.lex();
		
//		for(Token token : list) // Print each token out
//		{
//			System.out.print(token.toString());
//		}
		
		Parser parser = new Parser(list);	
		//Node a = parser.Statement();
		Interpreter interpreter = new Interpreter(list,false);
		//HashMap<String, LabeledStatementNode> AST = interpreter.bulidLableMap();
		//LinkedList<Node> AST = interpreter.searchforDataStatements();
		//float AST = interpreter.evaluateFloat(AST1);
//		List<String> stringlist = new ArrayList<>();
//		stringlist.add("nicheng");
//		stringlist.add("16");
		Node AST = parser.Statement();
//		interpreter.setinputCollection(stringlist);
//		interpreter.setStringVariable("name$", "nicheng");
//		interpreter.setIntergerVariable("age", 19);
		
		Node AST2 = parser.Statement();
		interpreter.Interpret((StatementNode) AST);
		interpreter.Interpret((StatementNode) AST2);
		//interpreter.getoutputCollection();
		//System.out.println(interpreter.getoutputCollection());//Print the AST  
	}

}
