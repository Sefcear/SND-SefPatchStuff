package sefpatchstuff.patches.monster;

import com.badlogic.gdx.graphics.Color;
import com.bord.dice.modthedice.lib.SpirePatch;
import com.bord.dice.modthedice.lib.SpirePrefixPatch;
import com.bord.dice.modthedice.lib.SpireReturn;
import com.tann.dice.gameplay.content.ent.Monster;
import com.tann.dice.gameplay.content.ent.type.HeroCol;
import com.tann.dice.gameplay.content.gen.pipe.entity.monster.PipeMonsterEgg;
import sefpatchstuff.patches.monster.fields.MonsterSefExtraFields;

// What is this?
// This patches (modifies) the method Monster.getColour()
// to return the custom color from the custom color field,
// or to return the default (i.e. what the original method returns)
// if there is no defined custom color.

@SpirePatch(clz = Monster.class, method = "getColour")
public class MonsterGetColourPatch {

    @SpirePrefixPatch
    public static SpireReturn<Color> PreFix(Monster __instance){
        HeroCol col = MonsterSefExtraFields.color.get(__instance);
        if (col == null){
            return SpireReturn.Continue();
        }
        else {
            return SpireReturn.Return(MonsterSefExtraFields.color.get(__instance).col);
        }
    }
}
