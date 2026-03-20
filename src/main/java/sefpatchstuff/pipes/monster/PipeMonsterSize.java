package sefpatchstuff.pipes.monster;

import com.tann.dice.gameplay.content.ent.EntSize;
import com.tann.dice.gameplay.content.ent.type.MonsterType;
import com.tann.dice.gameplay.content.ent.type.bill.MTBill;
import com.tann.dice.gameplay.content.ent.type.lib.MonsterTypeLib;
import com.tann.dice.gameplay.content.gen.pipe.regex.PipeRegexNamed;
import com.tann.dice.gameplay.content.gen.pipe.regex.prnPart.PRNPart;
import com.tann.dice.gameplay.content.gen.pipe.regex.prnPart.pos.PRNMid;
import com.tann.dice.util.Tann;
import sefpatchstuff.content.EntTypeUtilsSefExtra;
import sefpatchstuff.pipes.part.PRNMZ;


public class PipeMonsterSize extends PipeRegexNamed<MonsterType> {

    static final PRNPart SEP = new PRNMid("resize");

    public PipeMonsterSize() {
        super(MONSTER, SEP, new PRNMZ());
    }

    public boolean canGenerate(boolean wild) {
        return wild;
    }

    protected MonsterType generateInternal(boolean wild) {
        return this.example();
    }

    @Override
    protected MonsterType internalMake(String[] strings) {
        MonsterType mt = MonsterTypeLib.byName(strings[0]);
        EntSize z = EntSize.valueOf(strings[1]);
        return makeInternal(mt, z);
    }

    private MonsterType makeInternal(MonsterType src, EntSize z){
        // While the commented out lines would work for this pipe in particular,
        // I wanted the color to not be lost with other pipes too.
        // This led to the addition of MTBillSefExtraFields.java and MTBillBEntTypePatch.java
        // MonsterTypeSefExtraFields.color.set(src, col);

        // cpy calls a custom EntTypeUtilsSefExtra.copy method that also sets the size of the monster when copying
        MTBill cpy = EntTypeUtilsSefExtra.copy(src, z);
        cpy.name("" + src + SEP + z.name());
        MonsterType moster = cpy.bEntType();
        // MonsterTypeSefExtraFields.color.set(moster, z);
        return moster;
    }

    @Override
    public MonsterType example() {
        return makeInternal(MonsterTypeLib.random(), (EntSize)Tann.random((Object[])EntSize.values()));
    }
}