# Proiect 2025 - Aplicatie Turistica

**Scop**: gestionarea unui set de muzee si itinerariul lor si coordonarea grupurilor

## Design Patterns Folosite
- **Design Pattern Singleton**:
  - implementat in cadrul clasei _Database_ 
  - _Scop_: 
    - prevenirea unei instantieri multiple
- **Design Pattern Observer**:
  - implementat in cadrul clasei _Muzeu_
  - _Scop_: 
    - gestionarea notificarilor legate de evenimentele din muzeu
    - toti ghizii care sunt inregistrati ca "observers" o sa fie anuntati de evenimentele din cadrul muzeului din care fac parte
- **Design Pattern Factory**:
  - folosit in cadrul multiplor clase
  - implementat in _PersonFactory_
  - _Scop_:
    - crearea obiectelor de tip Persons intr un mod flexibil
    - lizibilitate in cod
    - de cate ori de adauga o noua persoana(AddGuide/AddMember) creez o noua instanta a persoanei pe baza valorii atribuite parametrului job(profesor/student)
  - implementat in _CommandFactory_
  - _Scop_:
    - crearea obiectelor de tip Command flexibil
    - adaugarea cu usurinta a unei noi comenzi si implementarea ei conform inputului, fara a necesita modificarea codului existent
- **Design Pattern Command:**
  - implementat in cadrul clasei _BaseCommand_, si interfata _Command_
  - _Scop_:
    - definirea unei interfate comune pentru toate comenzile
    - fiecare comanda specifica(AddGuide, AddMember etc.) extinde aceeasi clasa si implementeaza logica sa proprie, dar urmeaza aceeasi structura
    -  separarea logicii de executie a comenzilor de restul aplicatiei, permitand extinderea ei cu usurinta
    - se foloseste de interfata Command si de clasa abstracta BaseCommand pentru modelarea comenzilor
- **Design Pattern Strategy:**
  - implementat in pachetul _parsers_
  - _Scop_ :
    - definirea unei strategii de parsare flexibila a datelor
    - permite modificarea cu usurinta a unui comportament de parsare
    - fiecare strategie implementeaza interfata _ParsingStrategy_ si contine logica specifica de parsare pentru un tip de obiect(museum, location, person)