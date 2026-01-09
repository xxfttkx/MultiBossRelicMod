package patches;

import com.evacipated.cardcrawl.modthespire.lib.*;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.relics.AbstractRelic;
import com.megacrit.cardcrawl.screens.select.BossRelicSelectScreen;
import javassist.CtBehavior;

import basemod.ReflectionHacks;

public class MultiBossRelicPatch {

    @SpirePatch(
            clz = BossRelicSelectScreen.class,
            method = "relicObtainLogic"
    )
    public static class MultiSelect {

    @SpirePrefixPatch
    public static SpireReturn<Void> Prefix(BossRelicSelectScreen __instance, AbstractRelic r) {

        // TreasureRoomBoss curRoom = (TreasureRoomBoss)AbstractDungeon.getCurrRoom();
        // curRoom.choseRelic = false;

        if (r.relicId.equals("Black Blood") || r.relicId.equals("Ring of the Serpent") || r.relicId.equals("FrozenCore") || 
            r.relicId.equals("HolyWater")) {
            r.instantObtain(AbstractDungeon.player, 0, true);
            (AbstractDungeon.getCurrRoom()).rewardPopOutTimer = 0.25F;
        } 
        
        // ReflectionHacks.setPrivate(__instance, BossRelicSelectScreen.class, "isDone", false);

        // 确保流程不会卡住
        // AbstractDungeon.overlayMenu.proceedButton.show();    

        return SpireReturn.Return(null);
    }

    }
}
