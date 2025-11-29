// -------------------------------------------------------------------------
/**
 * Implements the sparse matrix that holds values and points to the nodes
 * right and down of the said value
 *
 * @author Pranav Harish
 * @version Sep 10, 2025
 */
public class SparseMatrix {
    private static class Node {
        int row;
        int col;
        int value;
        Node right;
        Node down;

        Node(int row, int col, int value) {
            this.row = row;
            this.col = col;
            this.value = value;
        }
    }

    private Node head;

    // ----------------------------------------------------------
    /**
     * Create a new SparseMatrix object.
     */
    public SparseMatrix() {
        head = new Node(-1, -1, 0);
    }


    private Node getRowHeader(int row) {
        Node prev = head;
        Node curr = head.down;
        while (curr != null && curr.row < row) {
            prev = curr;
            curr = curr.down;
        }
        if (curr == null || curr.row > row) {
            Node newRow = new Node(row, -1, 0);
            newRow.down = curr;
            prev.down = newRow;
            return newRow;
        }
        return curr;
    }


    private Node getColHeader(int col) {
        Node prev = head;
        Node curr = head.right;
        while (curr != null && curr.col < col) {
            prev = curr;
            curr = curr.right;
        }
        if (curr != null && curr.col == col) {
            return curr;
        }
        Node newCol = new Node(-1, col, 0);
        newCol.right = curr;
        prev.right = newCol;
        return newCol;
    }


    // ----------------------------------------------------------
    /**
     *
     * Inserts value at the specified row and column also links current node
     * to previous node
     *
     * @param row
     *            rows of the matrix
     * @param col
     *            column of the matrix
     * @param value
     *            value of the node pointed to by the row and column
     * @return false if any of the validations fail, true otherwise
     */
    public boolean insert(int row, int col, int value) {
        if (row <= 0 || col <= 0 || value < 1 || value > 10) {
            return false;
        }
        Node rowHead = getRowHeader(row);
        Node colHead = getColHeader(col);
        Node rPrev = rowHead;
        Node rCurr = rowHead.right;
        while (rCurr != null && rCurr.col < col) {
            rPrev = rCurr;
            rCurr = rCurr.right;
        }
        if (rCurr == null || rCurr.col > col) {
            Node newNode = new Node(row, col, value);
            newNode.right = rCurr;
            rPrev.right = newNode;
            Node cPrev = colHead;
            Node cCurr = colHead.down;
            while (cCurr != null && cCurr.row < row) {
                cPrev = cCurr;
                cCurr = cCurr.down;
            }
            newNode.down = cCurr;
            cPrev.down = newNode;
        }
        else {
            rCurr.value = value;
        }
        return true;
    }


    // ----------------------------------------------------------
    /**
     * Prints all non-zero values in the Sparse Matrix in the specified
     * format
     *
     * @return finalString
     */
    public String printAllNodes() {
        StringBuilder sb = new StringBuilder();
        Node rowHead = head.down; // start from first row header
        while (rowHead != null) {
            Node curr = rowHead.right; // traverse all nodes in this row
            boolean rowPrinted = true;
            while (curr != null) {
                if (rowPrinted) {
                    sb.append(curr.row).append(": ");
                    rowPrinted = false;
                }
                sb.append("(").append(curr.col).append(", ").append(curr.value)
                    .append(") ");
                curr = curr.right;
            }
            rowHead = rowHead.down; // move to next row header
            sb.append("\n");
        }
        return sb.toString();
    }


    // ----------------------------------------------------------
    /**
     * Returns a string of numbers least to greatest given a specified row
     *
     * @param row
     *            row that the values are being returned
     * @return string of values else null when row not found
     */
    public String getRowValues(int row) {
        Node curr = head.down;
        StringBuilder sb = new StringBuilder("");
        while (curr != null && curr.row < row) {
            curr = curr.down;
        }
        // curr.right == null check fixes the empty row: test
        if (curr == null || curr.row > row || curr.right == null) {
            return null;
        }
        sb.append(curr.row).append(":");
        while (curr.right != null) {
            curr = curr.right;
            sb.append(" ").append(curr.value);
        }
        return sb.toString();
    }


