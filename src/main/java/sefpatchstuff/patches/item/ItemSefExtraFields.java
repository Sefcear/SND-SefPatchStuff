//package sefpatchstuff.patches.item;
//
//import com.bord.dice.modthedice.lib.SpireField;
//import com.bord.dice.modthedice.lib.SpirePatch;
//import com.tann.dice.gameplay.content.ent.type.HeroCol;
//import com.tann.dice.gameplay.content.item.Item;
//

// Why is this commented out?
// Because items only have a static method associated with colors.
// This basically means that all items share the same color (oversimplification)
// therefore, you can't really change the color of a single item, or at least not the easy way.\

// What was this?
// This added one new field (variable) to the Item class.

//@SpirePatch(
//        clz= Item.class,
//        method=SpirePatch.CLASS
//)
//public class ItemSefExtraFields
//{
//    public static SpireField<HeroCol> color = new SpireField<>(() -> null);
//}
//