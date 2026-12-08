package com.mcjty.fancytrinkets.modules.trinkets.items;

import com.mcjty.fancytrinkets.FancyTrinkets;
import mcjty.lib.items.BaseItem;
import mcjty.lib.tooltips.ITooltipSettings;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import org.jetbrains.annotations.Nullable;

public class TrinketItem extends BaseItem implements ITooltipSettings {

    private final TrinketItemData tid = new TrinketItemData();

    public TrinketItem() {
        super(FancyTrinkets.setup.defaultProperties()
                .stacksTo(1));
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
