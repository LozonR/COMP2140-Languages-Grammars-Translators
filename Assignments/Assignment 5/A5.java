import java.io.*;
import java.util.ArrayList;

public class A5 {
	static int pointer = -1;
	static ArrayList tokens = new ArrayList();

	public A5() {
		super();
	}

	public static void main(String[] args) throws Exception {
		A5Scanner scanner = new A5Scanner(new FileInputStream(new File("A5.tiny")));
		Symbol token; 
		while ((token=scanner.yylex()).sym != A5Sym.EOF) {
			// System.out.print("<"+token.toString()+ ">");
	        tokens.add(token);
		}
		tokens.add(token);
		boolean legal = program() && nextToken().sym==A5Sym.EOF;
		BufferedWriter bw = new BufferedWriter(new FileWriter("a5.output"));
		bw.write(legal ? "legal" : "illegal");
		bw.close();
	}

	static Symbol nextToken() {
		if (pointer < tokens.size() - 1) {
			pointer += 1;
			return (Symbol)tokens.get(pointer);
		}
		return null;
	}

	/* 
	 * Program ::= Method Methods
	 */
	public static boolean program() throws Exception {
		int savePointer = pointer;
		if (method() && methods()) {
			// System.out.println("Program ::= Method Methods");
			return true;
		}
		pointer = savePointer;
		return false;
	}

	/*
	 * Method ::= Type IDENTIFIER LPAREN OptionalFormalParams RPAREN Block
	 * 			| Type MAIN IDENTIFIER LPAREN OptionalFormalParams RPAREN Block
	 */
	public static boolean method() throws Exception {
		int savePointer = pointer;
		if (type() && 
			nextToken().sym == A5Sym.IDENTIFIER &&
			nextToken().sym == A5Sym.LPAREN &&
			optionalFormalParams() &&
			nextToken().sym == A5Sym.RPAREN &&
			block()
		) {
			// System.out.println("Method ::= Type IDENTIFIER LPAREN OptionalFormalParams RPAREN Block");
			return true;
		}
		pointer = savePointer;
		if (type() && 
			nextToken().sym == A5Sym.MAIN &&
			nextToken().sym == A5Sym.IDENTIFIER &&
			nextToken().sym == A5Sym.LPAREN &&
			optionalFormalParams() &&
			nextToken().sym == A5Sym.RPAREN &&
			block()
		) {
			// System.out.println("Method ::= Type MAIN IDENTIFIER LPAREN OptionalFormalParams RPAREN Block");
			return true;
		}
		pointer = savePointer;
		return false;
	}
	
	/*
	 * Methods ::= Method Methods
     * 	         | ε
	 */
	public static boolean methods() throws Exception {
		int savePointer = pointer;
		if (method() && methods()) {
			// System.out.println("Methods ::= Method Methods");
			return true;
		}
		pointer = savePointer;
		return true; // ε
	}

	/*
	 * Type ::= STRING
	 *		  | INT
	 *		  | REAL
	 */
	public static boolean type() throws Exception {
		int savePointer = pointer;
		if (nextToken().sym == A5Sym.STRING) {
			// System.out.println("Type ::= STRING");
			return true;
		}
		pointer = savePointer;
		if (nextToken().sym == A5Sym.INT) {
			// System.out.println("Type ::= INT");
			return true;
		}
		pointer = savePointer;
		if (nextToken().sym == A5Sym.REAL) {
			// System.out.println("Type ::= REAL");
			return true;
		}
		pointer = savePointer;
		return false;
	}

	/*
	 * OptionalFormalParams ::= FormalParam FormalParams
	 *						  | ε
	 */
	public static boolean optionalFormalParams() throws Exception {
		int savePointer = pointer;
		if (formalParam() && formalParams()) {
			// System.out.println("OptionalFormalParams ::= FormalParam FormalParams");
			return true;
		}
		pointer = savePointer;
		return true; // ε
	}

	/*
	 * FormalParams ::= COMMA FormalParam FormalParams
	 *				  | ε
	 */
	public static boolean formalParams() throws Exception {
		int savePointer = pointer;
		if (nextToken().sym == A5Sym.COMMA && formalParam() && formalParams()) {
			// System.out.println("FormalParams ::= COMMA FormalParam FormalParams");
			return true;
		}
		pointer = savePointer;
		return true; // ε
	}

