package com.menaphite;

/** Chooses one activation, followed by leaving Preserve on. */
final class PreservePlan
{
	final int reaction;
	final int sipReaction;
	final int target;
	final int enable;
	final int deadline;
	final int remaining;

	private PreservePlan(int target, int enable, int remaining, int reaction, int sipReaction)
	{
		this.target = target;
		this.enable = enable;
		this.reaction = reaction;
		this.sipReaction = sipReaction;
		this.deadline = enable + reaction;
		this.remaining = remaining;
	}

	static PreservePlan align(CombatDecayCycle cycle, int now, int target, boolean regularBoost, int reaction, int sipReaction)
	{
		int delay = target - now;
		if (!cycle.known() || delay < reaction || delay > 500) { return null; }
		int[] outcomes = new int[delay + 1];
		for (int enable = 0; enable <= delay; enable++)
		{
			outcomes[enable] = windowScore(cycle, delay, enable, sipReaction);
		}
		// Regular boosts also benefit from enabling now when sip timing is unchanged.
		int best = windowScore(cycle, delay, Integer.MAX_VALUE, sipReaction) - (regularBoost ? 1 : 0);
		PreservePlan plan = null;
		// Finish the prayer reaction window before the sip prompt can replace it.
		for (int enable = 0; enable + reaction < delay; enable++)
		{
			// Score the whole reaction window, not an unrealistically instant click.
			int worst = 150;
			for (int offset = 0; offset <= reaction; offset++)
			{
				worst = Math.min(worst, outcomes[enable + offset]);
			}
			if (worst > best || (!regularBoost && plan != null && worst == best))
			{
				best = worst;
				plan = new PreservePlan(target, now + enable, best, reaction, sipReaction);
			}
		}
		return plan;
	}

	// A decay inside the sip window allows a zero-tick outcome. Otherwise
	// the latest permitted sip has the shortest interval before decay.
	static int windowScore(CombatDecayCycle cycle, int delay, int enable, int sipReaction)
	{
		return Math.max(0, afterSip(cycle, delay, enable) - sipReaction);
	}

	static int afterSip(CombatDecayCycle cycle, int delay, int enable)
	{
		CombatDecayCycle simulation = cycle.copy();
		for (int tick = 1; tick <= delay + 150; tick++)
		{
			// Count a decay on the sip tick conservatively as immediate stat loss.
			if (simulation.step(tick > enable) && tick >= delay) { return tick - delay; }
		}
		return 0;
	}

	boolean matches(CombatDecayCycle cycle, int now, int target)
	{
		if (this.target != target || now > deadline) { return false; }
		for (int activation = Math.max(now, enable); activation <= deadline; activation++)
		{
			if (windowScore(cycle, target - now, activation - now, sipReaction) < remaining) { return false; }
		}
		return true;
	}
}
