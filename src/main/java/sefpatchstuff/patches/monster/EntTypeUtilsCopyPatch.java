package sefpatchstuff.patches.monster;

import com.bord.dice.modthedice.lib.SpirePatch;
import com.bord.dice.modthedice.lib.SpirePostfixPatch;
import com.tann.dice.gameplay.content.ent.type.MonsterType;
import com.tann.dice.gameplay.content.ent.type.bill.MTBill;
import com.tann.dice.gameplay.content.ent.type.lib.EntTypeUtils;
import sefpatchstuff.patches.monster.fields.MTBillSefExtraFields;
import sefpatchstuff.patches.monster.fields.MonsterTypeSefExtraFields;

// What is this?
// This patches (modifies) the method EntTypeUtils.copy(MonsterType src)
// NOTICE the paramtypez = { MonsterType.class }
// this specifies to patch the method that accepts MonsterType
// as there is also a method that copies HeroTypes: EntTypeUtils.copy(HeroType src)
// which isn't what I wanted to patch here.

// Why?
// To save the color of the MonsterType being copied.
// Read MTBillSefExtraFields.java

@SpirePatch(
        clz = EntTypeUtils.class,
        method = "copy",
        paramtypez = { MonsterType.class }
)
public class EntTypeUtilsCopyPatch {
    @SpirePostfixPatch
    public static MTBill Postfix(MTBill __result, MonsterType src) {

        // your logic here
        MTBillSefExtraFields.color.set(__result, MonsterTypeSefExtraFields.color.get(src));
        return __result;
    }
}
