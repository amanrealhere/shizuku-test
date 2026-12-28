package com.samsung.android.app.smartcapture.pinscreen.model;

import android.graphics.Rect;
import com.samsung.android.app.smartcapture.baseutil.content.SmartClipDataExtractor;
import com.samsung.android.app.smartcapture.pinscreen.controller.PinScreenController$handlePinRequest$onUiActionListener$1;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/pinscreen/model/PinData;", "", "Companion", "pinscreen_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class PinData {

    /* JADX INFO: renamed from: m */
    public static final Companion f13767m = new Companion(0);

    /* JADX INFO: renamed from: a */
    public String f13768a;

    /* JADX INFO: renamed from: b */
    public Rect f13769b;

    /* JADX INFO: renamed from: c */
    public boolean f13770c;

    /* JADX INFO: renamed from: d */
    public float f13771d;

    /* JADX INFO: renamed from: e */
    public SmartClipDataExtractor.WebData f13772e;

    /* JADX INFO: renamed from: f */
    public boolean f13773f;

    /* JADX INFO: renamed from: g */
    public boolean f13774g;

    /* JADX INFO: renamed from: h */
    public float f13775h;

    /* JADX INFO: renamed from: i */
    public float f13776i;

    /* JADX INFO: renamed from: j */
    public String f13777j;

    /* JADX INFO: renamed from: k */
    public String f13778k;

    /* JADX INFO: renamed from: l */
    public PinScreenController$handlePinRequest$onUiActionListener$1 f13779l;

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/pinscreen/model/PinData$Companion;", "", "<init>", "()V", "pinscreen_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PinData)) {
            return false;
        }
        PinData pinData = (PinData) obj;
        return AbstractC6405j.m14274b(this.f13768a, pinData.f13768a) && AbstractC6405j.m14274b(this.f13769b, pinData.f13769b) && this.f13770c == pinData.f13770c && Float.compare(this.f13771d, pinData.f13771d) == 0 && AbstractC6405j.m14274b(this.f13772e, pinData.f13772e) && this.f13773f == pinData.f13773f && this.f13774g == pinData.f13774g && Float.compare(this.f13775h, pinData.f13775h) == 0 && Float.compare(this.f13776i, pinData.f13776i) == 0 && AbstractC6405j.m14274b(this.f13777j, pinData.f13777j) && AbstractC6405j.m14274b(this.f13778k, pinData.f13778k) && AbstractC6405j.m14274b(this.f13779l, pinData.f13779l);
    }

    public final int hashCode() {
        int iM149a = AbstractC0073a.m149a(this.f13771d, AbstractC0073a.m151c((this.f13769b.hashCode() + (this.f13768a.hashCode() * 31)) * 31, 31, this.f13770c), 31);
        SmartClipDataExtractor.WebData webData = this.f13772e;
        return this.f13779l.hashCode() + AbstractC6317a.m14159c(AbstractC6317a.m14159c(AbstractC0073a.m149a(this.f13776i, AbstractC0073a.m149a(this.f13775h, AbstractC0073a.m151c(AbstractC0073a.m151c((iM149a + (webData == null ? 0 : webData.hashCode())) * 31, 31, this.f13773f), 31, this.f13774g), 31), 31), 31, this.f13777j), 31, this.f13778k);
    }

    public final String toString() {
        return "PinData(savedFilePath=" + this.f13768a + ", cropRect=" + this.f13769b + ", isFromPreview=" + this.f13770c + ", resizeScaleRate=" + this.f13771d + ", webData=" + this.f13772e + ", isGif=" + this.f13773f + ", isMultiWindow=" + this.f13774g + ", startX=" + this.f13775h + ", startY=" + this.f13776i + ", id=" + this.f13777j + ", topApplicationName=" + this.f13778k + ", onUiActionListener=" + this.f13779l + ")";
    }
}
