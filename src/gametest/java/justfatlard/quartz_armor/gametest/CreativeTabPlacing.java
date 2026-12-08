package justfatlard.quartz_armor.gametest;

import justfatlard.quartz_armor.Main;
import justfatlard.pandorical.gametest.CreativePlacing;
import justfatlard.pandorical.gametest.Smoke;
import net.fabricmc.fabric.api.client.gametest.v1.FabricClientGameTest;
import net.fabricmc.fabric.api.client.gametest.v1.context.ClientGameTestContext;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Items;

/**
 * The quartz armour ranks between iron and diamond, so it sits straight after the iron set in
 * Combat.
 */
public final class CreativeTabPlacing implements FabricClientGameTest {
	private static final String MOD_ID = "quartz-armor-justfatlard";

	@Override
	public void runTest(ClientGameTestContext context) {
		Smoke.run(context, MOD_ID, session -> CreativePlacing.check(session, MOD_ID)
			.after(CreativeModeTabs.COMBAT, Items.IRON_BOOTS, Main.QUARTZ_HELMET, Main.QUARTZ_CHESTPLATE, Main.QUARTZ_LEGGINGS, Main.QUARTZ_BOOTS)
			.verify());
		System.out.println("[quartz-armor test] PASSED CreativeTabPlacing");
	}
}
