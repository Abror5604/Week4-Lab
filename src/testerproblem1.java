public class testerproblem1 {
        public static void main(String[] args) {
            LibraryBook lib = new LibraryBook("def", "def",-4);
            int pages = lib.setPages(200);
            if(isThick(pages)){
                System.out.println("Book is thick");
            }
            else{
                System.out.println("Book is NOT thick");
            }

        }
        public static boolean isThick(int numPages){
            if(numPages>500){
                return true;
            }
            else {
                return false;
            }
        }
}
