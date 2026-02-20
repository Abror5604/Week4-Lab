public class LibraryBook {
    private String bookTitle;
    private String author;
    private int pages;

    LibraryBook(String bookTitle, String author, int pages){
        this.author=author;
        this.bookTitle=bookTitle;
        this.pages=1;
    }


    String getAuthor(){
        return this.author;
    }
    String getBookTitle(){
        return this.bookTitle;
    }
    int getPages(){
        return this.pages;
    }

    void setAuthor(String author){
        this.author=author;
    }
    void setBookTitle(String bookTitle){
        this.bookTitle=bookTitle;
    }
    int setPages(int pages){
        if(pages>0){
            this.pages=pages;
        }
        return pages;
    }

}
