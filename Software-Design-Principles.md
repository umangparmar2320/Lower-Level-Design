# Software Design Principles

Software design principles are guidelines that help developers create
software that is easy to understand, maintain, test, and extend.

They are useful at both high-level design (HLD) and low-level design
(LLD) stages. Three important principles are:

-   **DRY** --- Don't Repeat Yourself
-   **KISS** --- Keep It Simple, Stupid
-   **YAGNI** --- You Aren't Gonna Need It

These principles are guidelines, not strict rules. Apply them with good
judgment: the goal is clear, reliable software---not blindly following a
slogan.

------------------------------------------------------------------------

## 1. DRY --- Don't Repeat Yourself

### Definition

The DRY principle states that:

> Every piece of knowledge in a system should have a single,
> unambiguous, authoritative representation.

In simple words, avoid duplicating the same knowledge or business logic
in multiple places. If a rule changes, you should ideally need to update
it in one place.

### Why is DRY important?

-   **Less redundancy:** Avoids unnecessary duplication.
-   **Easier maintenance:** A change can be made in one place.
-   **Fewer inconsistencies:** Reduces the chance that two copies of the
    same rule behave differently.
-   **Better reuse:** Common functionality can be shared where
    appropriate.

### Example: Code that repeats logic

Suppose we need to calculate the area of two rectangles.

``` java
public class Main {
    public static void main(String[] args) {
        int length1 = 10;
        int width1 = 5;
        int area1 = length1 * width1;

        int length2 = 8;
        int width2 = 4;
        int area2 = length2 * width2;

        System.out.println("Area 1: " + area1);
        System.out.println("Area 2: " + area2);
    }
}
```

The multiplication is written separately for each rectangle. If the
calculation rule becomes more complicated, we may have to update
multiple places.

### Improved example: Reuse the calculation

``` java
class AreaCalculator {

    public static int calculateArea(int length, int width) {
        return length * width;
    }
}

public class Main {
    public static void main(String[] args) {
        int area1 = AreaCalculator.calculateArea(10, 5);
        int area2 = AreaCalculator.calculateArea(8, 4);

        System.out.println("Area 1: " + area1);
        System.out.println("Area 2: " + area2);
    }
}
```

**Output**

``` text
Area 1: 50
Area 2: 32
```

### Explanation

-   `calculateArea()` contains the calculation in one place.
-   Both rectangles use the same method.
-   If the calculation rule changes, we can update the method instead of
    changing every caller.

### Applying DRY in practice

1.  Identify genuinely repeated logic.
2.  Extract common behavior into a method or class when it represents
    the same responsibility.
3.  Reuse existing libraries and framework features where appropriate.
4.  Review duplicated business rules during refactoring.
5.  Add tests before changing shared logic, especially in existing
    systems.

### When should you be careful with DRY?

DRY does **not** mean that every similar-looking line must be combined.
Abstraction can sometimes make code harder to understand.

#### 1. Premature abstraction

Two pieces of code may look similar today but represent different
business rules that are likely to change independently.

**Example:** `AdminReport` and `UserReport` may currently format reports
in the same way. If their formatting and validation rules are expected
to evolve differently, forcing both through one shared method may create
unnecessary coupling.

#### 2. Performance-sensitive code

In a measured performance-critical section, a general-purpose
abstraction may introduce overhead or prevent a useful optimization.
Avoid duplication only when the shared abstraction remains clear and
meets performance requirements.

Do not assume that every method call is automatically slow; measure
before optimizing.

#### 3. Readability

A highly generic method with many flags can be harder to understand than
two small, clearly named methods.

For example, `validateUser()` and `validateOrder()` may be clearer than
a generic `process()` method that uses several boolean parameters to
decide what to validate.

#### 4. Legacy code

In an old system with limited tests or documentation, changing
duplicated code can accidentally change behavior. Make necessary changes
carefully, add tests where possible, and refactor incrementally rather
than refactoring only for the sake of DRY.

### Key takeaway

**DRY means keeping each piece of knowledge in one authoritative
place---not eliminating every repeated line of code.**

------------------------------------------------------------------------

## 2. KISS --- Keep It Simple, Stupid

### Definition

The KISS principle says that software should be designed as simply as
possible while still meeting its requirements.

In simple words, avoid unnecessary complexity and prefer code that
another developer can quickly understand.

