#Commandes pour la compilation et l'éxécutions (se placer sur le repertoire parent "FilRouge")
Puis faire,

-Pour tous compiler:
	
	javac -d build -classpath 'lib/*' $(find src -name "*.java")
  	
	
-Pour l'éxécution des demos un par un :	

	java -cp 'lib/*':build blocksworld.DemoVariablesContrainte
	
	java -cp 'lib/*':build blocksworld.DemoPlanification
	
	java -cp 'lib/*':build blocksworld.DemoSatisfactionReguliere
	
	java -cp 'lib/*':build blocksworld.DemoSatisfactionContraintes

	java -cp 'lib/*':build blocksworld.DemoExtractionConnaissances
	

	

	

	
	
	

