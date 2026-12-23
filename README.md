# Assigment-2
Assignment 2 — Vehicle Management System
A Java console application demonstrating object-oriented programming concepts: inheritance, abstraction, encapsulation, method overriding, polymorphism, and Vehicle–Driver association.

1. Project Overview
The Vehicle Management System models three vehicle types: Car, Motorcycle, and Truck. They share common information and engine operations through the abstract Vehicle superclass. Each vehicle can have a Driver reference. The Main class creates the objects, stores them in a Vehicle[] array, and processes them using a loop.

2. Class Hierarchy
UML class diagram

Vehicle stores the common brand and year fields, declares the abstract startEngine() and stopEngine() methods, and implements displayInfo().
Car adds doors and fuelType.
Motorcycle adds hasSidecar.
Truck adds capacity and numAxles.
Driver stores name and licenseNumber and provides displayDriverInfo().
Overridden methods
Each subclass overrides startEngine() and stopEngine() with vehicle-specific messages. Each subclass also overrides displayInfo() to print its additional fields, then calls super.displayInfo() to reuse the superclass implementation.

Access modifiers and encapsulation
private fields protect object state from direct external modification.
The protected Vehicle constructor allows subclasses to initialize the superclass part of each object.
protected getters expose only the common values needed by subclasses.
public methods provide the supported operations to the rest of the program.
@Override makes the intention to replace superclass behavior explicit.
3. Vehicle–Driver Association
A vehicle stores a Driver reference and safely checks for null before displaying driver information. Main creates drivers separately and passes them to vehicle constructors. The same driverA object is assigned to both the car and motorcycle, demonstrating aggregation/shared association: one Driver can be associated with multiple vehicles.

Important modeling note: the assignment wording calls the Vehicle–Driver relationship both composition and aggregation. In strict UML, composition means the whole owns the part's lifecycle, while aggregation permits the part to exist independently and be shared. Those lifecycle rules conflict if the very same Driver instance is shared by multiple vehicles. This implementation prioritizes the explicit requirement that one Driver may be associated with multiple Vehicle objects, so the implemented relationship is aggregation (rather than strict composition).

4. Compile and Run
Requires a JDK (Java Development Kit).

From the project root:

