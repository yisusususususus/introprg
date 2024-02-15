###########################
Anotacions sobre propietats
###########################

* Autor/a: Jesus Fortuño

* Data: 15/02/2024

Introducció
===========

En aquest exercici incloc les meves anotacions sobre el tema de *propietats*
dins de la *programació orientada a objectes*.

Les anotacions responen a diferents preguntes sobre aquest codi:

::

    01   public class GatRenat {
    02       public int vides = 7;         // vides disponibles del gat Renat
    03       public static void main(String[] args) {
    04           GatRenat renat;           // declarem la referència al gat
    05           renat = new GatRenat();   // creem la instància del gat Renat.
    06           System.out.println("Al gat Renat li queden " + renat.vides + " vides");
    07       }
    08   }

Pregunta 1. El nom del fitxer
=============================

Per que funcioni, el nom del fitxer que contingui el programa anterior ha
de ser GatRenat.java.

Si reanomeno el fitxer anterior a ``UnNomQualsevol.java``, em trobo el
següent resultat a l'hora de compilar:

::

    $ javac UnNomQualsevol.java
        UnNomQualsevol.java:4: error: cannot find symbol
        GatRenat renat;           // declarem la referència al gat
        ^
        symbol:   class GatRenat
        location: class UnNomQualsevol
        UnNomQualsevol.java:5: error: cannot find symbol
        renat = new GatRenat();   // creem la instància del gat Renat.
        ^
        symbol:   class GatRenat
        location: class UnNomQualsevol
        2 errors

Pregunta 2. Sortida
===================

En executar el programa ``GatRenat`` m'ha generat la següent sortida:

::

    $ java GatRenat
    Al gat Renat li queden 7 vides

Pregunta 3. Declaració de ``renat``.
====================================

La línia en que està declarada la variable ``renat`` que apareix a la
línia 6 és la linea 4.

Pregunta 4. Inicialització
==========================

El valor que es mostra per pantalla, és assignat a la línia 2.

Pregunta 5. No inicialització
=============================

Si a la línia especificada per la pregunta anterior no li assignem cap
valor, el que es mostrarà per pantalla és:

::

    Al gat Renat li queden 0 vides

Pregunta 6. Eliminem la línia 5
===============================

En cas que la línia 5 no hi sigui (per exemple, si la comento), es
produeix el següent resultat:

No hem deixa compilar-lo.

GatRenat.java:6: error: variable renat might not have been initialized
           System.out.println("Al gat Renat li queden " + renat.vides + " vides");
                                                          ^
1 error


Penso que passa això perquè, sense la linea 5, no es crea la instància del GatRenat.

Pregunta 7. Referència
======================

Penso que el el comentari de la línia 4 parla de *referència* perquè, declarem la variable renat, que fa referencia a un objecte de la classe GatRenat.

Crec que la  relació entre *referència* i *variable* és: una referència és una variable que conté la direcció d'un objecte d'una classe.


Pregunta 8. Instància
=====================

Respecte la línia 5:

* la instància és: vides

* la variable és: renat

* la referència és: renat

* la classe és: GatRenat

Pregunta 9. ``vides`` i variables globals
=========================================

Les diferències presenta la variable ``vides`` respecte les 
*variables globals* són:

1. Les variables globals són variables que es declaren fora de qualsevol mètode o bloc de codi, mentre que vides està declarada dins de la classe GatRenat.

2. Les variables globals poden ser accedides des de qualsevol part de la classe, mentre que vides té el modificador d'accés public, el que permet l'accés des de qualsevol classe.
