package com.mcjty.fancytrinkets.modules.trinkets.items;

import com.mcjty.fancytrinkets.FancyTrinkets;
import com.mcjty.fancytrinkets.modules.trinkets.TrinketInstance;
import mcjty.lib.items.BaseItem;
import mcjty.lib.tooltips.ITooltipSettings;
import mcjty.lib.varia.LevelTools;
import mcjty.lib.varia.SafeClientTools;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraftforge.fml.loading.FMLEnvironment;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class TrinketItem extends BaseItem implements ITooltipSettings {

    private final TrinketItemData tid = new TrinketItemData();

    public TrinketItem() {
        super(FancyTrinkets.setup.defaultProperties()
                .stacksTo(1));
    }

    @Override
    public List<ItemStack> getItemsForTab() {
        List<ItemStack> list = new ArrayList<>();
        // There is no client world on a dedicated server
        Level level = FMLEnvironment.dist.isClient() ? SafeClientTools.getClientWorld() : LevelTools.getOverworld();
        for (TrinketInstance trinket : tid.getTrinkets(level).values()) {
            ItemStack stack = new ItemStack(this);
            toNBT(stack, trinket);
            list.add(stack);
        }
        return list;
    }

    public static void toNBT(ItemStack stack, TrinketInstance trinket) {
        CompoundTag tag = stack.getOrCreateTag();
        tag.putString("id", trinket.id().toString());
    }

//    @Override
//    public void appendHoverText(ItemStack stack, Level world, List<Component> list, TooltipFlag flags) {
//        tid.appendHoverText(stack, world, list, flags);
//    }

    @Override
    public @Nullable ICapabilityProvider initCapabilities(ItemStack stack, @Nullable CompoundTag nbt) {
        return new TrinketItemCapabilityProvider(stack, () -> this.tid);
    }
}
