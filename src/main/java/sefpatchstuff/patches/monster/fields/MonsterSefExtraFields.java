package sefpatchstuff.patches.monster.fields;

import com.bord.dice.modthedice.lib.SpireField;
import com.bord.dice.modthedice.lib.SpirePatch;
import com.tann.dice.gameplay.content.ent.Monster;
import com.tann.dice.gameplay.content.ent.type.HeroCol;

// What is this?
// This adds one new field (variable) to the Monster class.

@SpirePatch(
        clz= Monster.class,
        method=SpirePatch.CLASS
)
public class MonsterSefExtraFields
{
    public static SpireField<HeroCol> color = new SpireField<>(() -> null);
}
