package ch11.A2;

import java.util.ArrayList;
import java.util.List;

public class Directory extends Entry {
    private String name;
    private List<Entry> directory = new ArrayList<>();

    public Directory(String name) {
        this.name = name;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getSize() {
        int size = 0;
        for (Entry entry: directory) {
            size += entry.getSize();
        }
        return size;
    }

    @Override
    protected void printList(String prefix) {
        String current = prefix + "/" + name;
        System.out.println(current + " (" + getSize() + ")");

        for (Entry entry : directory) {
            entry.printList(current);
        }
    }

    public Entry add(Entry entry) {
        entry.setParent(this); 
        directory.add(entry);
        return this;
    }

    @Override
    public List<Entry> search(String keyword) {
        List<Entry> result = new ArrayList<>();

        if (name.contains(keyword)) {
            result.add(this);
        }

        for (Entry entry : directory) {
            result.addAll(entry.search(keyword));
        }

        return result;
    }
}