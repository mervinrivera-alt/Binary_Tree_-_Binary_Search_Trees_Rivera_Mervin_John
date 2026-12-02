public class StudentAuthoredBSTTest {

    public static void main(String[] args) {
        testDeleteRootWithTwoChildren();
    }

    private static void testDeleteRootWithTwoChildren() {
        BinarySearchTree<Integer, String> tree = new BinarySearchTree<>();

        tree.put(40, "P40");
        tree.put(20, "P20");
        tree.put(70, "P70");
        tree.put(10, "P10");
        tree.put(30, "P30");
        tree.put(55, "P55");
        tree.put(85, "P85");
        tree.put(60, "P60");

        displayBeforeDeletion();

        boolean deleted = tree.delete(40);
        if (deleted) {
            System.out.println("PASS: Root 40 was deleted.");
        } else {
            System.out.println("FAIL: Root 40 was not deleted.");
        }
        String newRoot = tree.preOrder().get(0);

        if ("P55".equals(newRoot)) {
            System.out.println("PASS: Successor 55 replaced the root.");
        } else {
            System.out.println("FAIL: Expected root P55, but got " + newRoot);
        }
        String value60 = tree.get(60);

        if ("P60".equals(value60)) {
            System.out.println("PASS: Node 60 was preserved.");
        } else {
            System.out.println("FAIL: Node 60 was lost or incorrect.");
        }
        if (tree.inOrder().equals(
                java.util.Arrays.asList(
                        "P10", "P20", "P30", "P55", "P60", "P70", "P85"))) {
            System.out.println("PASS: Remaining nodes are correctly ordered.");
        } else {
            System.out.println("FAIL: Remaining nodes are incorrect.");
        }
        if (tree.inOrder().size() == 7) {
            System.out.println("PASS: Tree contains 7 nodes.");
        } else {
            System.out.println("FAIL: Incorrect number of nodes.");
        }

        displayAfterDeletion();
    }

    private static void displayBeforeDeletion() {
        System.out.println("BST BEFORE DELETION:");
        System.out.println("          40");
        System.out.println("        /    \\");
        System.out.println("      20      70");
        System.out.println("     /  \\    /  \\");
        System.out.println("   10   30  55   85");
        System.out.println("                 \\");
        System.out.println("                  60\n");
    }

    private static void displayAfterDeletion() {
        System.out.println("\nBST AFTER DELETION:");
        System.out.println("          55");
        System.out.println("        /    \\");
        System.out.println("      20      70");
        System.out.println("     /  \\    /  \\");
        System.out.println("   10   30  60   85");
    }
}