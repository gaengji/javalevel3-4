package generics;

    public class Box <T, U>{
        public T getItem1;
        public U getItem2;

        public Box(T getItem1, U getItem2) {
            this.getItem1 = getItem1;
            this.getItem2 = getItem2;

        }

        public void displayItems(){
            System.out.println("Item 1 : " + getItem1 + " Item 2 : " + getItem2);
        }
    }


