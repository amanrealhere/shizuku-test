package com.aman.shizukutest;

import androidx.core.content.FileProvider;

/**
 * Dedicated provider for temporary, read-only sharing of the latest screenshot.
 * A concrete subclass follows AndroidX FileProvider's documented integration
 * pattern and avoids device-specific issues with declaring FileProvider directly.
 */
public final class ScreenshotFileProvider extends FileProvider {
    public ScreenshotFileProvider() {
        super();
    }
}
