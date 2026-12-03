package folk.sisby.surveyor;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import folk.sisby.surveyor.config.SystemMode;
import net.minecraft.command.DefaultPermissions;
import net.minecraft.command.permission.*;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;

import java.util.function.Predicate;

public class SurveyorPermissions {

	public static final PermissionSourcePredicate<ServerCommandSource> OPERATOR_UNFROZEN = new PermissionSourcePredicate<>(OperatorsUnfrozenCheck.INSTANCE);

	private static class OperatorsUnfrozenCheck implements PermissionCheck {
		private static final OperatorsUnfrozenCheck INSTANCE = new OperatorsUnfrozenCheck();
		public static final MapCodec<OperatorsUnfrozenCheck> CODEC = MapCodec.unit(INSTANCE);
		@Override
		public boolean allows(PermissionPredicate permissions) {
			return permissions.hasPermission(DefaultPermissions.GAMEMASTERS) && Surveyor.CONFIG.landmarks != SystemMode.FROZEN;
		}

		@Override
		public MapCodec<? extends PermissionCheck> getCodec() {
			return CODEC;
		}
	}

	public static final PermissionSourcePredicate<ServerCommandSource> LANDMARKS_ENABLED = new PermissionSourcePredicate<>(LandmarksEnabledCheck.INSTANCE);

	private static class LandmarksEnabledCheck implements PermissionCheck {
		private static final LandmarksEnabledCheck INSTANCE = new LandmarksEnabledCheck();
		public static final MapCodec<LandmarksEnabledCheck> CODEC = MapCodec.unit(INSTANCE);
		@Override
		public boolean allows(PermissionPredicate permissions) {
			return Surveyor.CONFIG.landmarks != SystemMode.DISABLED;
		}

		@Override
		public MapCodec<? extends PermissionCheck> getCodec() {
			return CODEC;
		}
	}

	public static final PermissionSourcePredicate<ServerCommandSource> DEBUG_COMMANDS = new PermissionSourcePredicate<>(DebugCommands.INSTANCE);

	private static class DebugCommands implements PermissionCheck {
		private static final DebugCommands INSTANCE = new DebugCommands();
		public static final MapCodec<DebugCommands> CODEC = MapCodec.unit(INSTANCE);
		@Override
		public boolean allows(PermissionPredicate permissions) {
			return Surveyor.CONFIG.landmarks != SystemMode.DISABLED;
		}

		@Override
		public MapCodec<? extends PermissionCheck> getCodec() {
			return CODEC;
		}
	}

	public static final PermissionSourcePredicate<ServerCommandSource> LANDMARKS_UNFROZEN = new PermissionSourcePredicate<>(LandmarksUnfrozen.INSTANCE);

	private static class LandmarksUnfrozen implements PermissionCheck {
		private static final LandmarksUnfrozen INSTANCE = new LandmarksUnfrozen();
		public static final MapCodec<LandmarksUnfrozen> CODEC = MapCodec.unit(INSTANCE);
		@Override
		public boolean allows(PermissionPredicate permissions) {
			return Surveyor.CONFIG.landmarks != SystemMode.FROZEN;
		}

		@Override
		public MapCodec<? extends PermissionCheck> getCodec() {
			return CODEC;
		}
	}
}