	/*
	 * FormalParam ::= Type IDENTIFIER
	 */
	public static boolean formalParam() throws Exception {
		int savePointer = pointer;
		if (type() && nextToken().sym == A5Sym.IDENTIFIER) {
			// System.out.println("FormalParam ::= Type IDENTIFIER");
			return true;
		}
		pointer = savePointer;
		return true;
	}

	/*
	 * Block ::= BEGIN Statements END
	 */
	public static boolean block() throws Exception {
		int savePointer = pointer;
		if (nextToken().sym == A5Sym.BEGIN && statements() && nextToken().sym == A5Sym.END) {
			// System.out.println("Block ::= BEGIN Statements END");
			return true;
		}
		pointer = savePointer;
		return false;
	}

	/*
	 * Statements ::= Statement Statements
	 *				| ε
	 */
	public static boolean statements() throws Exception {
		int savePointer = pointer;
		if (statement() && statements()) {
			// System.out.println("Statements ::= Statement Statements");
			return true;
		}
		pointer = savePointer;
		return true; // ε
	}

	/*
	 * Statement ::= MatchedStatement
	 * 			   | UnmatchedStatement
	 */
	public static boolean statement() throws Exception {
		int savePointer = pointer;
		if (matchedStatement()) {
			// System.out.println("Statement ::= MatchedStatement");
			return true;
		}
		pointer = savePointer;
		if (unmatchedStatement()) {
			// System.out.println("Statement ::= UnmatchedStatement");
			return true;
		}
		pointer = savePointer;
		return false;
	}

	/*
	 * MatchedStatement ::= IF LPAREN BoolExpr RPAREN MatchedStatement ELSE MatchedStatement
	 *			   		  | Block
	 * 			   		  | LocalVarDecl
	 * 			   		  | AssignStmt
	 * 			   		  | ReturnStmt
	 * 			   		  | WriteStmt
	 * 			   		  | ReadStmt
	 */
	public static boolean matchedStatement() throws Exception {
		int savePointer = pointer;
		if (
			nextToken().sym == A5Sym.IF &&
			nextToken().sym == A5Sym.LPAREN &&
			boolExpr() &&
			nextToken().sym == A5Sym.RPAREN &&
			matchedStatement() &&
			nextToken().sym == A5Sym.ELSE &&
			matchedStatement()
		) {
			// System.out.println("MatchedStatement ::= IF LPAREN BoolExpr RPAREN MatchedStatement ELSE MatchedStatement");
			return true;
		}
		pointer = savePointer;
		if (block()) {
			// System.out.println("MatchedStatement ::= Block");
			return true;
		}
		pointer = savePointer;
		if (localVarDecl()) {
			// System.out.println("MatchedStatement ::= LocalVarDecl");
			return true;
		}
		pointer = savePointer;
		if (assignStmt()) {
			// System.out.println("MatchedStatement ::= AssignStmt");
			return true;
		}
		pointer = savePointer;
		if (returnStmt()) {
			// System.out.println("MatchedStatement ::= ReturnStmt");
			return true;
		}
		pointer = savePointer;
		if (writeStmt()) {
			// System.out.println("MatchedStatement ::= WriteStmt");
			return true;
		}
		pointer = savePointer;
		if (readStmt()) {
			// System.out.println("MatchedStatement ::= ReadStmt");
			return true;
		}
		pointer = savePointer;
		return false;
	}


	/*
	 * UnmatchedStatement ::= IfStmt
	 */
	public static boolean unmatchedStatement() throws Exception {
		int savePointer = pointer;
		if (ifStmt()) {
			// System.out.println("UnmatchedStatement ::= IfStmt");
			return true;
		}
		pointer = savePointer;
		return false;
	}

	/*
	 * LocalVarDecl ::= Type IDENTIFIER SEMI
	 * 				  | Type AssignStmt
	 */
	public static boolean localVarDecl() throws Exception {
		int savePointer = pointer;
		if (type() && nextToken().sym == A5Sym.IDENTIFIER && nextToken().sym == A5Sym.SEMI) {
			// System.out.println("LocalVarDecl ::= Type IDENTIFIER SEMI");
			return true;
		}
		pointer = savePointer;
		if (type() && assignStmt()) {
			// System.out.println("LocalVarDecl ::= Type AssignStmt");
			return true;
		}
		pointer = savePointer;
		return false;
	}

