package com.menaphite;

import java.util.function.Predicate;
import net.runelite.api.Client;
import net.runelite.api.Skill;
import static net.runelite.api.Skill.*;
import net.runelite.api.gameval.VarbitID;

enum Effect
{
	SATURATED_HEART("Saturated heart", VarbitID.SATURATED_HEART_TIME, MenaphiteRemedyRemindersConfig::saturatedHeart, MAGIC),
	DIVINE_SUPER_COMBAT("Divine super combat", VarbitID.DIVINECOMBAT_POTION_TIME, MenaphiteRemedyRemindersConfig::divineSuperCombat, ATTACK, STRENGTH, DEFENCE),
	DIVINE_SUPER_ATTACK("Divine super attack", VarbitID.DIVINEATTACK_POTION_TIME, MenaphiteRemedyRemindersConfig::divineSuperAttack, ATTACK),
	DIVINE_SUPER_STRENGTH("Divine super strength", VarbitID.DIVINESTRENGTH_POTION_TIME, MenaphiteRemedyRemindersConfig::divineSuperStrength, STRENGTH),
	DIVINE_SUPER_DEFENCE("Divine super defence", VarbitID.DIVINEDEFENCE_POTION_TIME, MenaphiteRemedyRemindersConfig::divineSuperDefence, DEFENCE),
	DIVINE_RANGING("Divine ranging", VarbitID.DIVINERANGE_POTION_TIME, MenaphiteRemedyRemindersConfig::divineRanging, RANGED),
	DIVINE_BASTION("Divine bastion", VarbitID.DIVINEBASTION_POTION_TIME, MenaphiteRemedyRemindersConfig::divineBastion, RANGED, DEFENCE),
	DIVINE_BATTLEMAGE("Divine battlemage", VarbitID.DIVINEBATTLEMAGE_POTION_TIME, MenaphiteRemedyRemindersConfig::divineBattlemage, MAGIC, DEFENCE);

	final String displayName;
	final int varbit;
	private final Predicate<MenaphiteRemedyRemindersConfig> enabled;
	private final Skill[] skills;

	Effect(String displayName, int varbit, Predicate<MenaphiteRemedyRemindersConfig> enabled, Skill... skills)
	{
		this.displayName = displayName;
		this.varbit = varbit;
		this.enabled = enabled;
		this.skills = skills;
	}

	static boolean meetsMinimum(Client client, MenaphiteRemedyRemindersConfig config, Skill skill)
	{
		int minimum;
		switch (skill)
		{
			case ATTACK: minimum = config.minimumAttack(); break;
			case STRENGTH: minimum = config.minimumStrength(); break;
			case DEFENCE: minimum = config.minimumDefence(); break;
			case RANGED: minimum = config.minimumRanged(); break;
			case MAGIC: minimum = config.minimumMagic(); break;
			default: minimum = config.minimumPreserveBoost(); break;
		}
		return client.getBoostedSkillLevel(skill) - client.getRealSkillLevel(skill) >= Math.max(1, minimum);
	}

	boolean hasBoost(Client client, MenaphiteRemedyRemindersConfig config)
	{
		for (Skill skill : skills)
		{
			if (skill == DEFENCE && !config.preserveDefence()) { continue; }
			if (meetsMinimum(client, config, skill)) { return true; }
		}
		return false;
	}

	boolean enabled(MenaphiteRemedyRemindersConfig config)
	{
		return enabled.test(config);
	}

	static Effect forVarbit(int varbit)
	{
		for (Effect effect : values())
		{
			if (effect.varbit == varbit) { return effect; }
		}
		return null;
	}

	boolean covers(Effect effect)
	{
		if (this == DIVINE_SUPER_COMBAT)
		{
			return effect == DIVINE_SUPER_ATTACK || effect == DIVINE_SUPER_STRENGTH || effect == DIVINE_SUPER_DEFENCE;
		}
		if (this == DIVINE_BASTION)
		{
			return effect == DIVINE_RANGING || effect == DIVINE_SUPER_DEFENCE;
		}
		return this == DIVINE_BATTLEMAGE && effect == DIVINE_SUPER_DEFENCE;
	}
}
