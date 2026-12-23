package me.soapiee.merger.items.mergeable;

import lombok.Setter;
import me.soapiee.merger.gui.core.Icon;
import me.soapiee.merger.items.Item;

public class MergeableItem extends Item {

    @Setter public MergePath path;

    public MergeableItem(String identifier, Icon icon) {
        super(identifier, icon);
    }


//    public MergeableItem next(){ return path.next(this); }
    public Item next(){ return path.next(this); }

//    public MergeableItem previous(){
//        return path.previous(this);
//    }

    public boolean isLast(){
        return path.isLast(this);
    }
}