	/*
	 * AssignStmt ::= IDENTIFIER EQUALS Expr SEMI
	 * 				| IDENTIFIER EQUALS QString SEMI
	 */
	public static boolean assignStmt() throws Exception {
		int savePointer = pointer;
		if (
			nextToken().sym == A5Sym.IDENTIFIER && 
			nextToken().sym == A5Sym.EQUALS
		) {
			if (
				expr() && 
				nextToken().sym == A5Sym.SEMI
			) {
				// System.out.println("AssignStmt ::= IDENTIFIER EQUALS Expr SEMI");
				return true;
			}
			pointer = savePointer + 2;
			if (
				nextToken().sym == A5Sym.QString &&
				nextToken().sym == A5Sym.SEMI
			) {
				// System.out.println("AssignStmt ::= IDENTIFIER EQUALS QString SEMI");
				return true;
			}
		}
		pointer = savePointer;
		return false;
	}

	/*
	 * ReturnStmt ::= RETURN Expr SEMI
	 */
	public static boolean returnStmt() throws Exception {
		int savePointer = pointer;
		if (
			nextToken().sym == A5Sym.RETURN && 
			expr() && 
			nextToken().sym == A5Sym.SEMI
		) {
			// System.out.println("ReturnStmt ::= RETURN Expr SEMI");
			return true;
		}
		pointer = savePointer;
		return false;
	}

	/*
	 * IfStmt ::= IF LPAREN BoolExpr RPAREN Statement
	 * 			| IF LPAREN BoolExpr RPAREN MatchedStatement ELSE UnmatchedStatement
	 */
	public static boolean ifStmt() throws Exception {
		int savePointer = pointer;
		if (
			nextToken().sym == A5Sym.IF &&
			nextToken().sym == A5Sym.LPAREN &&
			boolExpr() &&
			nextToken().sym == A5Sym.RPAREN
		) {
			int savePointer2 = pointer;
			if (
				matchedStatement() &&
				nextToken().sym == A5Sym.ELSE &&
				unmatchedStatement()
			) {
				// System.out.println("IfStmt ::= IF LPAREN BoolExpr RPAREN MatchedStatement ELSE UnmatchedStatement");
				return true;
			}
			pointer = savePointer2;
			if (
				statement()
			) {
				// System.out.println("IfStmt ::= IF LPAREN BoolExpr RPAREN Statement");
				return true;
			}
		}
		pointer = savePointer;
		return false;
	}

	/*
	 * WriteStmt ::= WRITE LPAREN Expr COMMA QString RPAREN SEMI
	 */
	public static boolean writeStmt() throws Exception {
		int savePointer = pointer;
		if (nextToken().sym == A5Sym.WRITE &&
			nextToken().sym == A5Sym.LPAREN &&
			expr() &&
			nextToken().sym == A5Sym.COMMA &&
			nextToken().sym == A5Sym.QString &&
			nextToken().sym == A5Sym.RPAREN &&
			nextToken().sym == A5Sym.SEMI
		) {
			// System.out.println("WriteStmt ::= WRITE LPAREN Expr COMMA QString RPAREN SEMI");
			return true;
		}
		pointer = savePointer;
		return false;
	}

	/*
	 * ReadStmt ::= READ LPAREN IDENTIFIER COMMA QString RPAREN SEMI
	 */
	public static boolean readStmt() throws Exception {
		int savePointer = pointer;
		if (
			nextToken().sym == A5Sym.READ &&
			nextToken().sym == A5Sym.LPAREN &&
			nextToken().sym == A5Sym.IDENTIFIER &&
			nextToken().sym == A5Sym.COMMA &&
			nextToken().sym == A5Sym.QString &&
			nextToken().sym == A5Sym.RPAREN &&
			nextToken().sym == A5Sym.SEMI
		) {
			// System.out.println("ReadStmt ::= READ LPAREN IDENTIFIER COMMA QString RPAREN SEMI");
			return true;
		}
		pointer = savePointer;
		return false;
	}

	/*
	 * Expr ::= MultExpr OptionalExpr
	 */
	public static boolean expr() throws Exception {
		int savePointer = pointer;
		if (multExpr() && optionalExpr()) {
			// System.out.println("Expr ::= MultExpr OptionalExpr");
			return true;
		}
		pointer = savePointer;
		return false;
	}

