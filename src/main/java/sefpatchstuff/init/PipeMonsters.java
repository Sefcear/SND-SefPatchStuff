package sefpatchstuff.init;

import basemod.pipes.IInitializeMonsterPipes;
import com.tann.dice.gameplay.content.ent.type.MonsterType;
import com.tann.dice.gameplay.content.gen.pipe.entity.monster.PipeMonster;
import sefpatchstuff.pipes.monster.PipeMonsterCol;
import sefpatchstuff.pipes.monster.PipeMonsterSize;

import java.util.List;

public class PipeMonsters implements IInitializeMonsterPipes {
    @Override
    public void initialize() {
        PipeMonster.pipes.add(new PipeMonsterCol());
        PipeMonster.pipes.add(new PipeMonsterSize());
    }

    @Override
    public void modifyHiddenModifiers(List<MonsterType> list) {

    }
}
