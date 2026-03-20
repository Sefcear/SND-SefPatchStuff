package sefpatchstuff.patches.mod;

import com.badlogic.gdx.graphics.Color;
import com.bord.dice.modthedice.lib.SpirePatch;
import com.bord.dice.modthedice.lib.SpirePrefixPatch;
import com.bord.dice.modthedice.lib.SpireReturn;
import com.tann.dice.gameplay.modifier.Modifier;

@SpirePatch(clz = Modifier.class, method = "getBorderColour")
public class ModifierGetBorderColourPatch {

    @SpirePrefixPatch
    public static SpireReturn<Color> Prefix(Modifier __instance){
        if (ModifierSefExtraFields.color.get(__instance) == null){
            return SpireReturn.Continue();
        }
        else {
            return SpireReturn.Return(ModifierSefExtraFields.color.get(__instance).col);
        }
    }
}
