package com.samsung.android.app.smartcapture.pinscreen.controller.text;

import android.content.Context;
import android.graphics.Bitmap;
import com.samsung.android.app.smartcapture.baseutil.image.ImageUtils;
import com.samsung.android.app.smartcapture.pinscreen.util.PinLogger;
import com.samsung.android.app.smartcapture.pinscreen.util.PinLoggerImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6866o;
import p008a7.C0153r;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p021ay.C0915p1;
import p203hy.C5518c;
import p522w9.AbstractC11248pe;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/pinscreen/controller/text/FloatingWindowTextExtractionDelegate;", "", "Companion", "pinscreen_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class FloatingWindowTextExtractionDelegate {

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ int f13678g = 0;

    /* JADX INFO: renamed from: a */
    public final Context f13679a;

    /* JADX INFO: renamed from: b */
    public final PinLoggerImpl f13680b;

    /* JADX INFO: renamed from: c */
    public final C5518c f13681c;

    /* JADX INFO: renamed from: d */
    public C0915p1 f13682d;

    /* JADX INFO: renamed from: e */
    public final C6866o f13683e;

    /* JADX INFO: renamed from: f */
    public final Bitmap f13684f;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/pinscreen/controller/text/FloatingWindowTextExtractionDelegate$Companion;", "", "<init>", "()V", "TAG", "", "pinscreen_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    public FloatingWindowTextExtractionDelegate(Context context, String filePath) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(filePath, "filePath");
        this.f13679a = context;
        PinLogger.f13827a.getClass();
        this.f13680b = PinLogger.Companion.m6994a("FloatingWindowTextExtractionDelegate");
        this.f13681c = AbstractC0878d0.m2361c(AbstractC0899k0.f3948a);
        this.f13683e = AbstractC11248pe.m20529b(new C0153r(27, this));
        this.f13684f = ImageUtils.m6472i(filePath);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m6980a() {
        C0915p1 c0915p1 = this.f13682d;
        return c0915p1 == null || c0915p1.isCancelled();
    }
}
