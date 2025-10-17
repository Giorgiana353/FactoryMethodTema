public abstract class DocumentCreator {

    public abstract Document createDocument();

    public void export() {
        Document doc = createDocument();
        doc.generate();
        System.out.println("documentul a fost exportat cu succes");
    }
}