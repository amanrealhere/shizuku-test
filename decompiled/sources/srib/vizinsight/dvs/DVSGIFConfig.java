package srib.vizinsight.dvs;

import android.net.Uri;

/* JADX INFO: loaded from: classes2.dex */
public class DVSGIFConfig {
    private int currentIndex;
    private int fps;
    private int max_resolution;
    private String savePath;
    private int screenHeight;
    private int screenWidth;
    private int touchX;
    private int touchY;
    private Uri url;

    public DVSGIFConfig(int i11, int i12, int i13, int i14, int i15, Uri uri, String str, int i16, int i17) {
        this.max_resolution = i11;
        this.fps = i12;
        this.touchX = i13;
        this.touchY = i14;
        this.currentIndex = i15;
        this.url = uri;
        this.savePath = str;
        this.screenWidth = i16;
        this.screenHeight = i17;
    }

    public int getCurrentIndex() {
        return this.currentIndex;
    }

    public int getFps() {
        return this.fps;
    }

    public int getMax_resolution() {
        return this.max_resolution;
    }

    public String getSavePath() {
        return this.savePath;
    }

    public int getScreenHeight() {
        return this.screenHeight;
    }

    public int getScreenWidth() {
        return this.screenWidth;
    }

    public int getTouchX() {
        return this.touchX;
    }

    public int getTouchY() {
        return this.touchY;
    }

    public Uri getUrl() {
        return this.url;
    }

    public DVSGIFConfig(int i11, int i12, int i13, int i14, int i15, Uri uri) {
        this.max_resolution = i11;
        this.fps = i12;
        this.touchX = i13;
        this.touchY = i14;
        this.currentIndex = i15;
        this.url = uri;
        this.savePath = "";
    }
}
