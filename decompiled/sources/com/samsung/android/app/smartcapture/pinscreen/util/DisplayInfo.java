package com.samsung.android.app.smartcapture.pinscreen.util;

import android.content.Context;
import android.graphics.Insets;
import android.graphics.Point;
import android.view.Display;
import android.view.WindowInsets;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.view.StatusBarUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/pinscreen/util/DisplayInfo;", "", "Companion", "pinscreen_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class DisplayInfo {

    /* JADX INFO: renamed from: g */
    public static final Companion f13817g = new Companion(0);

    /* JADX INFO: renamed from: h */
    public static final int f13818h = -1;

    /* JADX INFO: renamed from: i */
    public static final Point f13819i = new Point(-1, -1);

    /* JADX INFO: renamed from: j */
    public static DisplayInfo f13820j;

    /* JADX INFO: renamed from: a */
    public final Context f13821a;

    /* JADX INFO: renamed from: b */
    public final Display f13822b;

    /* JADX INFO: renamed from: c */
    public final PinLoggerImpl f13823c;

    /* JADX INFO: renamed from: d */
    public Point f13824d;

    /* JADX INFO: renamed from: e */
    public int f13825e;

    /* JADX INFO: renamed from: f */
    public int f13826f;

    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/pinscreen/util/DisplayInfo$Companion;", "", "<init>", "()V", "", "INVALID_INT", "I", "Landroid/graphics/Point;", "INVALID_POINT", "Landroid/graphics/Point;", "Lcom/samsung/android/app/smartcapture/pinscreen/util/DisplayInfo;", "instance", "Lcom/samsung/android/app/smartcapture/pinscreen/util/DisplayInfo;", "pinscreen_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    public DisplayInfo(Context context, Display display) {
        this.f13821a = context;
        this.f13822b = display;
        PinLogger.f13827a.getClass();
        this.f13823c = PinLogger.Companion.m6994a("DisplayInfo");
        this.f13824d = f13819i;
        int i11 = f13818h;
        this.f13825e = i11;
        this.f13826f = i11;
    }

    /* JADX INFO: renamed from: a */
    public final int m6991a() {
        if (this.f13826f == f13818h) {
            Insets insetsM6284I = DeviceUtils.m6284I(this.f13821a, WindowInsets.Type.navigationBars(), false);
            int i11 = insetsM6284I.left + insetsM6284I.right + insetsM6284I.bottom;
            this.f13826f = i11;
            this.f13823c.mo6511c(AbstractC8471a.m17545f(i11, "navigationBarHeight: "), new Object[0]);
        }
        return this.f13826f;
    }

    /* JADX INFO: renamed from: b */
    public final Point m6992b() {
        if (AbstractC6405j.m14274b(this.f13824d, f13819i)) {
            this.f13824d = DeviceUtils.m6332p(this.f13821a, this.f13822b);
        }
        return this.f13824d;
    }

    /* JADX INFO: renamed from: c */
    public final int m6993c() {
        if (this.f13825e == f13818h) {
            this.f13825e = StatusBarUtils.m6748a(this.f13821a);
        }
        this.f13823c.mo6511c(AbstractC8471a.m17545f(this.f13825e, "statusBarHeight: "), new Object[0]);
        return this.f13825e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DisplayInfo)) {
            return false;
        }
        DisplayInfo displayInfo = (DisplayInfo) obj;
        return AbstractC6405j.m14274b(this.f13821a, displayInfo.f13821a) && AbstractC6405j.m14274b(this.f13822b, displayInfo.f13822b);
    }

    public final int hashCode() {
        int iHashCode = this.f13821a.hashCode() * 31;
        Display display = this.f13822b;
        return iHashCode + (display == null ? 0 : display.hashCode());
    }

    public final String toString() {
        return "DisplayInfo(context=" + this.f13821a + ", dexDisplay=" + this.f13822b + ")";
    }
}
