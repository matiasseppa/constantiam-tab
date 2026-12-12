package dev.constantiamtab;

import com.mojang.logging.LogUtils;
import dev.constantiamtab.commands.ConstantiamTabCommand;
import dev.constantiamtab.modules.ConstantiamTab;
import meteordevelopment.meteorclient.addons.MeteorAddon;
import meteordevelopment.meteorclient.commands.Commands;
import meteordevelopment.meteorclient.systems.modules.Category;
import meteordevelopment.meteorclient.systems.modules.Modules;

import java.lang.reflect.Field;
import java.util.List;

public class ConstantiamTabAddon extends MeteorAddon {
    public static Category CATEGORY = new Category("Claude's Meteor Addons");

    @Override
    public void onInitialize() {
        Modules.get().add(new ConstantiamTab());
        Commands.add(new ConstantiamTabCommand());
    }

    @Override
    public void onRegisterCategories() {
        // Shared with the other bundled addons; Meteor groups modules by the category object, so all of them must use the same one
        for (Category category : registered()) {
            if (category.equals(CATEGORY)) {
                CATEGORY = category;
                return;
            }
        }
        Modules.registerCategory(CATEGORY);
    }

    /**
     * The categories registered so far, read from Meteor's own list. Modules.loopCategories() would do, but Meteorist hooks
     * it and crashes the game when it's called before Meteorist has set up its settings, which is after this.
     */
    @SuppressWarnings("unchecked")
    private static List<Category> registered() {
        try {
            Field categories = Modules.class.getDeclaredField("CATEGORIES");
            categories.setAccessible(true);
            return (List<Category>) categories.get(null);
        } catch (ReflectiveOperationException e) {
            // Only means a category shared with another addon could be listed twice
            LogUtils.getLogger().warn("[ConstantiamTab] Could not read Meteor's categories", e);
            return List.of();
        }
    }

    @Override
    public String getPackage() {
        return "dev.constantiamtab";
    }
}
