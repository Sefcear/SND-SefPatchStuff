 package sefpatchstuff;

import basemod.BaseMod;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.bord.dice.modthedice.lib.SpireInitializer;
import com.tann.dice.statics.Images;
// import sefpatchstuff.init.Keywords;
import sefpatchstuff.init.PipeMods;
import sefpatchstuff.init.PipeMonsters;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

@SpireInitializer
public class Mod {

    public static TextureRegion loadTex(String path) {
        try {
            Method loadMethod = Images.class.getDeclaredMethod("load", String.class);
            loadMethod.setAccessible(true);
            return (TextureRegion)loadMethod.invoke(null, path);
        } catch (NoSuchMethodException | InvocationTargetException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

    public static void initialize() {
        // BaseMod.register(new Keywords());
        // BaseMod.register(new PipeItems());
        BaseMod.register(new PipeMods());
        BaseMod.register(new PipeMonsters());
    }
}
