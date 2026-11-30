package com.menaphite;

import java.awt.Color;
import net.runelite.client.config.Config;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;
import net.runelite.client.config.ConfigSection;
import net.runelite.client.config.Range;

@ConfigGroup(MenaphiteRemedyRemindersConfig.GROUP)
public interface MenaphiteRemedyRemindersConfig extends Config
{
	String GROUP = "menaphiteRemedyReminders";

	@ConfigSection(name = "Menaphite reminders", description = "Sip reminders for timed boosts", position = 2)
	String MENAPHITE = "menaphite";

	@ConfigSection(name = "Preserve reminders", description = "Prayer reminders for boosted stats", position = 0)
	String PRESERVE = "preserve";

	@ConfigItem(keyName = "menaphiteEnabled", name = "Enable reminders", description = "Prompt to sip a Menaphite remedy", section = MENAPHITE, position = 0)
	default boolean menaphiteEnabled() { return true; }

	@ConfigItem(keyName = "preserveEnabled", name = "Enable reminders", description = "Requires Preserve unlocked, 55 Prayer and at least one Prayer point.", section = PRESERVE, position = 0)
	default boolean preserveEnabled() { return true; }
	@Range(min = 1, max = 300)
	@ConfigItem(keyName = "remindSeconds", name = "Reaction time (seconds)",
		description = "Time to act after each prompt. Higher values allow slower clicks and can prompt you to sip earlier.", section = MISC, position = 2)
	default int remindSeconds()
	{
		return 10;
	}

	@ConfigItem(keyName = "sendNotification", name = "Send notification",
		description = "Send a RuneLite notification", section = MENAPHITE, position = 1)
	default boolean sendNotification() { return false; }

	@ConfigItem(keyName = "showOverhead", name = "Show overhead text",
		description = "Show a reminder above your head for five seconds", section = MENAPHITE, position = 3)
	default boolean showOverhead() { return true; }

	@ConfigItem(keyName = "showInfobox", name = "Show infobox",
		description = "Show a Menaphite remedy infobox until the boost expires", section = MENAPHITE, position = 2)
	default boolean showInfobox() { return true; }

	@ConfigItem(keyName = "overheadMessage", name = "Overhead message",
		description = "Text displayed above your head", section = MENAPHITE, position = 5)
	default String overheadMessage() { return "Sip Menaphite remedy!"; }

	@ConfigItem(keyName = "overheadColour", name = "Overhead colour",
		description = "Colour of the overhead reminder", section = MENAPHITE, position = 6)
	default Color overheadColour() { return new Color(80, 180, 255); }


	@ConfigItem(keyName = "saturatedHeart", name = "Saturated heart",
		description = "Remind before saturated heart expires", section = MENAPHITE, position = 10)
	default boolean saturatedHeart() { return false; }

	@ConfigItem(keyName = "heartOnlyWhenBanked", name = "Heart outside inventory only",
		description = "Skip heart reminders while carrying the saturated heart.",
		section = MENAPHITE, position = 11)
	default boolean heartOnlyWhenBanked() { return true; }

	@ConfigItem(keyName = "divineSuperCombat", name = "Divine super combat",
		description = "Remind before divine super combat expires", section = MENAPHITE, position = 12)
	default boolean divineSuperCombat() { return true; }

	@ConfigItem(keyName = "divineSuperAttack", name = "Divine super attack",
		description = "Remind before divine super attack expires", section = MENAPHITE, position = 13)
	default boolean divineSuperAttack() { return true; }

	@ConfigItem(keyName = "divineSuperStrength", name = "Divine super strength",
		description = "Remind before divine super strength expires", section = MENAPHITE, position = 14)
	default boolean divineSuperStrength() { return true; }

	@ConfigItem(keyName = "divineSuperDefence", name = "Divine super defence",
		description = "Remind before divine super defence expires", section = MENAPHITE, position = 15)
	default boolean divineSuperDefence() { return true; }

	@ConfigItem(keyName = "divineRanging", name = "Divine ranging",
		description = "Remind before divine ranging expires", section = MENAPHITE, position = 16)
	default boolean divineRanging() { return true; }

	@ConfigItem(keyName = "divineBastion", name = "Divine bastion",
		description = "Remind before divine bastion expires", section = MENAPHITE, position = 17)
	default boolean divineBastion() { return true; }

