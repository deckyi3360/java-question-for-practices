class EBook implements Searchable {

    private String title;

    public EBook(String title) {
        this.title = title;
    }

    @Override
    public void search(String keyword) {
        if (title.toLowerCase().contains(keyword.toLowerCase())) {
            System.out.println("EBook found: " + title);
        } else {
            System.out.println("EBook not found for keyword: " + keyword);
        }
    }
}