    // ----------------------------------------------------------
    /**
     * Returns a string of numbers least to greatest given a specified
     * column
     *
     * @param col
     *            column that the values are being returned
     * @return string of values else null when column not found
     */
    public String getColValues(int col) {
        Node curr = head.right;
        StringBuilder sb = new StringBuilder("");
        while (curr != null && curr.col < col) {
            curr = curr.right;
        }
        // curr.down == null prevents empty col: to be printed
        if (curr == null || curr.col > col || curr.down == null) {
            return null;
        }
        sb.append(curr.col + ":");
        while (curr.down != null) {
            curr = curr.down;
            sb.append(" ").append(curr.value);
        }
        return sb.toString();
    }


    // ----------------------------------------------------------
    /**
     * removes and entire row from the matrix that is specified
     *
     * @param row
     *            row that is being removed
     * @return true when row is deleted false if row is non-existent
     */
    public boolean removeRow(int row) {
        Node curr = head.down;
        Node prev = head;
        // Find row header
        while (curr != null && curr.row < row) {
            prev = curr;
            curr = curr.down;
        }
        if (curr == null || curr.row > row) {
            return false; // row does not exist
        }
        // Step 1: For each node in this row, unlink from its column
        Node rNode = curr.right;
        if (rNode == null) {
            // no nodes in this row
            return false;
        }
        while (rNode != null) {
            Node colHead = head.right;
            while (colHead != null && colHead.col < rNode.col) {
                colHead = colHead.right;
            }
            if (colHead != null && colHead.col == rNode.col) {
                Node cPrev = colHead;
                Node cCurr = colHead.down;
                while (cCurr != null && cCurr.row < row) {
                    cPrev = cCurr;
                    cCurr = cCurr.down;
                }
                if (cCurr != null && cCurr.row == row) {
                    cPrev.down = cCurr.down; // unlink vertically
                }
            }
            rNode = rNode.right;
        }
        // Step 2: Unlink the row header itself
        prev.down = curr.down;
        return true;
    }


    // ----------------------------------------------------------
    /**
     * removes and entire column from the matrix that is specified
     *
     * @param col
     *            col that is being removed
     * @return true when column is deleted false when it is non-existent
     */
    public boolean removeCol(int col) {
        Node curr = head.right;
        Node prev = head;
        // Find the column header
        while (curr != null && curr.col < col) {
            prev = curr;
            curr = curr.right;
        }
        if (curr == null || curr.col > col) {
            return false; // column does not exist
        }
        // Step 1: Unlink all nodes in this column from their respective rows
        Node cNode = curr.down;
        if (cNode == null) {
            // no nodes in this column
            return false;
        }
        while (cNode != null) {
            Node rowHead = head.down;
            while (rowHead != null && rowHead.row < cNode.row) {
                rowHead = rowHead.down;
            }
            if (rowHead != null && rowHead.row == cNode.row) {
                Node rPrev = rowHead;
                Node rCurr = rowHead.right;
                while (rCurr != null && rCurr.col < col) {
                    rPrev = rCurr;
                    rCurr = rCurr.right;
                }
                if (rCurr != null && rCurr.col == col) {
                    rPrev.right = rCurr.right; // unlink horizontally
                }
            }
            cNode = cNode.down;
        }
        // Step 2: Unlink the column header itself
        prev.right = curr.right;
        return true;
    }


    // ----------------------------------------------------------
    /**
     *
     * removes a node given a row and column
     *
     * @param row
     *            row of the node that needs to be deleted
     * @param col
     *            column of the node that needs to be deleted
     * @return true when node is successfully deleted false when row does not
     *         exist
     */
    public boolean removeNode(int row, int col) {
        Node rowHead = head.down;
        while (rowHead != null && rowHead.row < row) {
            rowHead = rowHead.down;
        }
        if (rowHead == null || rowHead.row > row) {
            return false;
        }
        Node rPrev = rowHead;
        Node rCurr = rowHead.right;
        while (rCurr != null && rCurr.col < col) {
            rPrev = rCurr;
            rCurr = rCurr.right;
        }
        if (rCurr == null || rCurr.col > col) {
            return false;
        }
        rPrev.right = rCurr.right;
        Node colHead = head.right;
        while (colHead != null && colHead.col < col) {
            colHead = colHead.right;
        }
        if (colHead != null && colHead.col == col) {
            Node cPrev = colHead;
            Node cCurr = colHead.down;
            while (cCurr != null && cCurr.row < row) {
                cPrev = cCurr;
                cCurr = cCurr.down;
            }
            if (cCurr == null || cCurr.row > row) {
                return false;
            }
            else {
                cPrev.down = cCurr.down;
                return true;
            }
        }
        else {
            return false;
        }
    }


