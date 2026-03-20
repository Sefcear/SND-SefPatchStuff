// package sefpatchstuff.pipes.item;
//
//import com.tann.dice.gameplay.content.gen.pipe.regex.PipeRegexNamed;
//import com.tann.dice.gameplay.content.gen.pipe.regex.prnPart.PRNPart;
//import com.tann.dice.gameplay.content.gen.pipe.regex.prnPart.pos.PRNMid;
//import com.tann.dice.gameplay.content.gen.pipe.regex.prnPart.pos.PRNPref;
//import com.tann.dice.gameplay.content.item.ItBill;
//import com.tann.dice.gameplay.content.item.Item;
//import com.tann.dice.gameplay.content.ent.type.HeroCol;
//import com.tann.dice.gameplay.content.item.ItemLib;
//import com.tann.dice.gameplay.trigger.personal.ForceEquip;
//import com.tann.dice.gameplay.trigger.personal.Personal;
//import com.tann.dice.gameplay.trigger.personal.equipRestrict.EquipRestrictCol;
//import com.tann.dice.gameplay.trigger.personal.hp.MaxHP;
//import com.tann.dice.gameplay.trigger.personal.linked.stateCondition.ColLink;
//import com.tann.dice.util.Tann;
//import sefpatchstuff.patches.item.ItemSefExtraFields;
//

// Why was this commented out?
// Read ItemSefExtraFields.java

//public class PipeItemCol extends PipeRegexNamed<Item> {
//    public static final PRNPart SEP = new PRNMid("icol");
//
//    public PipeItemCol() {
//        super(ITEM, SEP, HEROCOL);
//    }
//
//    @Override
//    protected Item internalMake(String[] groups) {
//        HeroCol col = HeroCol.byName(groups[0]);
//        Item i = ItemLib.byName(groups[1]);
//        return makeInternal(i, col);
//    }
//
//    private Item makeInternal(Item i, HeroCol col) {
//        Item it = new ItBill(-69, i.getName() + SEP + col.shortName()).prs(i.getPersonals()).bItem();
//        ItemSefExtraFields.color.set(it, col);
//        return it;
//    }
//
//    @Override
//    protected Item generateInternal(boolean wild) {
//
//        int attempts = 5;
//        for (int at = 0; at < attempts; ++at) {
//            Item i = makeInternal(ItemLib.random(), (HeroCol)Tann.random((Object[])HeroCol.values()));
//            if (i == null) continue;
//            return i;
//        }
//
//        return null;
//    }
//
//    @Override
//    public Item example() {
//        return this.generateInternal(false);
//    }
//
//    @Override
//    public boolean showHigher() {
//        return true;
//    }
//}
