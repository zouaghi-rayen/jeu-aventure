#! /bin/bash
javac -classpath ./classes -sourcepath ./src -d ./classes $(find src -name *.java) 
java -classpath classes fr.insarouen.iti.prog.aventure.Main 
javac -classpath /usr/share/java/junit4.jar:./classes:./classestest:/usr/share/java/hamcrest-core.jar:/usr/share/java/hamcrest-all.jar -sourcepath ./srctest -d ./classes $(find srctest -name *.java)
#java -classpath classes:classestest:/usr/share/java/junit4.jar org.junit.runner.JUnitCore fr.insarouen.iti.prog.aventure.elements.TestEntite 
#java -classpath classes:classestest:/usr/share/java/junit4.jar org.junit.runner.JUnitCore fr.insarouen.iti.prog.aventure.elements.AllTestsElements 
java -classpath classes:classestest:/usr/share/java/junit4.jar:/usr/share/java/hamcrest-core.jar:/usr/share/java/hamcrest-all.jar org.junit.runner.JUnitCore fr.insarouen.iti.prog.aventure.AllTests 
