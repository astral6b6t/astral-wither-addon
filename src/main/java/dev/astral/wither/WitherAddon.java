package dev.astral.wither;

import dev.astral.wither.modules.WitherBore;
import com.mojang.logging.LogUtils;
import meteordevelopment.meteorclient.addons.GithubRepo;
import meteordevelopment.meteorclient.addons.MeteorAddon;
import meteordevelopment.meteorclient.systems.hud.HudGroup;
import meteordevelopment.meteorclient.systems.modules.Category;
import meteordevelopment.meteorclient.systems.modules.Modules;
import org.slf4j.Logger;

public class WitherAddon extends MeteorAddon {
    public static final Logger LOG = LogUtils.getLogger();
    public static final Category CATEGORY = new Category("Astral Wither");
    public static final HudGroup HUD_GROUP = new HudGroup("Astral Wither");

    @Override
    public void onInitialize() {
        LOG.info("Initializing Astral Wither Addon");

        // Modules
        Modules.get().add(new WitherBore());
    }

    @Override
    public void onRegisterCategories() {
        Modules.registerCategory(CATEGORY);
    }

    @Override
    public String getPackage() {
        return "dev.astral.wither";
    }

    @Override
    public GithubRepo getRepo() {
        return new GithubRepo("Astral6b6t", "astral-wither-addon");
    }
}
