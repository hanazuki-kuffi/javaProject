package inheritence.example28;

import inheritence.example11.Rectangle;
import inheritence.example12.Manager;

public class RecyclableMaterial {

    private int code;
    private MaterialType type;
    private boolean isRecyclable;
    private String description;

    public RecyclableMaterial(int code, MaterialType type, boolean isRecyclable, String description) {

        this.code = code;
        this.type = type;
        this.isRecyclable = isRecyclable;
        this .description = description;
    }

    public int getCode() {

        return code;
    }

    public MaterialType getType() {

        return type;
    }

    public boolean isRecyclable() {

        return isRecyclable;
    }

    public String getDescription() {
        return description;
    }
}
