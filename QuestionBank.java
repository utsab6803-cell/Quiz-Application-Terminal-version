import java.util.ArrayList;
import java.util.List;

/** All quiz questions, grouped by category. */
public class QuestionBank {

    public static class Question {
        public final String text;
        public final String[] options;
        public final String answer;

        Question(String text, String[] options, String answer) {
            this.text = text;
            this.options = options;
            this.answer = answer;
        }
    }

    public static final String[] CATEGORIES = {"Java", "General Knowledge", "Math"};

    private static Question q(String text, String a, String b, String c, String d, String answer) {
        return new Question(text, new String[]{a, b, c, d}, answer);
    }

    public static List<Question> get(int categoryIndex) {
        List<Question> l = new ArrayList<>();
        if (categoryIndex == 0) {
            l.add(q("Which is used to find and fix bugs in Java programs?", "JVM", "JDB", "JDK", "JRE", "JDB"));
            l.add(q("What is the return type of hashCode()?", "int", "Object", "long", "void", "int"));
            l.add(q("Which package has Random class?", "java.util", "java.lang", "java.awt", "java.io", "java.util"));
            l.add(q("An interface with no methods is?", "Runnable", "Abstract", "Marker", "CharSequence", "Marker"));
            l.add(q("String using 'new' is stored in?", "Stack", "String pool", "Heap", "Code Segment", "Heap"));
            l.add(q("Which is a marker interface?", "Runnable", "Remote", "Readable", "Result", "Remote"));
            l.add(q("Keyword to use package features?", "import", "package", "extends", "export", "import"));
            l.add(q("In Java, JAR stands for?", "Java Archive Runner", "Java Archive", "Java Application Resource", "Java App Runner", "Java Archive"));
            l.add(q("Which is mutable in Java?", "StringBuilder", "Short", "Byte", "String", "StringBuilder"));
            l.add(q("What leads to Java's portability?", "Bytecode in JVM", "Applet", "Exception handling", "Dynamic binding", "Bytecode in JVM"));
        } else if (categoryIndex == 1) {
            l.add(q("Who is known as the Father of the Nation (India)?", "Subhash Chandra Bose", "Jawaharlal Nehru", "Mahatma Gandhi", "B. R. Ambedkar", "Mahatma Gandhi"));
            l.add(q("Which planet is known as the Red Planet?", "Earth", "Mars", "Jupiter", "Saturn", "Mars"));
            l.add(q("What is the capital of France?", "Madrid", "Berlin", "Paris", "Rome", "Paris"));
            l.add(q("Which festival is known as the festival of lights?", "Holi", "Diwali", "Eid", "Navratri", "Diwali"));
            l.add(q("Who wrote the Indian National Anthem?", "Bankim Chandra", "Tagore", "Premchand", "Naidu", "Tagore"));
            l.add(q("Which is the largest ocean on Earth?", "Indian", "Pacific", "Arctic", "Atlantic", "Pacific"));
            l.add(q("Which gas do plants absorb?", "Oxygen", "Carbon Dioxide", "Nitrogen", "Hydrogen", "Carbon Dioxide"));
            l.add(q("Taj Mahal is located in?", "Delhi", "Mumbai", "Agra", "Jaipur", "Agra"));
            l.add(q("Which country is called the Land of Rising Sun?", "China", "Thailand", "Japan", "Korea", "Japan"));
            l.add(q("What is the full form of GDP?", "Gross Domestic Product", "Global Data Position", "Graph Development Plan", "Gross Data Production", "Gross Domestic Product"));
        } else {
            l.add(q("What is 12 + 8?", "20", "22", "19", "21", "20"));
            l.add(q("What is 15 - 7?", "9", "8", "7", "6", "8"));
            l.add(q("What is 9 x 3?", "27", "26", "24", "30", "27"));
            l.add(q("What is 20 / 4?", "6", "4", "5", "3", "5"));
            l.add(q("What is the square of 5?", "15", "20", "10", "25", "25"));
            l.add(q("What is the cube of 2?", "8", "6", "4", "12", "8"));
            l.add(q("What is 100 - 55?", "40", "45", "50", "60", "45"));
            l.add(q("What is 7 x 6?", "42", "36", "48", "40", "42"));
            l.add(q("What is 10 + 15 - 5?", "20", "25", "15", "18", "20"));
            l.add(q("What is 144 / 12?", "12", "10", "14", "13", "12"));
        }
        return l;
    }
}