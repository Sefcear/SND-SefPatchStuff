package sefpatchstuff.pipes.monster;

import com.tann.dice.gameplay.content.ent.type.HeroCol;
import com.tann.dice.gameplay.content.ent.type.MonsterType;
import com.tann.dice.gameplay.content.ent.type.bill.MTBill;
import com.tann.dice.gameplay.content.ent.type.lib.EntTypeUtils;
import com.tann.dice.gameplay.content.ent.type.lib.MonsterTypeLib;
import com.tann.dice.gameplay.content.gen.pipe.regex.PipeRegexNamed;
import com.tann.dice.gameplay.content.gen.pipe.regex.prnPart.PRNPart;
import com.tann.dice.gameplay.content.gen.pipe.regex.prnPart.pos.PRNMid;
import com.tann.dice.util.Tann;
import sefpatchstuff.patches.monster.fields.MonsterTypeSefExtraFields;


public class PipeMonsterCol extends PipeRegexNamed<MonsterType> {

    static final PRNPart SEP = new PRNMid("mcol");

    public PipeMonsterCol() {
        super(MONSTER, SEP, HEROCOL);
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
        HeroCol c = HeroCol.byName(strings[1]);
        return makeInternal(mt, c);
    }

    private MonsterType makeInternal(MonsterType src, HeroCol col){
        // MonsterTypeSefExtraFields.color.set(src, col);
        MTBill cpy = EntTypeUtils.copy(src);
        cpy.name("" + src + SEP + col.shortName());
        MonsterType moster = cpy.bEntType();
        MonsterTypeSefExtraFields.color.set(moster, col);
        return moster;
    }

    @Override
    public MonsterType example() {
        return makeInternal(MonsterTypeLib.random(), (HeroCol)Tann.random((Object[])HeroCol.values()));
    }
}