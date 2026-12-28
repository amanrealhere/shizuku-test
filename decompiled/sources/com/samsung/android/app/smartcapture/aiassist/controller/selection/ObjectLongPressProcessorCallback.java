package com.samsung.android.app.smartcapture.aiassist.controller.selection;

import kotlin.Metadata;
import p526wg.C11449a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/selection/ObjectLongPressProcessorCallback;", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class ObjectLongPressProcessorCallback {

    /* JADX INFO: renamed from: a */
    public final C11449a f11603a;

    /* JADX INFO: renamed from: b */
    public final C11449a f11604b;

    /* JADX INFO: renamed from: c */
    public final C11449a f11605c;

    public ObjectLongPressProcessorCallback(C11449a c11449a, C11449a c11449a2, C11449a c11449a3) {
        this.f11603a = c11449a;
        this.f11604b = c11449a2;
        this.f11605c = c11449a3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ObjectLongPressProcessorCallback)) {
            return false;
        }
        ObjectLongPressProcessorCallback objectLongPressProcessorCallback = (ObjectLongPressProcessorCallback) obj;
        return this.f11603a.equals(objectLongPressProcessorCallback.f11603a) && this.f11604b.equals(objectLongPressProcessorCallback.f11604b) && this.f11605c.equals(objectLongPressProcessorCallback.f11605c);
    }

    public final int hashCode() {
        return this.f11605c.hashCode() + ((this.f11604b.hashCode() + (this.f11603a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "ObjectLongPressProcessorCallback(overlayControllerProvider=" + this.f11603a + ", screenshotProvider=" + this.f11604b + ", cancelObjectIndicator=" + this.f11605c + ")";
    }
}
