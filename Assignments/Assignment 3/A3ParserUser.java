import java.io.*;
class A3ParserUser {
    public static void main(String[] args) {
        try {
	        File inputFile = new File("A3.input");
            A3Parser parser = new A3Parser(new A3Scanner(new FileInputStream(inputFile)));
            parser.debug_parse();
        } catch (Exception e) {
            
        }
    }
}
