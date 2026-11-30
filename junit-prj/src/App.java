public class App {
    public static void main(String[] args){
        GradeConverter converter = new GradeConverter();
        for (int i=10; i<105; i++){
            System.out.println(i+";" + converter.convert(i));
        }
    }
}

