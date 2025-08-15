// Name: Pranav Elavarthi
// Computing ID: rzg8qh@virginia.edu
// Homework Name: HW 2 - Calculator
// Resources used: None

public class Calculator {
    // Fields
    private int mem1;
    private int mem2;
    private String op;

    // Constructors
    public Calculator() {
        this.mem1 = 0;
        this.mem2 = 0;
        this.op = " ";
    }
    public Calculator(int op1, int op2, String newOp) {
        // Need to validate parameters
        if (op1 < Integer.MIN_VALUE || op1 > Integer.MAX_VALUE) {
            this.mem1 = 0;
        }
        else {
            this.mem1 = op1;
        }
        if (op2 < Integer.MIN_VALUE || op2 > Integer.MAX_VALUE) {
            this.mem2 = 0;
        }
        else {
            this.mem2 = op2;
        }
        if (newOp.equals(" ") || newOp.equals("+") || newOp.equals("-") || newOp.equals("*") || newOp.equals("/") || newOp.equals("^")) {
            this.op = newOp;
        }
        else {
            this.op = " ";
        }
    }

    // Accessor methods
    public int getMem1() {
        return this.mem1;
    }
    public int getMem2() {
        return this.mem2;
    }
    public String getOp() {
        return op;
    }

    // Mutator methods
    public void setMem1(int mem1) {
        // validate
        if (mem1 < Integer.MIN_VALUE || mem1 > Integer.MAX_VALUE) {
            this.mem1 = 0;
        }
        else {
            this.mem1 = mem1;
        }
    }
    public void setMem2(int mem2) {
        // validate
        if (mem2 < Integer.MIN_VALUE || mem2 > Integer.MAX_VALUE) {
            this.mem2 = 0;
        }
        else {
            this.mem2 = mem2;
        }
    }
    public void setOp(String newOp) {
        // validate
        if (newOp.equals("+") || newOp.equals("-") || newOp.equals("*") || newOp.equals("/") || newOp.equals("^")) {
            this.op = newOp;
        }
    }

    // toString
    public String toString() {
        return this.mem1 + " " + this.op + " " + this.mem2;
    }

    // Other methods
    public int perform() {
        if (op.equals("+")) {
            this.mem2 = this.mem1 + this.mem2;
            return this.mem2;
        }
        if (op.equals("-")) {
            this.mem2 = this.mem1 - this.mem2;
            return this.mem2;
        }
        if (op.equals("*")) {
            this.mem2 = this.mem1 * this.mem2;
            return this.mem2;
        }
        if (op.equals("^")) {
            this.mem2 = (int)(Math.pow(this.mem1, this.mem2));
            return this.mem2;
        }
        if (op.equals("/")) {
            if (this.mem2 == 0) {
                return 0;
            }
            else {
                this.mem2 = this.mem1 / this.mem2;
                return this.mem2;
            }
        }
        return 0;
    }
    public double performDiv() {
        if (this.mem2 == 0) {
            return 0.0;
        }
        double one = (double) this.mem1;
        double two = (double) this.mem2;
        return one/two;
    }
    public void swap() {
        int one = this.mem1;
        int two = this.mem2;
        this.mem1 = two;
        this.mem2 = one;
    }
}
