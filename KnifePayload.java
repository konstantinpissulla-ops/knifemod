package de.knifemod;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

/** Client -> Server: welches Messer soll das Schwert in der Hand bekommen. */
public record KnifePayload(String knife) implements CustomPacketPayload {
    public static final CustomPacketPayload.Type<KnifePayload> ID =
            new CustomPacketPayload.Type<>(Identifier.fromNamespaceAndPath("knifemod", "knife"));
    public static final StreamCodec<FriendlyByteBuf, KnifePayload> CODEC =
            ByteBufCodecs.STRING_UTF8.map(KnifePayload::new, KnifePayload::knife).cast();

    @Override
    public CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
        return ID;
    }
}
