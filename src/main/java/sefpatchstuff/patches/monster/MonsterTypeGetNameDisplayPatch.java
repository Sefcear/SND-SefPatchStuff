package sefpatchstuff.patches.monster;

import com.bord.dice.modthedice.lib.SpirePatch;
import com.bord.dice.modthedice.lib.SpirePostfixPatch;
import com.bord.dice.modthedice.lib.SpirePrefixPatch;
import com.bord.dice.modthedice.lib.SpireReturn;
import com.tann.dice.gameplay.content.ent.Monster;
import com.tann.dice.gameplay.content.ent.type.HeroCol;
import com.tann.dice.gameplay.content.ent.type.MonsterType;
import sefpatchstuff.patches.monster.fields.MonsterSefExtraFields;
import sefpatchstuff.patches.monster.fields.MonsterTypeSefExtraFields;

// Why?
// So that the color of the monster changes in descriptions.

@SpirePatch(clz = MonsterType.class, method = "getColourTag", paramtypes = {})
public class MonsterTypeGetNameDisplayPatch {

    @SpirePrefixPatch
    public static SpireReturn<String> PreFix(MonsterType __instance){
        HeroCol col = MonsterTypeSefExtraFields.color.get(__instance);
        if (col == null){
            col = HeroCol.purple;
        }

        return SpireReturn.Return("[" + col.name() + "]");
    }
}
