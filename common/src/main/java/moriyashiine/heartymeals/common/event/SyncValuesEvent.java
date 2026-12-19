package moriyashiine.heartymeals.common.event;

import moriyashiine.heartymeals.client.payload.ForceDisableSprintingPayload;
import moriyashiine.heartymeals.client.payload.SyncNaturalHealthRegenerationPayload;
import moriyashiine.heartymeals.common.HeartyMealsConfig;
import net.fabricmc.fabric.api.gamerule.v1.GameRuleEvents;
import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import net.minecraft.world.level.gamerules.GameRules;

public class SyncValuesEvent {
	public static void init() {
		GameRuleEvents.changeCallback(GameRules.NATURAL_HEALTH_REGENERATION).register(new Changed());
		ServerPlayConnectionEvents.JOIN.register(new SyncValuesEvent.Join());
	}

	private static class Changed implements GameRuleEvents.ValueUpdate<Boolean> {
		@Override
		public void onGameRuleUpdated(Boolean value, MinecraftServer server) {
			server.getPlayerList().getPlayers().forEach(foundPlayer -> SyncNaturalHealthRegenerationPayload.send(foundPlayer, value));
		}
	}

	private static class Join implements ServerPlayConnectionEvents.Join {
		@Override
		public void onPlayReady(ServerGamePacketListenerImpl listener, PacketSender sender, MinecraftServer server) {
			if (HeartyMealsConfig.disableSprinting && !server.isSingleplayer()) {
				ForceDisableSprintingPayload.send(listener.getPlayer());
			}
			if (!listener.getPlayer().level().getGameRules().get(GameRules.NATURAL_HEALTH_REGENERATION)) {
				SyncNaturalHealthRegenerationPayload.send(listener.getPlayer(), false);
			}
		}
	}
}
