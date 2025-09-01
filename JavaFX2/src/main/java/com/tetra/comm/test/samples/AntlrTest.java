package com.tetra.comm.test.samples;

import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;

import com.tetra.base.HelloLexer;
import com.tetra.base.HelloParser;

public class AntlrTest {

	public void antlrTest() { 
		  String input = "hello world";
	        
	        // 입력을 CharStream으로 변환
	        CharStream charStream = CharStreams.fromString(input);
	        
	        // Lexer 생성
	        HelloLexer lexer = new HelloLexer(charStream);
	        
	        // TokenStream 생성
	        CommonTokenStream tokens = new CommonTokenStream(lexer);
	        
	        // Parser 생성
	        HelloParser parser = new HelloParser(tokens);
	        
	        // 파싱 시작
	        ParseTree tree = parser.r();
	        
	        // 파싱 결과 출력
	        System.out.println(tree.toStringTree(parser)); // 파싱 트리 출력
	    }
	
	public  static void main(String [] args) {
		AntlrTest test = new AntlrTest();
		test.antlrTest();
	}
}
