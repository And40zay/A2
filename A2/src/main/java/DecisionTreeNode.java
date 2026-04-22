import java.util.HashMap;
import java.util.Map;

public class DecisionTreeNode {
    int featureIndex = -1;            // index of feature used to split, -1 for leaf | 
    String featureName = null;        // optional human-readable name
    boolean isLeaf = false;             //contains decision nodes & leaf nodes
    Death_Event prediction = null;    // non-null for leaf nodes
    double informationGain = 0.0;
    double value;

    // for binary splits (convenience)
    DecisionTreeNode left = null;     // e.g. "no" / first branch
    DecisionTreeNode right = null;    // e.g. "yes" / second branch

    // for multi-way splits (categorical attributes)
    Map<String, DecisionTreeNode> children = null;

    public DecisionTreeNode() {
        // default constructor
        this.informationGain = 0.0;
        this.value = 0.0;
    }
    public DecisionTreeNode(int featureIndex, String featureName, double value) {
        this.featureIndex = featureIndex;
        this.featureName = featureName;
        this.isLeaf = false;
        this.children = new HashMap<>();
        this.informationGain = 0.0;
        this.value = value;
    }

    // leaf constructor
    public DecisionTreeNode(Death_Event prediction) {
        this.isLeaf = true;
        this.prediction = prediction;
        this.informationGain = 0.0;
        this.value = 0.0;
    }

    // internal node constructor
    public DecisionTreeNode(int featureIndex, String featureName) {
        this.featureIndex = featureIndex;
        this.featureName = featureName;
        this.isLeaf = false;
        this.children = new HashMap<>();
        this.informationGain = 0.0;
        this.value = 0.0;
    }

    public void addChild(String key, DecisionTreeNode child) 
    {
        if (children == null) 
        {
            children = new HashMap<>();
        }
        children.put(key, child);
    }

    public DecisionTreeNode getChild(String key) 
    {
        return children == null ? null : children.get(key);
    }
    public void setInformationGain(double informationGain) {
        this.informationGain = informationGain;
    }
    public double getValue() {
        return value;
    }
    public void setValue(double value) {
        this.value = value;
    }
    public String getFeatureName() {
        return featureName;
    }
    public int getFeatureIndex() {
        return featureIndex;
    }
    public boolean isLeaf() {
        return isLeaf;
    }
    public Death_Event getPrediction() {
        return prediction;
    }
    public Map<String, DecisionTreeNode> getChildren() {
        return children;
    }
    public void setPrediction(Death_Event prediction) {
        this.prediction = prediction;
    }
    public void setLeaf(boolean isLeaf) {
        this.isLeaf = isLeaf;
    }
    public void setFeatureIndex(int featureIndex) {
        this.featureIndex = featureIndex;
    }
    public void setFeatureName(String featureName) {
        this.featureName = featureName;
    }
    public void setChildren(Map<String, DecisionTreeNode> children) {
        this.children = children;
    }
    public double getInformationGain() {
        return informationGain;
    }
    public DecisionTreeNode getLeft() {
        return left;
    }
    public DecisionTreeNode getRight() {
        return right;
    }

    @Override
    public String toString() {
        if (isLeaf) {
            return "Leaf: " + prediction;
        } else if (children != null) {
            return "Node: " + featureName + " (" + featureIndex + "), children=" + children.keySet();
        } else {
            return "Node: " + featureName + " (" + featureIndex + ")";
        }
    }
}