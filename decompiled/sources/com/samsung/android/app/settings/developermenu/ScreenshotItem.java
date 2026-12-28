package com.samsung.android.app.settings.developermenu;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/settings/developermenu/ScreenshotItem;", "", "SmartCapture-6.3.51.8_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class ScreenshotItem {

    /* JADX INFO: renamed from: a */
    public final long f10092a;

    /* JADX INFO: renamed from: b */
    public final long f10093b;

    /* JADX INFO: renamed from: c */
    public final String f10094c;

    /* JADX INFO: renamed from: d */
    public final List f10095d;

    public ScreenshotItem(long j11, long j12, String str) {
        ArrayList arrayList = new ArrayList();
        this.f10092a = j11;
        this.f10093b = j12;
        this.f10094c = str;
        this.f10095d = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScreenshotItem)) {
            return false;
        }
        ScreenshotItem screenshotItem = (ScreenshotItem) obj;
        return this.f10092a == screenshotItem.f10092a && this.f10093b == screenshotItem.f10093b && AbstractC6405j.m14274b(this.f10094c, screenshotItem.f10094c) && AbstractC6405j.m14274b(this.f10095d, screenshotItem.f10095d);
    }

    public final int hashCode() {
        return this.f10095d.hashCode() + AbstractC6317a.m14159c(AbstractC0073a.m153e(Long.hashCode(this.f10092a) * 31, this.f10093b, 31), 31, this.f10094c);
    }

    public final String toString() {
        StringBuilder sbM169u = AbstractC0073a.m169u(this.f10092a, "ScreenshotItem(secMediaId=", ", mediaId=");
        sbM169u.append(this.f10093b);
        sbM169u.append(", title=");
        sbM169u.append(this.f10094c);
        sbM169u.append(", sceneNames=");
        sbM169u.append(this.f10095d);
        sbM169u.append(")");
        return sbM169u.toString();
    }
}
