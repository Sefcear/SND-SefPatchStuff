//package sefpatchstuff.patches.mod;
//
//import com.badlogic.gdx.graphics.Color;
//import java.lang.reflect.Field;
//import com.bord.dice.modthedice.lib.SpirePatch;
//import com.bord.dice.modthedice.lib.SpirePrefixPatch;
//import com.bord.dice.modthedice.lib.SpireReturn;
//import com.tann.dice.gameplay.modifier.Modifier;
//
//@SpirePatch(clz = Modifier.class, method = "getFloatTier")
//public class ModifierGetFloatTierPatch {
//

// Why is this commented out?
// Because I didn't use this. Reflection is slow + I didn't really need this anyway.

//    @SpirePrefixPatch
//    public static SpireReturn<Float> Prefix(Modifier __instance) {
//        try {
//            Field f = Modifier.class.getDeclaredField("floatTier");
//            f.setAccessible(true);
//            float tier = f.getFloat(__instance);
//            return SpireReturn.Return(tier);
//        } catch (Exception e) {
//            // e.printStackTrace();
//        }
//
//        return SpireReturn.Continue();
//    }
//}