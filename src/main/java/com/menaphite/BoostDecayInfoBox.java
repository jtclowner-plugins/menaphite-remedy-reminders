package com.menaphite;

import java.awt.Color;
import net.runelite.api.Constants;
import net.runelite.client.plugins.Plugin;
import net.runelite.client.ui.overlay.infobox.InfoBox;
import net.runelite.client.ui.overlay.infobox.InfoBoxPriority;
import net.runelite.client.util.ImageUtil;

final class BoostDecayInfoBox extends InfoBox
{
	private int tick = -1;
	private int remaining;
	private long tickMillis;

	BoostDecayInfoBox(Plugin plugin)
	{
		super(ImageUtil.loadImageResource(Plugin.class, "/net/runelite/client/plugins/boosts/buffed.png"), plugin);
		setPriority(InfoBoxPriority.MED);
		setTooltip("Next buff change");
	}

	void update(int now, int ticks)
	{
		if (now != tick)
		{
			tick = now;
			tickMillis = System.currentTimeMillis();
		}
		remaining = ticks;
	}

	@Override
	public String getText()
	{
		long millis = remaining * Constants.GAME_TICK_LENGTH - (System.currentTimeMillis() - tickMillis);
		long seconds = Math.max(0, millis / 1000);
		return seconds < 10 ? "0" + seconds : Long.toString(seconds);
	}

	@Override
	public Color getTextColor()
	{
		return remaining < 10 ? Color.RED : Color.WHITE;
	}
}
