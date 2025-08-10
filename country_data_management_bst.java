class Country {
    String name;
    int population;

    public Country(String name, int population) {
        this.name = name;
        this.population = population;
    }

    public String toString() {
        return name + " (" + population + ")";
    }
}

class BNode {
    Country data;
    BNode left, right;

    public BNode(Country data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}

class BSTCountry {
    BNode root;

    public BSTCountry() {
        root = null;
    }

    public void insert(Country country) {
        root = insertRec(root, country);
    }

    private BNode insertRec(BNode node, Country country) {
        if (node == null) {
            return new BNode(country);
        }
        if (country.population < node.data.population) {
            node.left = insertRec(node.left, country);
        } else {
            node.right = insertRec(node.right, country);
        }
        return node;
    }

    public void inOrder() {
        System.out.println("Countries in ascending order of population:");
        inOrderRec(root);
        System.out.println();
    }

    private void inOrderRec(BNode node) {
        if (node != null) {
            inOrderRec(node.left);
            System.out.println(node.data);
            inOrderRec(node.right);
        }
    }

    public Country findMin() {
        if (root == null) return null;
        BNode current = root;
        while (current.left != null) {
            current = current.left;
        }
        return current.data;
    }

    public Country findMax() {
        if (root == null) return null;
        BNode current = root;
        while (current.right != null) {
            current = current.right;
        }
        return current.data;
    }

    public static void main(String[] args) {
        BSTCountry bst = new BSTCountry();

        bst.insert(new Country("India", 1400000000));
        bst.insert(new Country("USA", 331000000));
        bst.insert(new Country("China", 1440000000));
        bst.insert(new Country("Brazil", 213000000));
        bst.insert(new Country("Nigeria", 206000000));

        bst.inOrder();
        System.out.println("Country with minimum population: " + bst.findMin());
        System.out.println("Country with maximum population: " + bst.findMax());
    }
}
