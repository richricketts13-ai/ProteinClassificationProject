
🧬 Protein Classification System (Java)

📌 Description

A Java console application that demonstrates object-oriented programming using inheritance and polymorphism to classify and manage different types of proteins. The system allows users to create, store, search, and analyze proteins based on their biological roles.

⸻

🚀 Features

* Add different types of proteins:
    * Enzymes
    * Structural Proteins
    * Transport Proteins
* Display all stored proteins
* Search proteins by name
* Remove proteins from the system
* Count proteins by type
* Input validation for sequences and user input

⸻

🧠 Concepts Demonstrated

* Inheritance (extends)
* Polymorphism (ArrayList<Protein>)
* Method overriding
* Encapsulation
* Runtime type checking (instanceof)
* Input validation using regular expressions
* Menu-driven application design

⸻

🧬 Class Structure

Protein (Base Class)
│
├── Enzyme
├── StructuralProtein
└── TransportProtein

🔹 Protein

* Fields: name, sequence, function
* Methods: displayInfo(), getType()

🔹 Enzyme

* Additional field: catalyticActivity

🔹 StructuralProtein

* Additional field: structureType

🔹 TransportProtein

* Additional field: transportedMolecule

⸻

⚙️ How It Works

1. Proteins are stored in an ArrayList<Protein>
2. Different protein types are created at runtime based on user input
3. The system uses polymorphism to treat all proteins uniformly
4. Each protein displays behavior specific to its type

⸻

📋 Menu Options

1. Display All Proteins
2. Add Protein
3. Search Protein by Name
4. Remove Protein
5. Count Protein Types
6. Exit

⸻

▶️ How to Run

Compile

javac *.java

Run

java Main

⸻

💡 Key Learning Outcomes

* Understanding how inheritance models real-world relationships
* Using polymorphism to manage different object types
* Building scalable and reusable class hierarchies
* Designing interactive console applications

⸻

🔮 Future Improvements

* Add sorting (by name or type)
* Save and load proteins from a file
* Add automatic classification based on function
* Build a graphical user interface (GUI)
* Integrate with biological data sources

⸻

👨‍💻 Author

Richard Ricketts
:::

