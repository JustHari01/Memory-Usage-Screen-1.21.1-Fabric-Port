package net.morimori0317.mus.explatform;
import net.fabricmc.loader.api.FabricLoader;
public class MUSExpectPlatform {
    public static boolean isClothConfigLoaded() { return FabricLoader.getInstance().isModLoaded("cloth-config"); }
}
