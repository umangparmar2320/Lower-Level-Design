public class EagerSinglaton {
    private  static  final EagerSinglaton  eg = new EagerSinglaton();
    // private constructor
    private EagerSinglaton(){
        // Declaring it private prevents creation of its object using the new keyword
    }
    // Method to get the instance of class
    public static EagerSinglaton getInstance(){
        return eg;
    } 
}
