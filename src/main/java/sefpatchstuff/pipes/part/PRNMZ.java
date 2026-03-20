package sefpatchstuff.pipes.part;

import com.badlogic.gdx.graphics.Color;
import com.tann.dice.gameplay.content.ent.EntSize;
import com.tann.dice.gameplay.content.gen.pipe.regex.prnPart.PRNPart;
import com.tann.dice.util.Colours;

// What is this?
// This adds a new entsize part to the pipe
// Used for monster.resize.entsize

public class PRNMZ extends PRNPart {
    public PRNMZ() {
    }

    public String regex() {
        String sizes = "(";
        EntSize[] vals = EntSize.values();

        for(int i = 0; i < vals.length; ++i) {
            sizes = sizes + vals[i].name() + "|";
        }

        for(int i = 0; i < vals.length; ++i) {
            sizes = sizes + vals[i].name();
            if (i < vals.length - 1) {
                sizes = sizes + "|";
            }
        }

        sizes = sizes + ")";
        return sizes;
    }

    protected String describe() {
        return "entsize";
    }

    protected Color getColour() {
        return Colours.red;
    }
}