### Why is KISS important?

-   **Readability:** Simple code is easier to understand.
-   **Debugging:** Fewer unnecessary steps make problems easier to
    locate.
-   **Maintenance:** Future changes are easier to make.
-   **Development speed:** Straightforward solutions are often faster to
    implement and review.

### Example: An unnecessarily complicated solution

Suppose we want to check whether a number is even.

``` java
public class NumberUtils {

    public static boolean isEven(int number) {
        boolean result = false;

        if (number % 2 == 0) {
            result = true;
        } else {
            result = false;
        }

        return result;
    }
}
```

This code works, but it uses an extra variable and an `if-else`
statement that are not needed.

### Improved example: A simple solution

``` java
public class NumberUtils {

    public static boolean isEven(int number) {
        return number % 2 == 0;
    }

    public static void main(String[] args) {
        System.out.println(isEven(10));
        System.out.println(isEven(7));
    }
}
```

**Output**

``` text
true
false
```

### Explanation

The expression `number % 2 == 0` directly evaluates to a boolean:

-   If the remainder is `0`, the number is even and the expression
    returns `true`.
-   Otherwise, it returns `false`.

There is no need for an additional variable or conditional statement.

### Applying KISS in practice

1.  Start with the simplest design that satisfies the requirements.
2.  Use meaningful class, method, and variable names.
3.  Avoid unnecessary layers, flags, and abstractions.
4.  Keep methods focused on a clear task.
5.  Prefer straightforward control flow over clever code.
6.  Add complexity only when a real requirement justifies it.

### When should you be careful?

Simplicity does not mean ignoring important requirements.

-   **Complex business rules:** A complicated domain may need clear
    models and separate components.
-   **Security and reliability:** Do not remove essential validation,
    error handling, or access checks just to reduce code.
-   **Extensibility requirements:** If the requirements already demand
    multiple interchangeable implementations, a suitable abstraction may
    be simpler in the long term.

### Key takeaway

**Choose the simplest solution that is correct, understandable, and
suitable for the requirements.**

------------------------------------------------------------------------

## 3. YAGNI --- You Aren't Gonna Need It

### Definition

YAGNI means:

> Always implement things when you actually need them, never when you
> just foresee that you might need them.

In simple words, do not build features based only on guesses about what
might be required in the future.

### Why is YAGNI important?

-   **Less wasted work:** Avoids building unused features.
-   **Simpler codebase:** Keeps the design focused.
-   **Faster delivery:** Developers spend time on current requirements.
-   **Lower maintenance cost:** Every extra feature can add code, tests,
    and future maintenance.

### Example: A note-taking application

Suppose the current requirement is to build a note-taking application
that allows users to:

1.  Create a note.
2.  View their notes.

While designing the application, you might imagine adding:

-   Categories
-   Tags
-   Cloud synchronization
-   Sharing
-   Reminders
-   AI-powered summaries

If none of these features is currently required or committed,
implementing all of them now adds complexity without delivering current
value.

A better approach is to implement note creation and viewing first, while
keeping the design clear enough to evolve when real requirements arrive.

### A simple Java implementation for the current requirement

``` java
import java.util.ArrayList;
import java.util.List;

class Note {

    private final String content;

    public Note(String content) {
        this.content = content;
    }

    public String getContent() {
        return content;
    }
}

class NoteApp {

    private final List<Note> notes = new ArrayList<>();

    public void addNote(String content) {
        notes.add(new Note(content));
    }

    public void viewNotes() {
        for (Note note : notes) {
            System.out.println(note.getContent());
        }
    }
}

public class Main {

    public static void main(String[] args) {
        NoteApp app = new NoteApp();

        app.addNote("Learn Java OOP");
        app.addNote("Study SOLID principles");

        app.viewNotes();
    }
}
```

**Output**

``` text
Learn Java OOP
Study SOLID principles
```

This implementation focuses on the two stated requirements: creating
notes and viewing notes. It does not add speculative features.

### Applying YAGNI in practice

1.  Understand the current requirements.
2.  Separate confirmed requirements from assumptions.
3.  Implement the functionality that is currently needed.
4.  Avoid speculative configuration, extension points, and features.
5.  Add new functionality when a real requirement appears.
6.  Keep the code modular enough to support reasonable future changes
    without implementing those future features prematurely.

### When should you be careful with YAGNI?

