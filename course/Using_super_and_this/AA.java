class AA {
    int a;
    int b;
    int c;
    int z;

    public AA() {
        z = 1;
    }

    public AA(int a) {
        this();
        this.a = a;
    }

    public AA(int a, int b) {
        this(a);
        this.b = b;
    }

    public AA(int a, int b, int c) {
        this(a, b);
        this.c = c;
    }
}