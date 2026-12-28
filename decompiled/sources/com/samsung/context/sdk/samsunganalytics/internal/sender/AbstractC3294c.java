package com.samsung.context.sdk.samsunganalytics.internal.sender;

import android.content.Context;
import p143f9.C4678k;
import p589ym.C12814c;
import zm.C13145b;

/* JADX INFO: renamed from: com.samsung.context.sdk.samsunganalytics.internal.sender.c */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3294c {

    /* JADX INFO: renamed from: b */
    public static AbstractC3292a f18772b;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18773a = 1;

    /* JADX INFO: renamed from: b */
    public static AbstractC3292a m10009b(Context context, int i11, C4678k c4678k) {
        if (f18772b == null) {
            synchronized (AbstractC3294c.class) {
                try {
                    if (f18772b == null) {
                        if (i11 == 0) {
                            f18772b = new C12814c(context, c4678k);
                        } else if (i11 == 2 || i11 == 3) {
                            f18772b = new C13145b(context, c4678k);
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f18772b;
    }

    /* JADX INFO: renamed from: a */
    public abstract Object mo3813a();

    public String toString() {
        switch (this.f18773a) {
            case 1:
                return mo3813a().toString();
            default:
                return super.toString();
        }
    }
}
