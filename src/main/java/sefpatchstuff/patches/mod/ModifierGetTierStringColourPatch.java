package sefpatchstuff.patches.mod;

import com.bord.dice.modthedice.lib.SpirePatch;
import com.bord.dice.modthedice.lib.SpirePrefixPatch;
import com.bord.dice.modthedice.lib.SpireReturn;
import com.tann.dice.gameplay.content.ent.type.HeroCol;
import com.tann.dice.gameplay.modifier.Modifier;
import com.tann.dice.gameplay.modifier.ModifierType;

// Why are there two defined but unused methods here?
// I'm intending to use them when a way to add custom options is figured out.
// For now, I've just chosen what the default option likely will be if/when that happens.

// What is this class for?
// This is used to change the color of the "tier" (points) number of the modifier
// As well as adding a plus or a minus to make the custom tier easier to understand.
// Also for setting custom tier text, if present.

@SpirePatch(clz = Modifier.class, method = "getTierString")
public class ModifierGetTierStringColourPatch {

    //@SpirePrefixPatch
    //public static SpireReturn<String> Prefix(Modifier __instance){
    //    HeroCol col = ModifierSefExtraFields.color.get(__instance);
    //    if (col == null){
    //        return SpireReturn.Continue();
    //    }
    //    else {
    //        int tier = __instance.getTier();
    //        if (tier == 0
    //                || (tier > 0 && col.col != ModifierType.Blessing.getC())
    //                || (tier < 0 && col.col != ModifierType.Curse.getC())){
    //            return SpireReturn.Return("["+col.name()+"]"+(tier > 0 ? "+" : "")+(__instance.getMType() == ModifierType.Unrated ? "/" : String.valueOf(tier))+"[cu]");
    //        }
    //        return SpireReturn.Continue();
    //        //return SpireReturn.Return(ModifierSefExtraFields.color.get(__instance));
    //    }
    //}

    // @SpirePrefixPatch
    // public static SpireReturn<String> Prefix(Modifier __instance){
    //     HeroCol col = ModifierSefExtraFields.color.get(__instance);
    //     if (col == null){
    //         return SpireReturn.Continue();
    //     }
    //     else {
    //         int tier = __instance.getTier();
    //         return SpireReturn.Return("["+col.name()+"]"+(tier > 0 ? "+" : "")+(__instance.getMType() == ModifierType.Unrated ? "/" : String.valueOf(tier))+"[cu]");
    //         //return SpireReturn.Return(ModifierSefExtraFields.color.get(__instance));
    //     }
    // }

    public static String getTierStringModColOnly(Modifier __instance) {
        HeroCol col = ModifierSefExtraFields.color.get(__instance);
        if (col == null) {
            return null;
        } else {
            int tier = __instance.getTier();
            if (tier == 0
                    || (tier > 0 && col.col != ModifierType.Blessing.getC())
                    || (tier < 0 && col.col != ModifierType.Curse.getC())) {
                return "[" + col.name() + "]" + (tier > 0 ? "+" : "") + (__instance.getMType() == ModifierType.Unrated ? "/" : String.valueOf(tier)) + "[cu]";
            }
            return null;
        }
    }

    public static String getTierStringPlusMinusFullColor(Modifier __instance){
        HeroCol col = ModifierSefExtraFields.color.get(__instance);
        ModifierType mt = __instance.getMType();
        if (col == null){
            switch (mt){
                case Unrated: col = HeroCol.orange; break;
                case Tweak: col = HeroCol.yellow; break;
                case Curse: col = HeroCol.purple; break;
                case Blessing: col = HeroCol.green; break;
            }
        }
        int tier = __instance.getTier();
        return "["+col.name()+"]"+(tier > 0 ? "+" : "")+(__instance.getMType() == ModifierType.Unrated ? "/" : String.valueOf(tier))+"[cu]";
    }

    public static String getTierVanillaPlusMinusCustom(Modifier __instance){
        HeroCol col = ModifierSefExtraFields.color.get(__instance);
        if (col == null){
            return null;
        }
        else {
            int tier = __instance.getTier();
            if (tier == 0
                    || (tier > 0 && col.col != ModifierType.Blessing.getC())
                    || (tier < 0 && col.col != ModifierType.Curse.getC())){
                return "["+col.name()+"]"+(tier > 0 ? "+" : "")+(__instance.getMType() == ModifierType.Unrated ? "/" : String.valueOf(tier))+"[cu]";
            }
            return null;
        }
    }

    @SpirePrefixPatch
    public static SpireReturn<String> Prefix(Modifier __instance){
        String rt = ModifierSefExtraFields.tierText.get(__instance);
        if (rt != null){
            return SpireReturn.Return(rt);
        }

        // Default for now
        String str = getTierVanillaPlusMinusCustom(__instance);

        if (str == null){
            return SpireReturn.Continue();
        }
        return SpireReturn.Return(str);
    }
}
