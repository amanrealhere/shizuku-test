package com.samsung.android.app.smartcapture.aiassist.controller.event;

import android.hardware.display.DisplayManager;
import android.view.Display;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/event/CrossDisplayDragDetector;", "", "<init>", "()V", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class CrossDisplayDragDetector {

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ int f11300h = 0;

    /* JADX INFO: renamed from: c */
    public DisplayManager f11303c;

    /* JADX INFO: renamed from: d */
    public boolean f11304d;

    /* JADX INFO: renamed from: f */
    public float f11306f;

    /* JADX INFO: renamed from: g */
    public float f11307g;

    /* JADX INFO: renamed from: a */
    public float f11301a = Float.NaN;

    /* JADX INFO: renamed from: b */
    public float f11302b = Float.NaN;

    /* JADX INFO: renamed from: e */
    public final CrossDisplayDragDetector$displayListener$1 f11305e = new DisplayManager.DisplayListener() { // from class: com.samsung.android.app.smartcapture.aiassist.controller.event.CrossDisplayDragDetector$displayListener$1
        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayAdded(int i11) {
            int i12 = CrossDisplayDragDetector.f11300h;
            this.f11308a.m5816b();
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayChanged(int i11) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayRemoved(int i11) {
            int i12 = CrossDisplayDragDetector.f11300h;
            this.f11308a.m5816b();
        }
    };

    @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/event/CrossDisplayDragDetector$Companion;", "", "<init>", "()V", "EDGE_SLACK_PX", "", "RELATIVE_MISMATCH_RATIO", "ABSOLUTE_JUMP_RATIO", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m5815a(float f11, float f12, float f13, float f14, int i11, int i12) {
        if (f11 < -2.0f || f12 < -2.0f || f11 > i11 + 2.0f || f12 > i12 + 2.0f) {
            return true;
        }
        float f15 = f11 - this.f11301a;
        float f16 = f12 - this.f11302b;
        if (f13 == 0.0f && f14 == 0.0f) {
            return ((float) Math.hypot((double) f15, (double) f16)) > ((float) Math.max(i11, i12)) * 0.5f;
        }
        return ((float) Math.hypot((double) (f15 - f13), (double) (f16 - f14))) > ((float) Math.min(i11, i12)) * 0.25f;
    }

    /* JADX INFO: renamed from: b */
    public final void m5816b() {
        Display[] displays;
        DisplayManager displayManager = this.f11303c;
        boolean z9 = ((displayManager == null || (displays = displayManager.getDisplays()) == null) ? 0 : displays.length) > 1;
        this.f11304d = z9;
        if (z9) {
            return;
        }
        this.f11301a = Float.NaN;
        this.f11302b = Float.NaN;
    }
}
