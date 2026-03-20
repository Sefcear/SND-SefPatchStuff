package sefpatchstuff.pipes.mod;

import com.tann.dice.gameplay.content.ent.type.HeroCol;
import com.tann.dice.gameplay.content.gen.pipe.regex.PipeRegexNamed;
import com.tann.dice.gameplay.content.gen.pipe.regex.prnPart.PRNPart;
import com.tann.dice.gameplay.content.gen.pipe.regex.prnPart.PRNS;
import com.tann.dice.gameplay.content.gen.pipe.regex.prnPart.pos.PRNMid;
import com.tann.dice.gameplay.modifier.Modifier;
import com.tann.dice.gameplay.modifier.ModifierLib;
import com.tann.dice.util.Tann;
import sefpatchstuff.patches.mod.ModifierSefExtraFields;


public class PipeModColRichTier extends PipeRegexNamed<Modifier> {

    static final PRNPart SEP = new PRNMid("modcol");
    static final PRNPart SEP2 = new PRNS(":");

    public PipeModColRichTier() {
        super(MODIFIER, SEP, HEROCOL, SEP2, RICH_TEXT);
    }

    public boolean canGenerate(boolean wild) {
        return wild;
    }

    protected Modifier generateInternal(boolean wild) {
        return this.example();
    }

    @Override
    protected Modifier internalMake(String[] strings) {
        Modifier m = ModifierLib.byName(strings[0]);
        HeroCol c = HeroCol.byName(strings[1]);
        String rt = strings[2];
        return makeInternal(m, c, rt);
    }

    private Modifier makeInternal(Modifier src, HeroCol col, String richtext){
        Modifier mod = new Modifier(0, src.getName() + SEP + col.shortName() + SEP2 + richtext,src.getGlobals());
        ModifierSefExtraFields.color.set(mod, col);
        ModifierSefExtraFields.tierText.set(mod, richtext);
        return mod;
    }

    @Override
    public Modifier example() {
        return makeInternal(ModifierLib.random(), (HeroCol) Tann.random((Object[])HeroCol.values()), Tann.randomString(10));
    }

    @Override
    public boolean isHiddenAPI(){
        return true;
    }
}