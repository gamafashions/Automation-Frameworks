package PolyMorph;

public class Child extends Parent {

	public static void main(String[] args) {
		
		Child c = new Child(); // Valid: Creating a Child object and assigning to a Child reference.

		Parent p = new Parent(); // Valid: Creating a Parent object and assigning to a Parent reference.

		// Upcasting: A Child object is assigned to a Parent reference. Always valid.
		Parent p1 = new Child(); // Valid: Parent reference holding a Child object.
		Child c1 = (Child) p1; // Valid Downcasting: p1 holds a Child object, so this cast is valid.

		// Invalid Downcasting: Attempting to cast a Parent object (p) to a Child reference.
		// Results in runtime error (ClassCastException).
		Child c2 = (Child) p;
		
		// ISSUE: `p` is a Parent object, not a Child. This will throw a
		// ClassCastException at runtime.
		// FIX: Add an `instanceof` check to avoid runtime errors:
		if (p instanceof Child) {
			c2 = (Child) p;
		} else {
			System.out.println("Invalid downcast: Parent cannot be cast to Child.");
		}

		// Upcasting: A Child object (c) is explicitly cast to a Parent reference.
		// Valid but redundant as it's implicit.
		Parent p2 = c; // Valid: This is implicit upcasting. 
		Parent p3 = (Parent) c; // Valid: Upcasting is always safe; explicit cast is unnecessary here.
		Parent p4 = (Parent) new Child(); // Valid: Upcasting is always safe; explicit cast is unnecessary.
		
		///////////////////// **********///////////////////////

		// Other Possible Suggestions

		// Invalid Downcasting: This is invalid and will throw a runtime error
		// (ClassCastException).
		 Child c3 = (Child) new Parent();
		// ISSUE: `new Parent()` creates a Parent object, not a Child. Casting will fail
		// at runtime.
		// FIX: Ensure that the object being cast is of the correct type:
		Parent tempParent = new Parent(); // A Parent object.
		if (tempParent instanceof Child) {
			Child validChild = (Child) tempParent;
		} else {
			System.out.println("Invalid downcast: Cannot cast Parent to Child.");
		}

		// Upcasting: A Child object is assigned to an Object reference.
		Object obj = new Child(); // Valid: Upcasting to Object is always safe.

		// Downcasting: Valid if obj actually holds a Child object.
		Child c4 = null; // Initialize to avoid "variable might not be initialized" error.
		if (obj instanceof Child) {
			c4 = (Child) obj; // Valid: Safe downcasting after instanceof check.
		}

		// Use instanceof to safely check if a reference can be cast to a specific type.
		if (p1 instanceof Child) {
			Child c5 = (Child) p1; // Valid: p1 holds a Child object, safe to downcast.
		}

		// Invalid, as Object is not a subclass of Parent.
		// Parent p4 = (Parent) new Object();
		// ISSUE: `new Object()` is not related to Parent or Child. This will fail at
		// compile time.

		// Assigning a Parent object to a general Object reference. Valid.
		Object obj1 = new Parent(); // Valid: Parent can be assigned to an Object reference.

	}
}
