package sefpatchstuff.patches.monster;

import com.bord.dice.modthedice.lib.SpirePatch;
import com.bord.dice.modthedice.lib.SpirePostfixPatch;
import com.tann.dice.gameplay.content.ent.Monster;
import com.tann.dice.gameplay.content.ent.type.HeroCol;
import com.tann.dice.gameplay.content.ent.type.MonsterType;
import sefpatchstuff.patches.monster.fields.MonsterSefExtraFields;
import sefpatchstuff.patches.monster.fields.MonsterTypeSefExtraFields;

// What is this?
// This patches (modifies) the method Monster.makeEnt()
// NOTICE the paramtypez = {}
// this specifies to patch the method that accepts no parameters

// Why?
// To pass the custom color of the MonsterType to the Monster.

@SpirePatch(clz = MonsterType.class, method = "makeEnt", paramtypes = {})
public class MonsterTypeMakeEntPatch {

    @SpirePostfixPatch
    public static Monster PostFix(Monster __result, MonsterType __instance){
        HeroCol col = MonsterTypeSefExtraFields.color.get(__instance);
        MonsterSefExtraFields.color.set(__result, col);
        return __result;
    }
}
