package sefpatchstuff.pipes.mod;

import com.tann.dice.gameplay.content.ent.type.HeroCol;
import com.tann.dice.gameplay.content.gen.pipe.regex.PipeRegexNamed;
import com.tann.dice.gameplay.content.gen.pipe.regex.prnPart.PRNPart;
import com.tann.dice.gameplay.content.gen.pipe.regex.prnPart.pos.PRNMid;
import com.tann.dice.gameplay.modifier.Modifier;
import com.tann.dice.gameplay.modifier.ModifierLib;
import com.tann.dice.gameplay.modifier.ModifierType;
import com.tann.dice.util.Tann;
import sefpatchstuff.patches.mod.ModifierSefExtraFields;


public class PipeModCol extends PipeRegexNamed<Modifier> {

    // set to a different pipe name than hero.col and monster.mcol for convenience
    static final PRNPart SEP = new PRNMid("modcol");

    public PipeModCol() {
        super(MODIFIER, SEP, HEROCOL);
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
        return makeInternal(m, c);
    }

    private Modifier makeInternal(Modifier src, HeroCol col){
        Modifier mod = new Modifier((src.getMType() == ModifierType.Unrated ? -0.069F : src.getModTier()), src.getName() + SEP + col.shortName(),src.getGlobals());
        ModifierSefExtraFields.color.set(mod, col);
        return mod;
    }

    @Override
    public Modifier example() {
        return makeInternal(ModifierLib.random(), (HeroCol) Tann.random((Object[])HeroCol.values()));
    }
}