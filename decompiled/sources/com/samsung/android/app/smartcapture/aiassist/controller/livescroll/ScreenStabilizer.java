package com.samsung.android.app.smartcapture.aiassist.controller.livescroll;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.view.Display;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.baseutil.view.CaptureUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import lu.C6864m;
import p008a7.RunnableC0139k;
import p474u9.AbstractC10177l0;
import p522w9.AbstractC11267qe;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/livescroll/ScreenStabilizer;", "", "<init>", "()V", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ScreenStabilizer {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f11465b = 0;

    /* JADX INFO: renamed from: a */
    public final LoggerBase f11466a;

    @Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/livescroll/ScreenStabilizer$Companion;", "", "<init>", "()V", "POLL_SCALE", "", "TAG", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    public ScreenStabilizer() {
        Logger.f13199a.getClass();
        this.f11466a = Logger.Companion.m6513b("ScreenStabilizer");
    }

    /* JADX INFO: renamed from: a */
    public final boolean m5857a(Context context, Function0 function0) throws InterruptedException {
        long j11;
        Object objM20541a;
        int i11;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j12 = 80;
        Thread.sleep(80L);
        int[] iArr = null;
        int i12 = 0;
        while (true) {
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            LoggerBase loggerBase = this.f11466a;
            if (jCurrentTimeMillis2 >= 1500) {
                loggerBase.mo6511c("screen stable wait timed out", new Object[0]);
                return false;
            }
            int i13 = 1;
            if (((Boolean) function0.invoke()).booleanValue()) {
                return true;
            }
            try {
                Display displayM6725j = CaptureUtils.m6725j(context);
                Rect rectM6336r = DeviceUtils.m6336r(context);
                j11 = j12;
                try {
                    objM20541a = CaptureUtils.m6718c(context, displayM6725j.getDisplayId(), rectM6336r, Math.round(rectM6336r.width() * 0.125f), Math.round(rectM6336r.height() * 0.125f), displayM6725j.getRotation(), 1);
                } catch (Throwable th2) {
                    th = th2;
                    objM20541a = AbstractC11267qe.m20541a(th);
                }
            } catch (Throwable th3) {
                th = th3;
                j11 = j12;
            }
            if (objM20541a instanceof C6864m) {
                objM20541a = null;
            }
            Bitmap bitmap = (Bitmap) objM20541a;
            if (bitmap == null) {
                Thread.sleep(j11);
            } else {
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                int[] iArr2 = new int[91];
                int i14 = 1;
                int i15 = 0;
                while (true) {
                    int i16 = i13;
                    while (true) {
                        i11 = i15 + 1;
                        iArr2[i15] = bitmap.getPixel((width * i16) / 8, (height * i14) / 14);
                        if (i16 == 7) {
                            break;
                        }
                        i16++;
                        i15 = i11;
                    }
                    if (i14 == 13) {
                        break;
                    }
                    i14++;
                    i15 = i11;
                    i13 = 1;
                }
                bitmap.recycle();
                if (iArr == null || iArr.length != 91) {
                    i12 = 0;
                } else {
                    int length = iArr.length;
                    int i17 = 0;
                    int i18 = 0;
                    while (true) {
                        if (i17 >= length) {
                            i12++;
                            if (i12 >= 2) {
                                loggerBase.mo6511c(AbstractC10177l0.m19438d(System.currentTimeMillis() - jCurrentTimeMillis, "screen stable after ", "ms"), new Object[0]);
                                return false;
                            }
                        } else if (iArr[i17] == iArr2[i17] || (i18 = i18 + 1) <= 3) {
                            i17++;
                        } else {
                            i12 = 0;
                        }
                    }
                }
                Thread.sleep(j11);
                iArr = iArr2;
            }
            j12 = j11;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m5858b(Context context, Function0 function0, Function0 function1) {
        new Thread(new RunnableC0139k(this, context, function0, function1, 3)).start();
    }
}
