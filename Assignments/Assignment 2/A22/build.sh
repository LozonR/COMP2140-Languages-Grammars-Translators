#!/bin/bash

java JLex.Main $1
javac $1.java
java "${1%.lex}" $2 $3
echo ""
cat $3
