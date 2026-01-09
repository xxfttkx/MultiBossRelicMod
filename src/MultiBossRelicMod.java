import basemod.BaseMod;
import basemod.interfaces.PostInitializeSubscriber;
import com.evacipated.cardcrawl.modthespire.lib.SpireInitializer;

@SpireInitializer
public class MultiBossRelicMod implements PostInitializeSubscriber {

    public static void initialize() {
        new MultiBossRelicMod();
    }

    public MultiBossRelicMod() {
        BaseMod.subscribe(this);
    }

    @Override
    public void receivePostInitialize() {
        System.out.println("MultiBossRelicMod loaded!");
    }
}