	/*
	 * MultExpr ::= PrimaryExpr OptionalMultExpr
	 */
	public static boolean multExpr() throws Exception {
		int savePointer = pointer;
		if (primaryExpr() && optionalMultExpr()) {
			// System.out.println("MultExpr ::= PrimaryExpr OptionalMultExpr");
			return true;
		}
		pointer = savePointer;
		return false;
	}

	/*
	 * OptionalExpr ::= TIMESDIVIDE MultExpr OptionalExpr
	 *				  | ε
	 */
	public static boolean optionalExpr() throws Exception {
		int savePointer = pointer;
		if (nextToken().sym == A5Sym.TIMESDIVIDE && multExpr() && optionalExpr()) {
			// System.out.println("OptionalExpr ::= TIMESDIVIDE MultExpr OptionalExpr");
			return true;
		}
		pointer = savePointer;
		return true; // ε
	}

	/* 
	 * OptionalMultExpr ::= PLUSMINUS PrimaryExpr OptionalMultExpr
	 * 					  | ε
	 */
	public static boolean optionalMultExpr() throws Exception {
		int savePointer = pointer;
		if (nextToken().sym == A5Sym.PLUSMINUS && primaryExpr() && optionalMultExpr()) {
			// System.out.println("OptionalMultExpr ::= PLUSMINUS PrimaryExpr OptionalMultExpr");
			return true;
		}
		pointer = savePointer;
		return true; // ε
	}

	/*
	 * PrimaryExpr ::= NUMBER
	 *				 | IDENTIFIER
	 *				 | Bool
	 *				 | LPAREN Expr RPAREN
	 *				 | IDENTIFIER LPAREN ActualParams RPAREN
	 */
	public static boolean primaryExpr() throws Exception {
		int savePointer = pointer;
		if (nextToken().sym == A5Sym.NUMBER) {
			// System.out.println("PrimaryExpr ::= NUMBER");
			return true;
		}
		pointer = savePointer;
		if (nextToken().sym == A5Sym.TRUEFALSE) {
			// System.out.println("PrimaryExpr ::= Bool");
			return true;
		}
		pointer = savePointer;
		if (nextToken().sym == A5Sym.LPAREN && expr() && nextToken().sym == A5Sym.RPAREN) {
			// System.out.println("PrimaryExpr ::= LPAREN Expr RPAREN");
			return true;
		}
		pointer = savePointer;
		if (
			nextToken().sym == A5Sym.IDENTIFIER &&
			nextToken().sym == A5Sym.LPAREN &&
			actualParams() &&
			nextToken().sym == A5Sym.RPAREN
		) {
			// System.out.println("PrimaryExpr ::= IDENTIFIER LPAREN ActualParams RPAREN");
			return true;
		}
		pointer = savePointer;
		if (nextToken().sym == A5Sym.IDENTIFIER) {
			// System.out.println("PrimaryExpr ::= IDENTIFIEER");
			return true;
		}
		pointer = savePointer;
		return false;
	}

	/*
	 * BoolExpr ::= Bool
	 *			  | Expr DNEQUALS Expr
	 */
	public static boolean boolExpr() throws Exception {
		int savePointer = pointer;
		if (nextToken().sym == A5Sym.TRUEFALSE) {
			// System.out.println("BoolExpr ::= Bool");
			return true;
		}
		pointer = savePointer;
		if (expr() && nextToken().sym == A5Sym.DNEQUALS && expr()) {
			// System.out.println("BoolExpr ::= Expr DNEQUALS Expr");
			return true;
		}
		pointer = savePointer;
		return false;
	}

	/*
	 * ActualParams ::= Expr OptionalActualParams
	 * 				  | ε
	 */
	public static boolean actualParams() throws Exception {
		int savePointer = pointer;
		if (expr() && optionalActualParams()) {
			// System.out.println("ActualParams ::= Expr OptionalActualParams");
			return true;
		}
		pointer = savePointer;
		return true; // ε
	}

	/*
	 * OptionalActualParams ::= COMMA Expr OptionalActualParams
	 *						  | ε
	 */
	public static boolean optionalActualParams() throws Exception {
		int savePointer = pointer;
		if (
			nextToken().sym == A5Sym.COMMA &&
			expr() &&
			optionalActualParams()
		) {
			// System.out.println("OptionalActualParams ::= COMMA Expr OptionalActualParams");
			return true;
		}
		pointer = savePointer;
		return true; // ε
	}
}