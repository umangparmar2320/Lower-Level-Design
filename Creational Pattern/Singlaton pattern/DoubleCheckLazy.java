public class DoubleCheckLazy {

    private DoubleCheckLazy() {}

    private static  class Holder{
        private static final DoubleCheckLazy Instance = new DoubleCheckLazy(); 
    }
    public static DoubleCheckLazy getInstance(){
        return Holder.Instance;
    }
}
