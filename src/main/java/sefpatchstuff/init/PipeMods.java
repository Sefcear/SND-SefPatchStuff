 package sefpatchstuff.init;

import basemod.pipes.IInitializeModPipes;
import com.tann.dice.gameplay.content.gen.pipe.mod.PipeMod;
import com.tann.dice.gameplay.modifier.Modifier;
import sefpatchstuff.pipes.mod.*;

import java.util.List;

public class PipeMods implements IInitializeModPipes {
    @Override
    public void initialize() {
        PipeMod.pipes.add(new PipeModCol());
        PipeMod.pipes.add(new PipeModColRichTier());
    }

    @Override
    public void modifyHiddenModifiers(List<Modifier> list) {}
}
