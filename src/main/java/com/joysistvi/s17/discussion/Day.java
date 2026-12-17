package com.joysistvi.s17.discussion;

    enum Role {
    TRAINEE(1),
    ADMIN(2),
    TRAINER(3);

    private final int code;

    Role(int code) {
        this.code = code;
    }

    public int getCode() {
        return code;
    }

    public static Role fromCode(int code) {
        for (Role r : values()) {
            if (r.code == code) {
                return r;
            }
        }
        return null;
    }
}