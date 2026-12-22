import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;

class TreeType{
    private String name;
    private String color;
    private String texture;

    public TreeType(String name,String color,String texture){
        this.texture = texture;
        this.name = name;
        this.color = color;
    }
    public void Draw(int x, int y){
        System.out.println("Drawing " + color + " " + texture + " " + name + " tree at (" + x + ", " + y + ")");
    }
}
class Tree{
    private int x;
    private int y;
    
    private TreeType t;

    public Tree(int x, int y, TreeType treeType) {
        this.x = x;
        this.y = y;
        this.t = treeType;
    }

    public void draw() {
        t.Draw(x, y);
    }
}

class TreeFactory{
    static Map<String,TreeType> treeTypeMap = new HashMap<>();

    public static TreeType getTreeType(String name, String color, String texture) {
        String key = name + " - " + color + " - " + texture;
 
        if (!treeTypeMap.containsKey(key)) {
            treeTypeMap.put(key, new TreeType(name, color, texture));
        }
        return treeTypeMap.get(key);
    }

}
class Forest{
    private List<Tree> trees = new ArrayList<>();
    public void plantTree(int x, int y, String name, String color, String texture) {
        Tree tree = new Tree(x, y, TreeFactory.getTreeType(name, color, texture));
        trees.add(tree);
    }
 
    public void draw() {
        for (Tree tree : trees) {
            tree.draw();
        }
    }
}
public class FlyweightPattern {
    public static void main(String[] args) {
        Forest forest = new Forest();
        
        // Planting 1 million trees
        for(int i = 0; i < 1000000; i++) {
            forest.plantTree(i, i, "Oak", "Green", "Rough");
        }
        
        System.out.println("Planted 1 million trees.");
    }
}
