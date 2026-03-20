 package sefpatchstuff.content;

import com.tann.dice.gameplay.content.ent.EntSize;
import com.tann.dice.gameplay.content.ent.type.MonsterType;
import com.tann.dice.gameplay.content.ent.type.bill.MTBill;
import com.tann.dice.gameplay.content.ent.type.lib.EntTypeUtils;
import sefpatchstuff.patches.monster.fields.MTBillSefExtraFields;
import sefpatchstuff.patches.monster.fields.MonsterTypeSefExtraFields;

// EntTypeUtilsSefExtra - custom EntTypeUtils class that also sets the size of the monster when copying

public class EntTypeUtilsSefExtra {

    public static MTBill copy(MonsterType src, EntSize size) {
        MTBill mtb = new MTBill(size);
        mtb.death(src.deathSound);

        EntTypeUtils.finishInit(mtb, src);
        MTBillSefExtraFields.color.set(mtb, MonsterTypeSefExtraFields.color.get(src));
        return mtb;
    }
}
