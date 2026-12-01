package folk.sisby.surveyor;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import folk.sisby.surveyor.config.SystemMode;
import net.minecraft.command.permission.*;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;

import java.util.function.Predicate;

public class SurveyorPermissions {
	public static PermissionSourcePredicate<ServerCommandSource> OPERATOR_UNFROZEN = new PermissionSourcePredicate<>(DefaultPermissionChecks.GAMEMASTERS); // FIXME check Surveyor.CONFIG.landmarks != SystemMode.FROZEN

	public static record Require(Permission permission) implements PermissionCheck {
		public static final MapCodec<Require> CODEC = RecordCodecBuilder.mapCodec((instance) -> instance.group(Permission.CODEC.fieldOf("permission").forGetter(Require::permission)).apply(instance, Require::new));

		public MapCodec<Require> getCodec() {
			return CODEC;
		}

		public boolean allows(final PermissionPredicate permissions) {
			return permissions.hasPermission(this.permission);
		}
	}
}
