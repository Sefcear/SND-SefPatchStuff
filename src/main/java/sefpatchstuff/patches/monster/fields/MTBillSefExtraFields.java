package sefpatchstuff.patches.monster.fields;

import com.bord.dice.modthedice.lib.SpireField;
import com.bord.dice.modthedice.lib.SpirePatch;
import com.tann.dice.gameplay.content.ent.type.HeroCol;
import com.tann.dice.gameplay.content.ent.type.bill.MTBill;

// What is this?
// This adds one new field (variable) to the MonsterType class.

// Why?
// MonsterTypes are created from MTBill.
// Not adding this would result in monsters losing their color if it wasn't the last thing added*,
// as the MTBill.bEntType method is then used to make a copy of the MonsterType before applying changes to it.
// *(For example, `Wolf.mcol.g.n.Sigma` would lose its grey color.)

@SpirePatch(
        clz= MTBill.class,
        method=SpirePatch.CLASS
)
public class MTBillSefExtraFields
{
    public static SpireField<HeroCol> color = new SpireField<>(() -> null);
}
