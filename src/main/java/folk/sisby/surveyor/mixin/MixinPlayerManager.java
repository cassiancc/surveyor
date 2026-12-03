package folk.sisby.surveyor.mixin;

import com.google.common.hash.Hashing;
import folk.sisby.surveyor.Surveyor;
import folk.sisby.surveyor.packet.S2CSeedPacket;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.network.ClientConnection;
import net.minecraft.server.PlayerManager;
import net.minecraft.server.network.ConnectedClientData;
import net.minecraft.server.network.ServerPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerManager.class)
public class MixinPlayerManager {
	@Inject(method = "onPlayerConnect", at = @At(value = "INVOKE", target = "Lnet/minecraft/server/network/ServerPlayNetworkHandler;sendPacket(Lnet/minecraft/network/packet/Packet;)V", ordinal = 1))
	private void syncSeed(ClientConnection connection, ServerPlayerEntity player, ConnectedClientData clientData, CallbackInfo ci) {
		if (ServerPlayNetworking.canSend(player, S2CSeedPacket.ID)) {
			ServerPlayNetworking.send(player, new S2CSeedPacket(Hashing.sha256().hashLong(player.getEntityWorld().getSeed()).asLong()));
		}
	}
}