	@ConfigItem(keyName = "divineBattlemage", name = "Divine battlemage",
		description = "Remind before divine battlemage expires", section = MENAPHITE, position = 18)
	default boolean divineBattlemage() { return true; }

	@ConfigSection(name = "Misc", description = "Timing and extra options", position = 3)
	String MISC = "misc";

	@ConfigItem(keyName = "showBoostDecay", name = "Show boost decay timer",
		description = "Count down to the next predicted stat decay.",
		section = MISC, position = 1)
	default boolean showBoostDecay() { return false; }

	@ConfigItem(keyName = "promptPreserve", name = "Time Preserve for Menaphite",
		description = "Plan Preserve around an upcoming sip reminder.",
		section = PRESERVE, position = 10)
	default boolean promptPreserve() { return true; }
	@ConfigItem(keyName = "preserveNotification", name = "Send notification", description = "Send a RuneLite Preserve notification", section = PRESERVE, position = 1)
	default boolean preserveNotification() { return false; }

	@ConfigItem(keyName = "preserveInfobox", name = "Show infobox", description = "Show a Preserve activation infobox", section = PRESERVE, position = 2)
	default boolean preserveInfobox() { return true; }

	@ConfigItem(keyName = "preserveOverhead", name = "Show overhead text", description = "Show the Preserve message above your head", section = PRESERVE, position = 3)
	default boolean preserveOverhead() { return true; }

	@ConfigItem(keyName = "preserveMessage", name = "Overhead message", description = "Text for the Preserve overhead reminder", section = PRESERVE, position = 4)
	default String preserveMessage() { return "Enable Preserve!"; }

	@ConfigItem(keyName = "preserveColour", name = "Overhead colour", description = "Colour of the Preserve overhead reminder", section = PRESERVE, position = 5)
	default Color preserveColour() { return new Color(180, 100, 255); }

	@ConfigSection(name = "Minimum boosts", description = "Levels above base for Menaphite and Preserve prompts", position = 1)
	String MINIMUM = "minimumBoosts";

	@Range(min = 0, max = 100)
	@ConfigItem(keyName = "minimumAttack", name = "Attack", description = "Levels above base. Set to 0 for any boost.", section = MINIMUM, position = 0)
	default int minimumAttack() { return 17; }

	@Range(min = 0, max = 100)
	@ConfigItem(keyName = "minimumStrength", name = "Strength", description = "Levels above base. Set to 0 for any boost.", section = MINIMUM, position = 1)
	default int minimumStrength() { return 17; }

	@Range(min = 0, max = 100)
	@ConfigItem(keyName = "minimumDefence", name = "Defence", description = "Levels above base. Set to 0 for any boost.", section = MINIMUM, position = 2)
	default int minimumDefence() { return 17; }

	@Range(min = 0, max = 100)
	@ConfigItem(keyName = "minimumRanged", name = "Ranged", description = "Levels above base. Set to 0 for any boost.", section = MINIMUM, position = 3)
	default int minimumRanged() { return 11; }

	@Range(min = 0, max = 100)
	@ConfigItem(keyName = "minimumMagic", name = "Magic", description = "Levels above base. Set to 0 for any boost.", section = MINIMUM, position = 4)
	default int minimumMagic() { return 8; }

	@Range(min = 0, max = 100)
	@ConfigItem(keyName = "minimumPreserveBoost", name = "Skilling", description = "Levels above base for skilling Preserve prompts. Set to 0 for any boost.", section = MINIMUM, position = 5)
	default int minimumPreserveBoost() { return 5; }

	@ConfigItem(keyName = "preserveCombat", name = "Combat boosts", description = "Prompt for regularly-decaying Attack, Strength, Ranged and Magic boosts", section = PRESERVE, position = 7)
	default boolean preserveCombat() { return true; }

	@ConfigItem(keyName = "preserveDefence", name = "Defence boosts", description = "Count Defence boosts for both Preserve and Menaphite reminders.", section = PRESERVE, position = 8)
	default boolean preserveDefence() { return false; }

	@ConfigItem(keyName = "preserveNonCombat", name = "Skilling boosts", description = "Prompt when a regularly-decaying non-combat boost is detected", section = PRESERVE, position = 9)
	default boolean preserveNonCombat() { return false; }
}
