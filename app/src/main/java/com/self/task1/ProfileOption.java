package com.self.task1;

public class ProfileOption {
    private int iconResId;
    private String optionName;

    public ProfileOption(int iconResId, String optionName) {
        this.iconResId = iconResId;
        this.optionName = optionName;
    }

    public int getIconResId() {
        return iconResId;
    }

    public String getOptionName() {
        return optionName;
    }
}