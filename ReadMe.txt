Maven Goals som jag använde:

Clean -> verify -> javadoc

1. Clean rensar allting i Target mappen. Säkerhetsställer en rensad mapp.
2. Verify kompilerar kod, kör tester och sparar dess rapporter, och paketerar filerna in en JAR fil.
   Detta hade kunnat göras i enskilda steg (compile, test, package), men jag valde verify.
3. Javadoc genererar HTML dokumentation for java koden baserat på javadocs som är skrivna i filerna.