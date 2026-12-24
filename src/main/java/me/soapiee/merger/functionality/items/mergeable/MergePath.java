package me.soapiee.merger.functionality.items.mergeable;

import me.soapiee.merger.functionality.items.Item;

import java.util.ArrayList;

public class MergePath {

    private final ArrayList<Item> path;

    public MergePath(ArrayList<Item> path) {
        this.path = path;

        for (Item item : path) {
            if (item instanceof MergeableItem) ((MergeableItem) item).setPath(this);
        }
    }

    public Item next(Item current) {
        if (!(current instanceof MergeableItem)) return null;

        int index = path.indexOf(current);
        Item item;

        try {
            item = path.get(index + 1);
        } catch (IndexOutOfBoundsException ex) {
            item = null;
        }

        return item;
    }

    public MergeableItem previous(Item current) {

        int index = path.indexOf(current);
        Item item;

        try {
            item = path.get(index - 1);
        } catch (IndexOutOfBoundsException ex) {
            item = null;
        }

        return (MergeableItem) item;
    }

    public boolean isFirst(Item current) {
        return path.indexOf(current) == 0;
    }

    public boolean isLast(Item current) {
        return path.indexOf(current) == path.size() - 1;
    }

    public ArrayList<Item> getAllItems() {
        return path;
    }

//    private final ArrayList<MergableItem> path;
//
//    public MergePath(ArrayList<MergableItem> path) {
//        this.path = path;
//
//        for (MergableItem item : path) {
//            item.setPath(this);
//        }
//    }
//
//    public MergableItem next(MergableItem current) {
//        int index = path.indexOf(current);
//        MergableItem item;
//
//        try {
//            item = path.get(index + 1);
//        } catch (IndexOutOfBoundsException ex){
//            item = null;
//        }
//
//        return item;
//    }
//
//    public MergableItem previous(MergableItem current) {
//        int index = path.indexOf(current);
//        MergableItem item;
//
//        try {
//            item = path.get(index - 1);
//        } catch (IndexOutOfBoundsException ex){
//            item = null;
//        }
//
//        return item;
//    }
//
//    public boolean isFirst(MergableItem current) {
//        return path.indexOf(current) == 0;
//    }
//
//    public boolean isLast(MergableItem current) {
//        return path.indexOf(current) == path.size() - 1;
//    }
}
