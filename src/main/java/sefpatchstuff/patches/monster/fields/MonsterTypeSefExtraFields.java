package sefpatchstuff.patches.monster.fields;

import com.bord.dice.modthedice.lib.SpireField;
import com.bord.dice.modthedice.lib.SpirePatch;
import com.tann.dice.gameplay.content.ent.type.HeroCol;
import com.tann.dice.gameplay.content.ent.type.MonsterType;

// What is this?
// This adds one new field (variable) to the MonsterType class.

// Why?
// Because MonsterType is what's used in modifiers/items, whereas Monster is an actual entity that you fight.
// Monsters are created from MonsterType.

@SpirePatch(
        clz= MonsterType.class,
        method=SpirePatch.CLASS
)
public class MonsterTypeSefExtraFields
{
    public static SpireField<HeroCol> color = new SpireField<>(() -> null);
}
