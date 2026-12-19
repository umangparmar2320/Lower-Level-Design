public class DoubleCheckLazy {
    private static volatile DoubleCheckLazy instance; 

    private static  class Holder{
        private static final DoubleCheckLazy Instance = new DoubleCheckLazy(); 
    }
    public static DoubleCheckLazy getInstance(){
        return Holder.Instance;
    }
}