    // ----------------------------------------------------------
    /**
     * finds most similar rows
     *
     * @param row
     *            row that is being used to find similarity score
     * @return similarity score
     */
    public int getMostSimilarRow(int row) {
        Node targetRow = head.down;
        while (targetRow != null && targetRow.row < row) {
            targetRow = targetRow.down;
        }
        if (targetRow == null || targetRow.row != row) {
            return -1;
        }
        int mostSimilarRow = -1;
        double minSimilarityScore = Double.MAX_VALUE;
        Node otherRow = head.down;
        while (otherRow != null) {
            if (otherRow.row != row) {
                Node nodeX = targetRow.right;
                Node nodeY = otherRow.right;
                double sumDiff = 0.0;
                int sharedCol = 0;
                while (nodeX != null && nodeY != null) {
                    if (nodeX.col == nodeY.col) {
                        sumDiff += Math.abs(nodeX.value - nodeY.value);
                        sharedCol++;
                        nodeX = nodeX.right;
                        nodeY = nodeY.right;
                    }
                    else if (nodeX.col < nodeY.col) {
                        nodeX = nodeX.right;
                    }
                    else {
                        nodeY = nodeY.right;
                    }
                }
                if (sharedCol > 0) {
                    double similarityScore = sumDiff / sharedCol;
                    if (similarityScore < minSimilarityScore) {
                        minSimilarityScore = similarityScore;
                        mostSimilarRow = otherRow.row;
                    }
                }
            }
            otherRow = otherRow.down;
        }
        return mostSimilarRow;
    }


    // ----------------------------------------------------------
    /**
     * finds most similar columns
     *
     * @param col
     *            column that is being used to find similarity score
     * @return similarity score
     */
    public int getMostSimilarCol(int col) {
        Node targetCol = head.right; // point to starting column
        // traversing through matrix horizontally until target node is found
        while (targetCol != null && targetCol.col < col) {
            targetCol = targetCol.right;
        }
        // if column is not found return -1
        if (targetCol == null || targetCol.col != col) {
            return -1;
        }
        int mostSimilarCol = -1;
        double minSimilarityScore = Double.MAX_VALUE;
        Node otherCol = head.right;
        // finding other rows that share the column with target node
        while (otherCol != null) {
            if (otherCol.col != col) {
                Node nodeX = targetCol.down;
                Node nodeY = otherCol.down;
                double sumDiff = 0.0;
                int sharedRow = 0;
                // traverses rows and finds sum of absolute
                // differences between the values until end of matrix in reached
                while (nodeX != null && nodeY != null) {
                    // if both columns have non-zero values for the same row,
                    // choose them for similarity score calculation
                    if (nodeX.row == nodeY.row) {
                        sumDiff += Math.abs(nodeX.value - nodeY.value);
                        sharedRow++;
                        nodeX = nodeX.down;
                        nodeY = nodeY.down;
                    }
                    else if (nodeX.row < nodeY.row) {
                        nodeX = nodeX.down;
                    }
                    else {
                        nodeY = nodeY.down;
                    }
                }
                // checks if a column is not shared by any row
                if (sharedRow > 0) {
                    double similarityScore = sumDiff / sharedRow;
                    if (similarityScore < minSimilarityScore) {
                        minSimilarityScore = similarityScore;
                        mostSimilarCol = otherCol.col;
                    }
                }
            }
            otherCol = otherCol.right;
        }
        return mostSimilarCol;
    }
}
