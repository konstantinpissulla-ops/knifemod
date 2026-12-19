package de.knifemod;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;

public class KnifeMod implements ModInitializer {
    @Override
    public void onInitialize() {
        PayloadTypeRegistry.playC2S().register(KnifePayload.ID, KnifePayload.CODEC);

        ServerPlayNetworking.registerGlobalReceiver(KnifePayload.ID, (payload, context) -> {
            ServerPlayer player = context.player();
            ItemStack stack = player.getMainHandItem();
            String tier = Knives.tier(stack);
            if (tier == null) {
                player.displayClientMessage(Component.translatable("knifemod.need_sword"), true);
                return;
            }
            String knife = payload.knife();
            Identifier model;
            if (Knives.TYPES.contains(knife)) {
                model = Identifier.fromNamespaceAndPath("knifemod", knife + "_" + tier);
            } else {
                model = BuiltInRegistries.ITEM.getKey(stack.getItem());
            }
            // Nur das Modell wird getauscht: Schaden, Haltbarkeit, Verzauberungen bleiben.
            stack.set(DataComponents.ITEM_MODEL, model);
        });
    }
}
