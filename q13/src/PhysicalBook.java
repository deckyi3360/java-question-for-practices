class PhysicalBook implements Searchable {

    private String title;

    public PhysicalBook(String title) {
        this.title = title;
    }

    @Override
    public void search(String keyword) {
        if (title.toLowerCase().contains(keyword.toLowerCase())) {
            System.out.println("Physical Book found: " + title);
        } else {
            System.out.println("Physical Book not found for keyword: " + keyword);
        }
    }
}
