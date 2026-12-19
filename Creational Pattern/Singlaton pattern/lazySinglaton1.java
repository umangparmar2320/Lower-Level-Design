public class lazySinglaton1 {
    private static lazySinglaton1 ls;

    private lazySinglaton1(){

    }
    public static lazySinglaton1 getInstance(){
        // If the object is not created
        if(ls != null){
            ls = new lazySinglaton1();
        }
        return  ls;
    }
}
