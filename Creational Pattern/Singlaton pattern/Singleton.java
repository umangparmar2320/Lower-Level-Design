public class Singleton {
     private static Singleton instance;

     private Singleton(){

     }
     // Thread safe lazy loading
     public static synchronized Singleton getInstance(){
          if(instance == null){
               instance = new Singleton();
          }
          return instance;
     }
}
