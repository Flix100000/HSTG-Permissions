package net.bananemdnsa.hstg_permissions.client;

import net.bananemdnsa.historystages.api.editor.CategoryEditor;
import net.bananemdnsa.historystages.api.editor.CategoryTab;
import net.bananemdnsa.historystages.api.editor.RegisterCategoryEditorsEvent;
import net.bananemdnsa.historystages.api.editor.RegisterCustomFieldScreensEvent;
import net.bananemdnsa.historystages.api.stage.StageScope;
import net.bananemdnsa.historystages.platform.bus.SubscribeEvent;
import net.bananemdnsa.hstg_permissions.category.CommandsCategory;
import net.bananemdnsa.hstg_permissions.config.PermissionsSettings;

/**
 * Not annotated with History Stages' EventBusSubscriber: it knows no sides, so a dedicated server
 * would load this class and the screens behind it. The mod constructor registers it on the client.
 */
public final class CommandsEditor {

    private CommandsEditor() {}

    @SubscribeEvent
    public static void onRegisterEditors(RegisterCategoryEditorsEvent event) {
        event.register(new CategoryEditor() {
            @Override
            public String categoryId() {
                return CommandsCategory.ID;
            }

            @Override
            public CategoryTab createTab(Runnable onChanged, StageScope scope) {
                // Asked whenever a stage opens, so a /reload or a new mod shows up without relogging.
                CatalogRequester.request();
                return new CommandsTab(onChanged);
            }
        });
    }

    @SubscribeEvent
    public static void onRegisterFieldScreens(RegisterCustomFieldScreensEvent event) {
        event.register(PermissionsSettings.PROTECTED, ProtectedListScreen::new);
    }
}
