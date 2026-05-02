package ch11.A2;

import java.util.List;

public abstract class Entry {
    private Entry parent; 

    public abstract String getName();
    public abstract int getSize();

    public void printList() {
        printList("");
    }

    protected abstract void printList(String prefix);

    public abstract List<Entry> search(String keyword);

    public void setParent(Entry parent) {
        this.parent = parent;
    }

    public String getFullName() {
        if (parent == null) {
            return "/" + getName();
        } else {
            return parent.getFullName() + "/" + getName();
        }
    }

    @Override
    public String toString() {
        return getName() + " (" + getSize() + ")";
    }
}