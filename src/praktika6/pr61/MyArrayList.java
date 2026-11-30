package praktika6.pr61;

public class MyArrayList {

    private String[] elements = new String[3];
    private int size = 0;

    public void add(String value) {

        if (size == elements.length) {
            String[] newElements = new String[elements.length * 2];

            for (int i = 0; i < elements.length; i++) {
                newElements[i] = elements[i];
            }

            elements = newElements;
        }

        elements[size] = value;
        size++;
    }

    public String get(int index) {
        return elements[index];
    }

    public int size() {
        return size;
    }

    public void remove(int index) {

        for (int i = index; i < size - 1; i++) {
            elements[i] = elements[i + 1];
        }

        size--;
    }

    public void print() {

        for (int i = 0; i < size; i++) {
            System.out.println(elements[i]);
        }
    }
}