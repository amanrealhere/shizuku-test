package com.samsung.android.app.smartcapture.aiassist.controller.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import com.samsung.android.app.smartcapture.baseutil.kotlin.CoroutineSwitcher;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.sdk.bixby2.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p008a7.C0153r;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/util/BixbyUtils;", "", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class BixbyUtils {

    /* JADX INFO: renamed from: a */
    public static final BixbyUtils f11899a = new BixbyUtils();

    /* JADX INFO: renamed from: b */
    public static final LoggerBase f11900b;

    /* JADX INFO: renamed from: c */
    public static final String f11901c;

    static {
        Logger.f13199a.getClass();
        f11900b = Logger.Companion.m6513b("BixbyUtils");
        f11901c = Constants.BIXBY_AGENT_PKG_NAME;
    }

    private BixbyUtils() {
    }

    /* JADX INFO: renamed from: a */
    public static void m5949a(Context context, Bitmap bitmap, C0153r c0153r) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        CoroutineSwitcher.Chain.m6489e(CoroutineSwitcher.m6487a(CoroutineSwitcher.f13150a).m6490b(new BixbyUtils$launchBixbyWithParams$1(context, bitmap, null)).m6492d(new BixbyUtils$launchBixbyWithParams$2(context, Uri.parse("content://com.samsung.android.bixby.agent.launchbixbyprovider"), c0153r, null)), null, null, 15);
    }
}
