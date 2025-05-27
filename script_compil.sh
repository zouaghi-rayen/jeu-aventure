#! /bin/bash
if [ -z "$1"]; then
  echo "Pour utiliser script.sh , il faut préciser le nom de fichier texte que vous voulez utiliser.
Par exemple: ./script.sh jeu.txt"
  exit 1
fi
javacc -OUTPUT_DIRECTORY=src/fr/insarouen/iti/compilation/analyseurs src/fr/insarouen/iti/compilation/analyseurs/AnalyseurSyntaxique.jj 
javac -classpath ./classes:/usr/share/java/postgresql-42.3.3.jar -sourcepath ./src -d ./classes $(find src -name *.java)
#javac -classpath ./classes:/usr/share/java/postgresql-42.3.3.jar -sourcepath ./src -d ./classes src/fr/insarouen/iti/prog/aventure/EnregistreurBaseDeDonnees.java
#javac -classpath ./classes:/usr/share/java/postgresql-42.3.3.jar -sourcepath ./src -d ./classes src/fr/insarouen/iti/prog/aventure/testBD.java
#java -classpath classes:/usr/share/java/postgresql-42.3.3.jar fr.insarouen.iti.prog.aventure.testBD 
#javac -classpath /usr/share/java/junit4.jar:./classes:./classestest:/usr/share/java/hamcrest-core.jar:/usr/share/java/hamcrest-all.jar -sourcepath ./srctest -d ./classes $(find srctest -name *.java)
#java -classpath classes:classestest:/usr/share/java/junit4.jar org.junit.runner.JUnitCore fr.insarouen.iti.prog.aventure.elements.TestEntite 
#java -classpath classes:classestest:/usr/share/java/junit4.jar org.junit.runner.JUnitCore fr.insarouen.iti.prog.aventure.elements.AllTestsElements 
#java -classpath classes:classestest:/usr/share/java/junit4.jar:/usr/share/java/hamcrest-core.jar:/usr/share/java/hamcrest-all.jar org.junit.runner.JUnitCore fr.insarouen.iti.prog.aventure.AllTests 
java -classpath classes fr.insarouen.iti.compilation.Main "$1"