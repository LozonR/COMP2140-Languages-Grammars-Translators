lexFile ?= A2.lex
inputFile ?= A2.input
outputFile ?= A2.output


.PHONY: $(outputFile)

$(outputFile): $(lexFile)
	@java JLex.Main $(lexFile)
	@javac $(lexFile).java
	@java $(basename $(lexFile)) $(inputFile) $(outputFile)

	@cat $(outputFile)

clean:
	rm *.lex.java *.class *.output
