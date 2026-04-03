package algs11;
import org.junit.Test;
import static org.junit.Assert.*;

public class TreeTest {

    @Test
    public void testSize(){
 
        assertEquals(1, new Node(5).size());

        Node root = new Node(5, new Node(3), new Node(7));
        assertEquals(3, root.size());

        Node root1 = new Node(5, new Node(3, new Node(1), new Node(2)), new Node(7));
        assertEquals(5, root1.size());

    }

    public void testmaxDepth(){
        assertEquals(1, new Node(5).maxDepth());

        Node root = new Node(5, new Node(3), new Node(7));
        assertEquals(2, root.maxDepth());

        Node root1 = new Node(5, new Node(3, new Node(1), new Node(2)), new Node(7));
        assertEquals(3, root1.maxDepth());

    }

    public void testMirror(){
        Node root = new Node(5, new Node(3), new Node(7));
        Node rootMirror = new Node(5, new Node(7), new Node(3));

        assertEquals(root, rootMirror);

        // Pl check this test
        Node root1 = new Node(5, new Node(3, new Node(1), new Node(2)), new Node(7));
        Node root1Mirror = new Node(5, new Node(7), new Node(3, new Node(2), new Node(1)));
        assertEquals(root, root1.mirror());

    }
 
    public void testSame(){
        Node root = new Node(5);
        assertEquals(false, root.sameTree(null));
        assertEquals(true, root.sameTree(root));
        assertEquals(true, root.sameTree(new Node(5)));
        
    }
    
}
