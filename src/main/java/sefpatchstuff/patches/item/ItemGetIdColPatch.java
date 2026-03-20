//package sefpatchstuff.patches.item;
//
//import com.badlogic.gdx.graphics.Color;
//import com.bord.dice.modthedice.lib.SpirePatch;
//import com.bord.dice.modthedice.lib.SpirePrefixPatch;
//import com.bord.dice.modthedice.lib.SpireReturn;
//import com.tann.dice.gameplay.content.item.Item;
//import sefpatchstuff.patches.mod.ModifierSefExtraFields;
//

// Why is this commented out?
// Read the comment in ItemSefExtraFields.java

//@SpirePatch(clz = Item.class, method = "getIdCol")
//public class ItemGetIdColPatch {
//
//    @SpirePrefixPatch
//    public static SpireReturn<Color> Prefix(Item __instance){
//        if (ModifierSefExtraFields.color.get(__instance) == null){
//            return SpireReturn.Continue();
//        }
//        else {
//            return SpireReturn.Return(ModifierSefExtraFields.color.get(__instance).col);
//        }
//    }
//}
//