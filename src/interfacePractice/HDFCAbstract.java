package interfacePractice;

public abstract class HDFCAbstract implements RBI{


	//	Abstract class notes:
	//	Cannot be instantiated directly.
	//	Can have constructors (used when subclass objects are created).
	//	Can contain both abstract (unimplemented) and concrete (implemented) methods.
	//	Can have instance variables, static variables, and constants.
	//	Can implement interfaces (may implement some or all interface methods).
	//	Methods can have any access modifiers (public, protected, private).
	//	Can have static methods.
	//	Used for partial abstraction (unlike interface which gives 100% abstraction before Java 8).

	//	Interface notes:
	//	All variables are public static final by default.
	//	All methods are public abstract by default (unless marked default or static).
	//	Supports multiple inheritance (a class can implement multiple interfaces).
	//	Since Java 8: can have default and static methods.
	//	Since Java 9: can have private methods (for internal use).
	
	//	Key Relation
	//	HDFCAbstract implements RBI but does not implement all its methods → so it remains abstract.
	//	A concrete subclass of HDFCAbstract must implement the remaining methods from RBI -> SBIBank.



	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

	@Override
	public void Adhar() {
		// TODO Auto-generated method stub

	}


}
