package com.mcjty.fancytrinkets.compat.rrv;

import cc.cassian.rrv.api.ReliableRecipeViewerClientPlugin;
import cc.cassian.rrv.api.recipe.ItemView;
import cc.cassian.rrv.api.recipe.ReliableClientRecipe;
import cc.cassian.rrv.api.recipe.SlotPlacementDefinition;
import cc.cassian.rrv.client.recipe.ClientRecipeManager;
import cc.cassian.rrv.common.recipe.inventory.SlotContent;
import com.mcjty.fancytrinkets.FancyTrinkets;
import com.mcjty.fancytrinkets.modules.trinkets.TrinketsModule;
import com.mcjty.fancytrinkets.modules.xpcrafter.XpCrafterModule;
import com.mcjty.fancytrinkets.modules.xpcrafter.blocks.ExperienceCrafterBE;
import com.mcjty.fancytrinkets.modules.xpcrafter.client.GuiExperienceCrafter;
import com.mcjty.fancytrinkets.modules.xpcrafter.recipe.XpRecipe;
import com.mcjty.fancytrinkets.setup.Registration;
import mcjty.lib.compat.rrv.RrvCompatibility;
import mcjty.lib.compat.rrv.RrvCraftingTransfer;
import mcjty.lib.compat.rrv.RrvRecipeType;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

import java.util.List;
import java.util.Objects;
import java.util.stream.IntStream;

public class FancyTrinketsRrvPlugin implements ReliableRecipeViewerClientPlugin {

    @Override
    public void onIntegrationInitialize() {
        if (!RrvCompatibility.isSupported()) {
            return;
        }
        ItemView.addItemCheck((first, second) -> {
            var component = TrinketsModule.TRINKET_DATA.get();
            if (!(first.has(component) || second.has(component))) {
                return true;
            }
            var firstTrinket = Registration.TRINKET_ITEM.find(first, null);
            var secondTrinket = Registration.TRINKET_ITEM.find(second, null);
            return firstTrinket != null && secondTrinket != null
                    && Objects.equals(firstTrinket.getTrinketId(first), secondTrinket.getTrinketId(second));
        });
        var crafter = XpCrafterModule.EXPERIENCE_CRAFTER.block().get();
        var type = new RrvRecipeType(Identifier.fromNamespaceAndPath(FancyTrinkets.MODID, "xp_recipe"),
                Component.translatable("fancytrinkets.xp_recipe_category"), 140, 98, crafter, List.of(crafter));
        ItemView.addClientRecipeProvider(recipes -> ClientRecipeManager.INSTANCE.getRecipesForType(XpCrafterModule.XP_RECIPE_TYPE.get()).stream()
                .forEach(holder -> recipes.add(new XpRecipeDisplay(type, holder.id().identifier(), holder.value()))));
    }

    private record XpRecipeDisplay(RrvRecipeType type, Identifier id, List<SlotContent> grid,
                                   SlotContent output) implements ReliableClientRecipe {

        private static final int GRID_SIZE = XpRecipe.RECIPE_DIMENSION;

        private XpRecipeDisplay(RrvRecipeType type, Identifier id, XpRecipe recipe) {
            this(type, id, IntStream.range(0, GRID_SIZE * GRID_SIZE).mapToObj(slot -> {
                int x = slot % GRID_SIZE;
                int y = slot / GRID_SIZE;
                return x < recipe.getWidth() && y < recipe.getHeight()
                        ? recipe.getIngredients().get(y * recipe.getWidth() + x).map(SlotContent::of).orElseGet(SlotContent::of)
                        : SlotContent.of();
            }).toList(), SlotContent.of(recipe.getResultItem()));
        }

        @Override
        public RrvRecipeType getType() {
            return type;
        }

        @Override
        public Identifier getId() {
            return id;
        }

        @Override
        public List<SlotContent> getIngredients() {
            return grid;
        }

        @Override
        public List<SlotContent> getResults() {
            return List.of(output);
        }

        @Override
        public void addSlots(SlotPlacementDefinition builder) {
            for (int slot = 0; slot < grid.size(); slot++) {
                builder.addItemSlot(grid.get(slot), 6 + slot % GRID_SIZE * 18, 6 + slot / GRID_SIZE * 18).addDefaultSlotBackground();
            }
            builder.addItemSlot(output, 112, 42).addDefaultSlotBackground();
        }

        @Override
        public boolean supportsItemTransfer() {
            return true;
        }

        @Override
        public List<Class<? extends AbstractContainerScreen<?>>> getTransferClasses() {
            return List.of(GuiExperienceCrafter.class);
        }

        @Override
        public void mapRecipeItems(RecipeTransferMap map, AbstractContainerScreen<?> screen) {
            RrvCraftingTransfer.linkGrid(map, ExperienceCrafterBE.SLOT_GRID, grid.size());
        }
    }
}
