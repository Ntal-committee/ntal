package net.ntal.ntal.network;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.ntal.ntal.NtalMod;
import net.ntal.ntal.common.item.tools.WhipItem;

public record EmptyWhipSweepPayload(float attackStrengthScale) implements CustomPacketPayload {

    public static final Type<EmptyWhipSweepPayload> TYPE =
            new Type<>(Identifier.fromNamespaceAndPath(NtalMod.MODID, "empty_whip_sweep"));

    public static final StreamCodec<FriendlyByteBuf, EmptyWhipSweepPayload> STREAM_CODEC =
            StreamCodec.of(
                    (buf, payload) -> buf.writeFloat(payload.attackStrengthScale()),
                    buf -> new EmptyWhipSweepPayload(buf.readFloat())
            );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handle(EmptyWhipSweepPayload payload, IPayloadContext context) {
        context.enqueueWork(() -> {
            if (context.player() instanceof ServerPlayer player) {
                ItemStack stack = player.getMainHandItem();
                if (stack.getItem() instanceof WhipItem whip) {
                    whip.performEmptyWhipSweep(player, payload.attackStrengthScale());
                }
            }
        });
    }
}