YAGNI does not mean ignoring known requirements or making decisions that
create avoidable problems.

#### 1. Requirements that are confirmed

If a feature is guaranteed and scheduled for an upcoming release, it may
be sensible to account for it in the design now.

**Example:** A messaging service currently supports text messages, but
image attachments are already confirmed for the next development phase.
The data model may need to account for different attachment types.

#### 2. Architecture with expensive future changes

Some foundational decisions---such as data ownership, API boundaries,
and storage choices---can be expensive to change. Consider confirmed
constraints and realistic growth when making them.

This is not a reason to build every possible future feature. It is a
reason to make informed architectural decisions.

#### 3. Performance and scalability requirements

If the system has known performance or scale requirements, design and
test for those requirements early. Do not wait until the system fails
under an expected workload.

### Key takeaway

**Build what is needed now, account for confirmed constraints, and avoid
implementing features based only on speculation.**

------------------------------------------------------------------------

## 4. DRY vs KISS vs YAGNI

  -----------------------------------------------------------------------
  Principle               Main idea               Main question
  ----------------------- ----------------------- -----------------------
  DRY                     Avoid duplicated        Am I maintaining the
                          knowledge               same rule in multiple
                                                  places?

  KISS                    Avoid unnecessary       Is there a simpler way
                          complexity              to solve this
                                                  correctly?

  YAGNI                   Avoid speculative       Do we actually need
                          features                this functionality now?
  -----------------------------------------------------------------------

### Example: Applying all three together

Imagine you are developing a library management system.

-   **DRY:** Put a shared book-availability rule in one appropriate
    place instead of duplicating it across several services.
-   **KISS:** Use a straightforward borrowing workflow instead of adding
    unnecessary layers.
-   **YAGNI:** Do not build an AI book-recommendation feature unless it
    is an actual requirement.

All three principles help keep the design focused and maintainable.

------------------------------------------------------------------------

## 5. Common Interview Questions

### Q1. What is DRY?

DRY stands for Don't Repeat Yourself. It encourages developers to
maintain each piece of knowledge in one authoritative place to reduce
duplication and inconsistencies.

### Q2. Does DRY mean that no code should ever be repeated?

No. Similar-looking code may represent different responsibilities or
business rules. Avoid forcing unrelated logic into a shared abstraction.

### Q3. What is KISS?

KISS stands for Keep It Simple, Stupid. It encourages developers to
choose straightforward solutions and avoid unnecessary complexity.

### Q4. Does KISS mean writing the fewest possible lines of code?

No. Fewer lines do not always mean simpler code. Readability, clarity,
correctness, and maintainability matter more than line count.

### Q5. What is YAGNI?

YAGNI stands for You Aren't Gonna Need It. It encourages developers to
implement functionality when it is actually required instead of building
speculative features.

### Q6. What is the difference between DRY and YAGNI?

DRY focuses on avoiding duplicated knowledge. YAGNI focuses on avoiding
unnecessary functionality. They solve different design problems.

### Q7. Can these principles conflict with each other?

Yes. For example, applying DRY too aggressively can create a complicated
abstraction, which conflicts with KISS. Good design requires balancing
the principles according to the requirements.

------------------------------------------------------------------------

## 6. Final Summary

  Principle   Remember it as
  ----------- -------------------------------------------
  DRY         Don't duplicate the same knowledge.
  KISS        Don't make a simple problem complicated.
  YAGNI       Don't build features without a real need.

### The most important lesson

Good software design is not about writing the most abstract, reusable,
or feature-rich code.

It is about writing code that solves the actual problem clearly and can
be maintained as real requirements evolve.

------------------------------------------------------------------------

## 7. Practice Questions

Try answering these questions before moving to the next topic.

1.  You have copied the same tax calculation into five different
    classes. Which principle is being violated?
2.  A developer writes twenty lines of code for a task that can be
    solved clearly in three lines. Which principle is relevant?
3.  You are building a basic login system and start implementing
    social-media login even though it is not required. Which principle
    is relevant?
4.  Two classes contain similar code, but their business rules are
    expected to change independently. Should you combine them? Explain.
5.  Can applying DRY make a system harder to maintain? Give an example.
6.  Explain how DRY, KISS, and YAGNI can be applied together in a
    Parking Lot System.

**Next topic:** SOLID Principles.
