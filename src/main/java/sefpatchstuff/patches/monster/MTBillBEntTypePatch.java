package sefpatchstuff.patches.monster;

import com.bord.dice.modthedice.lib.SpirePatch;
import com.bord.dice.modthedice.lib.SpirePostfixPatch;
import com.tann.dice.gameplay.content.ent.type.HeroCol;
import com.tann.dice.gameplay.content.ent.type.MonsterType;
import com.tann.dice.gameplay.content.ent.type.bill.MTBill;
import sefpatchstuff.patches.monster.fields.MTBillSefExtraFields;
import sefpatchstuff.patches.monster.fields.MonsterTypeSefExtraFields;

// What is this?
// This patches (modifies) the method MTBill.bEntType()
// NOTICE the paramtypez = {}
// this specifies to patch the method that accepts no parameters

// Why?
// To pass the custom color of the MTBill to the MonsterType.
// MonsterTypes are created from MTBill.
// Not adding this would result in monsters losing their color if it wasn't the last thing added*,
// as the bEntType method is then used to make a copy of the MonsterType before applying changes to it.
// *(For example, `Wolf.mcol.g.n.Sigma` would lose its grey color.)

@SpirePatch(clz = MTBill.class, method = "bEntType", paramtypez = {})
public class MTBillBEntTypePatch {

    @SpirePostfixPatch
    public static MonsterType PostFix(MonsterType __result, MTBill __instance){
        HeroCol col = MTBillSefExtraFields.color.get(__instance);
        MonsterTypeSefExtraFields.color.set(__result, col);
        return __result;
    }
}