package sefpatchstuff.init;

import basemod.pipes.*;
import com.tann.dice.gameplay.content.item.Item;

import java.util.List;

public class PipeItems implements IInitializeItemPipes {
    // public static List<String> togs = new ArrayList<>();

    @Override
    public void initialize() {
        // Why is this commented out?
        // Read the comment in ItemSefExtraFields.java

        //PipeItem.pipes.add(new PipeItemCol());
    }

    @Override
    public void modifyHiddenModifiers(List<Item> list) {}
}
