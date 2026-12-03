package folk.sisby.surveyor.packet;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;

public record S2CSeedPacket(long seed) implements S2CPacket {

	public static final CustomPayload.Id<S2CSeedPacket> ID = new CustomPayload.Id<>(Identifier.of("surveyor", "seed"));

	public static final PacketCodec<ByteBuf, S2CSeedPacket> CODEC = PacketCodec.tuple(
		PacketCodecs.LONG,
		S2CSeedPacket::seed,
		S2CSeedPacket::new
	);

	@Override
	public Id<? extends CustomPayload> getId() {
		return ID;
	}
}
