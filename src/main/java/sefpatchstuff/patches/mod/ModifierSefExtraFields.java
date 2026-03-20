package sefpatchstuff.patches.mod;

import com.bord.dice.modthedice.lib.SpireField;
import com.bord.dice.modthedice.lib.SpirePatch;
import com.tann.dice.gameplay.content.ent.type.HeroCol;
import com.tann.dice.gameplay.modifier.Modifier;

// What is this?
// This adds two new fields (variables) to the Modifier class.

@SpirePatch(
        clz= Modifier.class,
        method=SpirePatch.CLASS
)
public class ModifierSefExtraFields
{
    public static SpireField<HeroCol> color = new SpireField<>(() -> null);
    public static SpireField<String> tierText = new SpireField<>(() -> null);
}
