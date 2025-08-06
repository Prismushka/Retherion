package net.minecraft_server.src;

public class ItemSapling extends ItemBlock {
	public ItemSapling(int var1) {
		super(var1);
		this.setMaxDamage(0);
		this.setHasSubtypes(true);
	}

	public int getMetadata(int var1) {
		return var1;
	}
}