javac -d out src/*.java
java -cp out Main
Alternatively, if compiling from inside src:

javac *.java
java Main
5. Expected Program Output
The screenshot in docs/screenshots/console-output.png shows a representative run. The output should contain:

engine start and stop messages for all three vehicle types;
common and subclass-specific vehicle information;
the assigned driver's information;
confirmation that one Driver object is shared by two vehicles.
6. Testing and Validation
The following checks are covered by the program structure and were verified by compiling and running the application:

Test	Expected result
Create Car, Motorcycle, and Truck	All objects are created successfully
Store subclasses in Vehicle[]	Polymorphic array accepts all three types
Call startEngine() and stopEngine() in a loop	Subclass-specific overridden methods execute
Call displayInfo()	Common and subtype-specific details are printed
Assign one Driver to two vehicles	Both vehicles reference the same Driver object
Vehicle has no Driver	null is checked and handled safely
Invalid brand/year or subtype values	Constructor rejects invalid input with IllegalArgumentException
7. Reflection (sample — personalize before submission)
Inheritance simplified the design because the common fields and behavior were written once in the abstract Vehicle class instead of being repeated in every subclass. The Car, Motorcycle, and Truck classes reuse the constructor through super() and provide their own implementations of the engine methods. Method overriding makes each vehicle respond differently to the same method call, while the Vehicle[] array demonstrates polymorphism.

One challenge was understanding how access modifiers control visibility. Private fields improve encapsulation, while protected members allow subclasses to use selected superclass functionality. Another important design point was the difference between composition and aggregation. Since the same Driver instance is shared by multiple vehicles in this implementation, the relationship is aggregation in the strict UML sense. I would clarify this distinction when designing object ownership in a larger application.

8. GitHub Workflow
Recommended repository branches from the assignment:

main — stable working version
feature/vehicle — abstract superclass and subclasses
feature/driver — Driver class and association
feature/main — main program and array processing
feature/docs — README, screenshots, and UML
Example commands (run from the project directory):

git init
git branch -M main
git add .
git commit -m "Add vehicle management project"

git switch -c feature/vehicle
git add src/Vehicle.java src/Car.java src/Motorcycle.java src/Truck.java
git commit -m "Implement vehicle hierarchy"

git switch main
git switch -c feature/driver
git add src/Driver.java
git commit -m "Add driver association"

git switch main
git switch -c feature/main
git add src/Main.java
git commit -m "Add main program and vehicle array"

git switch main
git switch -c feature/docs
git add README.md docs/
git commit -m "Add project documentation and screenshots"
After reviewing and merging the feature branches into main, publish the repository using the remote URL for your own GitHub repository:

git remote add origin https://github.com/YOUR-USERNAME/assignment2-vehicle-system.git
git push -u origin main
Replace YOUR-USERNAME with your GitHub username. Do not publish passwords, tokens, or other private credentials.

9. Deliverables Checklist
 Vehicle.java abstract superclass
 Car.java, Motorcycle.java, and Truck.java
 Driver.java
 Main.java with a Vehicle[] and loop
 README overview, hierarchy, compile/run instructions, reflection
 Console output screenshot
 UML class diagram
 .gitignore
 Create your GitHub repository and push the project
 Replace the sample reflection with your own experienceAssignment 2 — Vehicle Management System
A Java console application demonstrating object-oriented programming concepts: inheritance, abstraction, encapsulation, method overriding, polymorphism, and Vehicle–Driver association.

1. Project Overview
The Vehicle Management System models three vehicle types: Car, Motorcycle, and Truck. They share common information and engine operations through the abstract Vehicle superclass. Each vehicle can have a Driver reference. The Main class creates the objects, stores them in a Vehicle[] array, and processes them using a loop.

2. Class Hierarchy
UML class diagram

Vehicle stores the common brand and year fields, declares the abstract startEngine() and stopEngine() methods, and implements displayInfo().
Car adds doors and fuelType.
Motorcycle adds hasSidecar.
Truck adds capacity and numAxles.
Driver stores name and licenseNumber and provides displayDriverInfo().
Overridden methods
Each subclass overrides startEngine() and stopEngine() with vehicle-specific messages. Each subclass also overrides displayInfo() to print its additional fields, then calls super.displayInfo() to reuse the superclass implementation.

Access modifiers and encapsulation
private fields protect object state from direct external modification.
The protected Vehicle constructor allows subclasses to initialize the superclass part of each object.
protected getters expose only the common values needed by subclasses.
public methods provide the supported operations to the rest of the program.
@Override makes the intention to replace superclass behavior explicit.
3. Vehicle–Driver Association
A vehicle stores a Driver reference and safely checks for null before displaying driver information. Main creates drivers separately and passes them to vehicle constructors. The same driverA object is assigned to both the car and motorcycle, demonstrating aggregation/shared association: one Driver can be associated with multiple vehicles.

Important modeling note: the assignment wording calls the Vehicle–Driver relationship both composition and aggregation. In strict UML, composition means the whole owns the part's lifecycle, while aggregation permits the part to exist independently and be shared. Those lifecycle rules conflict if the very same Driver instance is shared by multiple vehicles. This implementation prioritizes the explicit requirement that one Driver may be associated with multiple Vehicle objects, so the implemented relationship is aggregation (rather than strict composition).

4. Compile and Run
Requires a JDK (Java Development Kit).

From the project root:

javac -d out src/*.java
java -cp out Main
Alternatively, if compiling from inside src:

javac *.java
java Main
5. Expected Program Output
The screenshot in docs/screenshots/console-output.png shows a representative run. The output should contain:

engine start and stop messages for all three vehicle types;
common and subclass-specific vehicle information;
the assigned driver's information;
confirmation that one Driver object is shared by two vehicles.
6. Testing and Validation
The following checks are covered by the program structure and were verified by compiling and running the application:

Test	Expected result
Create Car, Motorcycle, and Truck	All objects are created successfully
Store subclasses in Vehicle[]	Polymorphic array accepts all three types
Call startEngine() and stopEngine() in a loop	Subclass-specific overridden methods execute
Call displayInfo()	Common and subtype-specific details are printed
Assign one Driver to two vehicles	Both vehicles reference the same Driver object
Vehicle has no Driver	null is checked and handled safely
Invalid brand/year or subtype values	Constructor rejects invalid input with IllegalArgumentException
7. Reflection (sample — personalize before submission)
Inheritance simplified the design because the common fields and behavior were written once in the abstract Vehicle class instead of being repeated in every subclass. The Car, Motorcycle, and Truck classes reuse the constructor through super() and provide their own implementations of the engine methods. Method overriding makes each vehicle respond differently to the same method call, while the Vehicle[] array demonstrates polymorphism.

One challenge was understanding how access modifiers control visibility. Private fields improve encapsulation, while protected members allow subclasses to use selected superclass functionality. Another important design point was the difference between composition and aggregation. Since the same Driver instance is shared by multiple vehicles in this implementation, the relationship is aggregation in the strict UML sense. I would clarify this distinction when designing object ownership in a larger application.

8. GitHub Workflow
Recommended repository branches from the assignment:

main — stable working version
feature/vehicle — abstract superclass and subclasses
feature/driver — Driver class and association
feature/main — main program and array processing
feature/docs — README, screenshots, and UML
Example commands (run from the project directory):

git init
git branch -M main
git add .
git commit -m "Add vehicle management project"

git switch -c feature/vehicle
git add src/Vehicle.java src/Car.java src/Motorcycle.java src/Truck.java
git commit -m "Implement vehicle hierarchy"

git switch main
git switch -c feature/driver
git add src/Driver.java
git commit -m "Add driver association"

git switch main
git switch -c feature/main
git add src/Main.java
git commit -m "Add main program and vehicle array"

git switch main
git switch -c feature/docs
git add README.md docs/
git commit -m "Add project documentation and screenshots"
After reviewing and merging the feature branches into main, publish the repository using the remote URL for your own GitHub repository:

git remote add origin https://github.com/YOUR-USERNAME/assignment2-vehicle-system.git
git push -u origin main
Replace YOUR-USERNAME with your GitHub username. Do not publish passwords, tokens, or other private credentials.

9. Deliverables Checklist
 Vehicle.java abstract superclass
 Car.java, Motorcycle.java, and Truck.java
 Driver.java
 Main.java with a Vehicle[] and loop
 README overview, hierarchy, compile/run instructions, reflection
 Console output screenshot
 UML class diagram
 .gitignore
 Create your GitHub repository and push the project
 Replace the sample reflection with your own experience
