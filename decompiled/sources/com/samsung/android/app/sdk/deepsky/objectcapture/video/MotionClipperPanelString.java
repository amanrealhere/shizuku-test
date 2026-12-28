package com.samsung.android.app.sdk.deepsky.objectcapture.video;

import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/objectcapture/video/MotionClipperPanelString;", "", "InProgressString", "", "cancelString", "completedString", "closeString", "viewString", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getInProgressString", "()Ljava/lang/String;", "getCancelString", "getCompletedString", "getCloseString", "getViewString", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "deepsky-sdk-objectcapture-9.5.9_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final /* data */ class MotionClipperPanelString {
    private final String InProgressString;
    private final String cancelString;
    private final String closeString;
    private final String completedString;
    private final String viewString;

    public MotionClipperPanelString() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ MotionClipperPanelString copy$default(MotionClipperPanelString motionClipperPanelString, String str, String str2, String str3, String str4, String str5, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = motionClipperPanelString.InProgressString;
        }
        if ((i11 & 2) != 0) {
            str2 = motionClipperPanelString.cancelString;
        }
        if ((i11 & 4) != 0) {
            str3 = motionClipperPanelString.completedString;
        }
        if ((i11 & 8) != 0) {
            str4 = motionClipperPanelString.closeString;
        }
        if ((i11 & 16) != 0) {
            str5 = motionClipperPanelString.viewString;
        }
        String str6 = str5;
        String str7 = str3;
        return motionClipperPanelString.copy(str, str2, str7, str4, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getInProgressString() {
        return this.InProgressString;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCancelString() {
        return this.cancelString;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCompletedString() {
        return this.completedString;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCloseString() {
        return this.closeString;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getViewString() {
        return this.viewString;
    }

    public final MotionClipperPanelString copy(String InProgressString, String cancelString, String completedString, String closeString, String viewString) {
        AbstractC6405j.m14278f(InProgressString, "InProgressString");
        AbstractC6405j.m14278f(cancelString, "cancelString");
        AbstractC6405j.m14278f(completedString, "completedString");
        AbstractC6405j.m14278f(closeString, "closeString");
        AbstractC6405j.m14278f(viewString, "viewString");
        return new MotionClipperPanelString(InProgressString, cancelString, completedString, closeString, viewString);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MotionClipperPanelString)) {
            return false;
        }
        MotionClipperPanelString motionClipperPanelString = (MotionClipperPanelString) other;
        return AbstractC6405j.m14274b(this.InProgressString, motionClipperPanelString.InProgressString) && AbstractC6405j.m14274b(this.cancelString, motionClipperPanelString.cancelString) && AbstractC6405j.m14274b(this.completedString, motionClipperPanelString.completedString) && AbstractC6405j.m14274b(this.closeString, motionClipperPanelString.closeString) && AbstractC6405j.m14274b(this.viewString, motionClipperPanelString.viewString);
    }

    public final String getCancelString() {
        return this.cancelString;
    }

    public final String getCloseString() {
        return this.closeString;
    }

    public final String getCompletedString() {
        return this.completedString;
    }

    public final String getInProgressString() {
        return this.InProgressString;
    }

    public final String getViewString() {
        return this.viewString;
    }

    public int hashCode() {
        return this.viewString.hashCode() + AbstractC6317a.m14159c(AbstractC6317a.m14159c(AbstractC6317a.m14159c(this.InProgressString.hashCode() * 31, 31, this.cancelString), 31, this.completedString), 31, this.closeString);
    }

    public String toString() {
        String str = this.InProgressString;
        String str2 = this.cancelString;
        String str3 = this.completedString;
        String str4 = this.closeString;
        String str5 = this.viewString;
        StringBuilder sbM17555p = AbstractC8471a.m17555p("MotionClipperPanelString(InProgressString=", str, ", cancelString=", str2, ", completedString=");
        AbstractC0073a.m146B(sbM17555p, str3, ", closeString=", str4, ", viewString=");
        return AbstractC0073a.m167s(sbM17555p, str5, ")");
    }

    public MotionClipperPanelString(String InProgressString, String cancelString, String completedString, String closeString, String viewString) {
        AbstractC6405j.m14278f(InProgressString, "InProgressString");
        AbstractC6405j.m14278f(cancelString, "cancelString");
        AbstractC6405j.m14278f(completedString, "completedString");
        AbstractC6405j.m14278f(closeString, "closeString");
        AbstractC6405j.m14278f(viewString, "viewString");
        this.InProgressString = InProgressString;
        this.cancelString = cancelString;
        this.completedString = completedString;
        this.closeString = closeString;
        this.viewString = viewString;
    }

    public /* synthetic */ MotionClipperPanelString(String str, String str2, String str3, String str4, String str5, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? "" : str, (i11 & 2) != 0 ? "" : str2, (i11 & 4) != 0 ? "" : str3, (i11 & 8) != 0 ? "" : str4, (i11 & 16) != 0 ? "" : str5);
    }
}
