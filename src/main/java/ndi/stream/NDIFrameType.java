package ndi.stream;

/**
 * Represents the type of an arbitrary frame provided by NDIStream.
 */
public enum NDIFrameType {
    NONE(0),
    VIDEO(1),
    AUDIO(2),
    METADATA(3),
    ERROR(4),

    /**
     * Indicates that the settings on the input have changed.
     * This will be returned from {@link NDIReceiver#receiveCapture} when a device is known
     * to have new settings, for instance the web URL has changed or the device is now
     * a PTZ camera.
     */
    STATUS_CHANGE(100),

    /**
     * Indicates that the source has changed.
     * This will be returned from {@link NDIReceiver#receiveCapture} when the source that the
     * receiver is connected to has changed. Added in the NDI SDK 6.x
     * ({@code NDIlib_frame_type_source_change}). The frame carries no data.
     */
    SOURCE_CHANGE(101);

    final int id;

    NDIFrameType(int id) {
        this.id = id;
    }

    /**
     * Queries the {@link NDIFrameType} based on an internal ID.
     * Throws an {@link IllegalArgumentException} for an unsupported ID.
     *
     * @param id The internal ID to query for.
     * @return The enum instance representing the frame type.
     */
    public static NDIFrameType valueOf(int id) {
        switch (id) {
            case 0: return NONE;
            case 1: return VIDEO;
            case 2: return AUDIO;
            case 3: return METADATA;
            case 4: return ERROR;
            case 100: return STATUS_CHANGE;
            case 101: return SOURCE_CHANGE;
            default: throw new IllegalArgumentException("Unknown frame type id: " + id);
        }
    }
}
