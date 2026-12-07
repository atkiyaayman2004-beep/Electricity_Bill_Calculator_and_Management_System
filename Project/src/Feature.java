public abstract class Feature {
    protected final FileManager files;
    protected Feature(FileManager files){this.files=files;}
    public abstract String getName();
}
