package net.minecraft.src;

public class KeyBinding {
	public String keyDescription;
	public int keyCode;

	public KeyBinding(String description, int keyCode) {
		this.keyDescription = description;
		this.keyCode = keyCode;
	}
}
