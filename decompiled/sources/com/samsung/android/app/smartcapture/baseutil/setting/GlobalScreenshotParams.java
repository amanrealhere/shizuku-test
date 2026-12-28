package com.samsung.android.app.smartcapture.baseutil.setting;

import android.os.Bundle;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class GlobalScreenshotParams {

    /* JADX INFO: renamed from: a */
    public int f13387a = -1;

    /* JADX INFO: renamed from: b */
    public int f13388b = 1;

    /* JADX INFO: renamed from: c */
    public int f13389c = 0;

    /* JADX INFO: renamed from: d */
    public FrameInfo f13390d = null;

    /* JADX INFO: renamed from: e */
    public boolean f13391e = true;

    /* JADX INFO: renamed from: f */
    public boolean f13392f = false;

    /* JADX INFO: renamed from: g */
    public String f13393g = null;

    /* JADX INFO: renamed from: h */
    public String f13394h = null;

    /* JADX INFO: renamed from: i */
    public UUID f13395i;

    public static class FrameInfo {

        /* JADX INFO: renamed from: a */
        public boolean f13396a = false;

        /* JADX INFO: renamed from: b */
        public boolean f13397b = false;

        /* JADX INFO: renamed from: c */
        public int f13398c = 0;

        /* JADX INFO: renamed from: d */
        public int f13399d = 0;

        /* JADX INFO: renamed from: e */
        public int f13400e = 0;

        /* JADX INFO: renamed from: f */
        public int f13401f = 0;

        /* JADX INFO: renamed from: g */
        public int f13402g = 0;

        /* JADX INFO: renamed from: h */
        public int f13403h = 0;

        /* JADX INFO: renamed from: i */
        public int f13404i = 0;
    }

    private GlobalScreenshotParams() {
    }

    /* JADX INFO: renamed from: a */
    public static GlobalScreenshotParams m6680a(Bundle bundle) {
        if (bundle == null) {
            Log.m6501a("GlobalScreenshotParams", "params is null");
            return null;
        }
        GlobalScreenshotParams globalScreenshotParams = new GlobalScreenshotParams();
        globalScreenshotParams.f13390d = new FrameInfo();
        globalScreenshotParams.f13387a = bundle.getInt("originId", -1);
        globalScreenshotParams.f13388b = bundle.getInt("captureMode", 1);
        globalScreenshotParams.f13389c = bundle.getInt("captureDisplay", 0);
        globalScreenshotParams.f13390d.f13396a = bundle.getBoolean("statusBarVisible", false);
        globalScreenshotParams.f13390d.f13397b = bundle.getBoolean("navigationBarVisible", false);
        globalScreenshotParams.f13390d.f13398c = bundle.getInt("statusBarHeight", 0);
        globalScreenshotParams.f13390d.f13399d = bundle.getInt("navigationBarHeight", 0);
        globalScreenshotParams.f13390d.f13400e = bundle.getInt("rotation", 0);
        globalScreenshotParams.f13391e = bundle.getBoolean("isSmartCaptureVisible", true);
        globalScreenshotParams.f13390d.f13401f = bundle.getInt("safeInsetLeft", 0);
        globalScreenshotParams.f13390d.f13402g = bundle.getInt("safeInsetTop", 0);
        globalScreenshotParams.f13390d.f13403h = bundle.getInt("safeInsetRight", 0);
        globalScreenshotParams.f13390d.f13404i = bundle.getInt("safeInsetBottom", 0);
        globalScreenshotParams.f13392f = bundle.getBoolean("isSubDisplayCapture", false);
        globalScreenshotParams.f13393g = bundle.getString("thumbnailFilePath", null);
        globalScreenshotParams.f13395i = (UUID) bundle.getSerializable("requestId", UUID.class);
        globalScreenshotParams.f13394h = bundle.getString("updateId");
        return globalScreenshotParams;
    }

    /* JADX INFO: renamed from: b */
    public final int m6681b() {
        FrameInfo frameInfo = this.f13390d;
        if (frameInfo == null) {
            return 0;
        }
        int i11 = frameInfo.f13401f;
        return i11 > 0 ? i11 : frameInfo.f13403h;
    }

    /* JADX INFO: renamed from: c */
    public final int m6682c() {
        FrameInfo frameInfo = this.f13390d;
        if (frameInfo == null) {
            return 0;
        }
        return frameInfo.f13399d;
    }

    /* JADX INFO: renamed from: d */
    public final int m6683d() {
        FrameInfo frameInfo = this.f13390d;
        if (frameInfo == null) {
            return 0;
        }
        return frameInfo.f13400e;
    }

    /* JADX INFO: renamed from: e */
    public final int m6684e() {
        FrameInfo frameInfo = this.f13390d;
        if (frameInfo == null) {
            return 0;
        }
        return frameInfo.f13398c;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m6685f() {
        if (Rune.f13092v0) {
            return this.f13389c > 1;
        }
        return this.f13389c == 2;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m6686g() {
        FrameInfo frameInfo = this.f13390d;
        if (frameInfo == null) {
            return false;
        }
        return frameInfo.f13397b;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m6687h() {
        FrameInfo frameInfo = this.f13390d;
        if (frameInfo == null) {
            return false;
        }
        return frameInfo.f13396a;
    }

    /* JADX INFO: renamed from: i */
    public final Bundle m6688i() {
        if (this.f13390d == null) {
            Log.m6501a("GlobalScreenshotParams", "saveToBundle() mFrameInfo is null");
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("originId", this.f13387a);
        bundle.putInt("captureMode", this.f13388b);
        bundle.putInt("captureDisplay", this.f13389c);
        bundle.putBoolean("statusBarVisible", this.f13390d.f13396a);
        bundle.putBoolean("navigationBarVisible", this.f13390d.f13397b);
        bundle.putInt("statusBarHeight", this.f13390d.f13398c);
        bundle.putInt("navigationBarHeight", this.f13390d.f13399d);
        bundle.putInt("rotation", this.f13390d.f13400e);
        bundle.putBoolean("isSmartCaptureVisible", this.f13391e);
        bundle.putInt("safeInsetLeft", this.f13390d.f13401f);
        bundle.putInt("safeInsetTop", this.f13390d.f13402g);
        bundle.putInt("safeInsetRight", this.f13390d.f13403h);
        bundle.putInt("safeInsetBottom", this.f13390d.f13404i);
        bundle.putBoolean("isSubDisplayCapture", this.f13392f);
        bundle.putString("thumbnailFilePath", this.f13393g);
        bundle.putSerializable("requestId", this.f13395i);
        bundle.putString("updateId", this.f13394h);
        return bundle;
    }
}
