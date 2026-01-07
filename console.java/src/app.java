class app {
    int id;
    String name;
    boolean issued;

    app(int id, String name, boolean issued) {
        this.id = id;
        this.name = name;
        this.issued = issued;
    }

    @Override
    public String toString() {
        return id + "," + name + "," + issued;
    }
}
