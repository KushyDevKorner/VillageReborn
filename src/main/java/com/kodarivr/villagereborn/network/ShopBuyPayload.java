package com.kodarivr.villagereborn.network;

import com.kodarivr.villagereborn.VillageReborn;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;

public record ShopBuyPayload(int itemIndex) implements CustomPayload {

    public static final CustomPayload.Id<ShopBuyPayload> ID =
            new CustomPayload.Id<>(Identifier.of(VillageReborn.MOD_ID, "shop_buy"));

    public static final PacketCodec<PacketByteBuf, ShopBuyPayload> CODEC =
            PacketCodec.tuple(PacketCodecs.INTEGER, ShopBuyPayload::itemIndex, ShopBuyPayload::new);

    @Override
    public Id<? extends CustomPayload> getId() {
        return ID;
    }
}