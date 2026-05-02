package ch11.A2;

import java.util.ArrayList;
import java.util.List;

public class File extends Entry {
    private String name;
    private int size;

    public File(String name, int size) {
        this.name = name;
        this.size = size;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getSize() {
        return size;
    }

    @Override
    protected void printList(String prefix) {
        String current = prefix + "/" + name;
        System.out.println(current + " (" + getSize() + ")");
    }

    @Override
    public List<Entry> search(String keyword) {
        List<Entry> result = new ArrayList<>();

        if (name.contains(keyword)) {
            result.add(this);
        }

        return result;
    }
}