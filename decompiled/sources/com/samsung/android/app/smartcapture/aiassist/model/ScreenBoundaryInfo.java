package com.samsung.android.app.smartcapture.aiassist.model;

import android.content.Context;
import android.graphics.Insets;
import android.graphics.Point;
import android.text.TextUtils;
import android.view.Display;
import android.view.WindowInsets;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.baseutil.view.StatusBarUtils;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/model/ScreenBoundaryInfo;", "", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class ScreenBoundaryInfo {

    /* JADX INFO: renamed from: o */
    public static final Companion f11993o = new Companion(0);

    /* JADX INFO: renamed from: p */
    public static final Point f11994p = new Point(-1, -1);

    /* JADX INFO: renamed from: q */
    public static final Insets f11995q;

    /* JADX INFO: renamed from: r */
    public static ScreenBoundaryInfo f11996r;

    /* JADX INFO: renamed from: a */
    public final Context f11997a;

    /* JADX INFO: renamed from: b */
    public final Display f11998b;

    /* JADX INFO: renamed from: c */
    public final LoggerBase f11999c;

    /* JADX INFO: renamed from: d */
    public Insets f12000d;

    /* JADX INFO: renamed from: e */
    public Point f12001e;

    /* JADX INFO: renamed from: f */
    public Insets f12002f;

    /* JADX INFO: renamed from: g */
    public float f12003g;

    /* JADX INFO: renamed from: h */
    public int f12004h;

    /* JADX INFO: renamed from: i */
    public float f12005i;

    /* JADX INFO: renamed from: j */
    public float f12006j;

    /* JADX INFO: renamed from: k */
    public float f12007k;

    /* JADX INFO: renamed from: l */
    public float f12008l;

    /* JADX INFO: renamed from: m */
    public float f12009m;

    /* JADX INFO: renamed from: n */
    public int f12010n;

    @Metadata(m14255d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/model/ScreenBoundaryInfo$Companion;", "", "<init>", "()V", "", "INVALID_DATA_INT", "I", "", "INVALID_DATA_FLOAT", "F", "Landroid/graphics/Point;", "INVALID_DATA_POINT", "Landroid/graphics/Point;", "Landroid/graphics/Insets;", "INVALID_DATA_INSETS", "Landroid/graphics/Insets;", "Lcom/samsung/android/app/smartcapture/aiassist/model/ScreenBoundaryInfo;", "instance", "Lcom/samsung/android/app/smartcapture/aiassist/model/ScreenBoundaryInfo;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public static ScreenBoundaryInfo m5981a(Companion companion, Context context) {
            companion.getClass();
            AbstractC6405j.m14278f(context, "context");
            ScreenBoundaryInfo screenBoundaryInfo = ScreenBoundaryInfo.f11996r;
            if (screenBoundaryInfo != null) {
                return screenBoundaryInfo;
            }
            ScreenBoundaryInfo screenBoundaryInfo2 = new ScreenBoundaryInfo(context, null);
            ScreenBoundaryInfo.f11996r = screenBoundaryInfo2;
            return screenBoundaryInfo2;
        }

        private Companion() {
        }
    }

    static {
        Insets insetsOf = Insets.of(-1, -1, -1, -1);
        AbstractC6405j.m14277e(insetsOf, "of(...)");
        f11995q = insetsOf;
    }

    public ScreenBoundaryInfo(Context context, Display display) {
        this.f11997a = context;
        this.f11998b = display;
        Logger.f13199a.getClass();
        this.f11999c = Logger.Companion.m6513b("ScreenBoundaryInfo");
        Insets insets = f11995q;
        this.f12000d = insets;
        this.f12001e = f11994p;
        this.f12002f = insets;
        this.f12003g = -1.0f;
        this.f12004h = -1;
        this.f12005i = -1.0f;
        this.f12006j = -1.0f;
        this.f12007k = -1.0f;
        this.f12008l = -1.0f;
        this.f12009m = -1.0f;
        this.f12010n = -1;
    }

    /* JADX INFO: renamed from: a */
    public final float m5971a() {
        if (this.f12009m == -1.0f) {
            this.f12009m = m5977g().y - m5973c().bottom;
        }
        return this.f12009m;
    }

    /* JADX INFO: renamed from: b */
    public final Insets m5972b() {
        if (AbstractC6405j.m14274b(this.f12002f, f11995q)) {
            this.f11999c.mo6511c("Set cutout inset from device utils.", new Object[0]);
            Insets insetsM6284I = DeviceUtils.m6284I(this.f11997a, WindowInsets.Type.displayCutout(), false);
            AbstractC6405j.m14277e(insetsM6284I, "getWindowInsets(...)");
            this.f12002f = insetsM6284I;
        }
        return this.f12002f;
    }

    /* JADX INFO: renamed from: c */
    public final Insets m5973c() {
        if (AbstractC6405j.m14274b(this.f12000d, f11995q)) {
            this.f11999c.mo6511c("Set insets from device utils.", new Object[0]);
            Insets insetsM6284I = DeviceUtils.m6284I(this.f11997a, WindowInsets.Type.navigationBars() | WindowInsets.Type.systemBars(), false);
            AbstractC6405j.m14277e(insetsM6284I, "getWindowInsets(...)");
            this.f12000d = insetsM6284I;
        }
        return this.f12000d;
    }

    /* JADX INFO: renamed from: d */
    public final int m5974d() {
        if (this.f12010n == -1) {
            this.f12010n = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 0 ? 0 : 1;
        }
        return this.f12010n;
    }

    /* JADX INFO: renamed from: e */
    public final float m5975e() {
        if (this.f12005i == -1.0f) {
            this.f12005i = m5973c().left;
        }
        return this.f12005i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScreenBoundaryInfo)) {
            return false;
        }
        ScreenBoundaryInfo screenBoundaryInfo = (ScreenBoundaryInfo) obj;
        return AbstractC6405j.m14274b(this.f11997a, screenBoundaryInfo.f11997a) && AbstractC6405j.m14274b(this.f11998b, screenBoundaryInfo.f11998b);
    }

    /* JADX INFO: renamed from: f */
    public final float m5976f() {
        if (this.f12006j == -1.0f) {
            this.f12006j = m5977g().x - m5973c().right;
        }
        return this.f12006j;
    }

    /* JADX INFO: renamed from: g */
    public final Point m5977g() {
        if (AbstractC6405j.m14274b(this.f12001e, f11994p)) {
            this.f12001e = DeviceUtils.m6332p(this.f11997a, this.f11998b);
        }
        return this.f12001e;
    }

    /* JADX INFO: renamed from: h */
    public final int m5978h() {
        if (this.f12004h == -1) {
            this.f12004h = StatusBarUtils.m6748a(this.f11997a);
        }
        return this.f12004h;
    }

    public final int hashCode() {
        int iHashCode = this.f11997a.hashCode() * 31;
        Display display = this.f11998b;
        return iHashCode + (display == null ? 0 : display.hashCode());
    }

    /* JADX INFO: renamed from: i */
    public final float m5979i() {
        if (this.f12008l == -1.0f) {
            this.f12008l = m5978h();
        }
        return this.f12008l;
    }

    /* JADX INFO: renamed from: j */
    public final float m5980j() {
        if (this.f12007k == -1.0f) {
            this.f12007k = 0.0f;
        }
        return this.f12007k;
    }

    public final String toString() {
        return "ScreenBoundaryInfo(context=" + this.f11997a + ", display=" + this.f11998b + ")";
    }
}
