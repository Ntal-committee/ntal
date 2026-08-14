package net.ntal.ntal.api.DataCapability;

import net.minecraft.ChatFormatting;

import java.util.List;

public record DataCapabilityDisplay(
        String nameKey,
        ChatFormatting nameColor,
        List<Description> descriptions
) {

    public DataCapabilityDisplay {
        descriptions = List.copyOf(descriptions);
    }

    public record Description(
            String key,
            ChatFormatting color,
            List<Object> args
    ) {

        public Description {
            args = List.copyOf(args);
        }
    }
}
