package com.samsung.android.aidrawing.imagen.logger;

import android.content.Context;
import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p203hy.AbstractC5528m;
import p252jy.C6237f;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/imagen/logger/ServerLogger;", "", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ServerLogger {

    /* JADX INFO: renamed from: a */
    public final Context f9291a;

    /* JADX INFO: renamed from: b */
    public final LoggerBase f9292b;

    /* JADX INFO: renamed from: c */
    public long f9293c;

    /* JADX INFO: renamed from: d */
    public String f9294d;

    public ServerLogger(DrawingActivity context) {
        AbstractC6405j.m14278f(context, "context");
        this.f9291a = context;
        Logger.f8663a.getClass();
        this.f9292b = Logger.Companion.m4849a("ServerLogger");
        this.f9294d = "";
    }

    /* JADX INFO: renamed from: a */
    public final void m4966a() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f9293c;
        StringBuilder sbM19445k = AbstractC10177l0.m19445k("Delay from ", this.f9294d, " is ", jCurrentTimeMillis);
        sbM19445k.append(" ms");
        this.f9292b.m4853d(sbM19445k.toString(), new Object[0]);
        C6237f c6237f = AbstractC0899k0.f3948a;
        AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(AbstractC5528m.f25392a), null, null, new ServerLogger$printEndLog$1(this, jCurrentTimeMillis, null), 3);
    }
}
