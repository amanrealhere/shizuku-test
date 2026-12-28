package com.samsung.android.aidrawing.common;

import android.content.ContentResolver;
import android.net.Uri;
import android.os.Bundle;
import android.os.SemSystemProperties;
import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.common.AILogRequester;
import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Consumer;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7313b0;
import mu.AbstractC7333p;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/AILogRequester;", "", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class AILogRequester {

    /* JADX INFO: renamed from: a */
    public static final AILogRequester f8452a = new AILogRequester();

    /* JADX INFO: renamed from: b */
    public static final LoggerBase f8453b;

    /* JADX INFO: renamed from: c */
    public static final HashMap f8454c;

    /* JADX INFO: renamed from: d */
    public static final ExecutorService f8455d;

    /* JADX INFO: renamed from: e */
    public static long f8456e;

    static {
        Logger.f8663a.getClass();
        f8453b = Logger.Companion.m4849a("AILogRequester");
        Uri uri = Uri.parse("content://issuetracker_provider/ai");
        Uri uri2 = Uri.parse("content://com.sec.salab.voyager.provider/ai");
        f8454c = AbstractC7313b0.m15638e(new Pair("0", Collections.EMPTY_LIST), new Pair("1", Collections.singletonList(uri)), new Pair("2", Collections.singletonList(uri2)), new Pair("3", AbstractC7333p.m15780j(uri, uri2)));
        f8455d = Executors.newSingleThreadExecutor();
    }

    private AILogRequester() {
    }

    /* JADX INFO: renamed from: a */
    public static Bundle m4799a(String str, String str2, int i11, long j11, long j12) {
        Bundle bundle = new Bundle();
        bundle.putString("callerPackage", str);
        bundle.putString("serviceType", "SketchGuidedEditing");
        bundle.putString(TextConst.KEY_PARAM_REQUEST_TYPE, "CLOUD");
        bundle.putInt("state", i11);
        if (i11 == -1 && str2 != null) {
            bundle.putString("errorMsg", str2);
        }
        bundle.putLong("startTime", j11);
        if (j12 > 0) {
            bundle.putLong("endTime", j12);
        }
        return bundle;
    }

    /* JADX INFO: renamed from: b */
    public static void m4800b(final int i11, final long j11, final long j12, final DrawingActivity drawingActivity, final String str, final String str2) {
        String str3 = SemSystemProperties.get("debug.ai.monitor", "0");
        AbstractC6405j.m14277e(str3, "get(...)");
        if (str3.equals("0")) {
            f8453b.m4850a("context is null or any monitor is not enabled", new Object[0]);
        } else {
            ExecutorService executorService = f8455d;
            if (executorService != null) {
                executorService.execute(new Runnable() { // from class: le.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        List list = (List) AILogRequester.f8454c.get("2");
                        if (list == null) {
                            return;
                        }
                        long j13 = j11;
                        if (j13 != 0) {
                            AILogRequester.f8456e = j13;
                        }
                        final DrawingActivity drawingActivity2 = drawingActivity;
                        final String str4 = str;
                        final int i12 = i11;
                        final String str5 = str2;
                        final long j14 = j12;
                        list.forEach(new Consumer() { // from class: le.b
                            @Override // java.util.function.Consumer
                            public final void accept(Object obj) throws IOException {
                                DrawingActivity drawingActivity3 = drawingActivity2;
                                String str6 = str4;
                                int i13 = i12;
                                String str7 = str5;
                                long j15 = j14;
                                Uri uri = (Uri) obj;
                                AILogRequester aILogRequester = AILogRequester.f8452a;
                                if (uri != null) {
                                    try {
                                        ContentResolver contentResolver = drawingActivity3.getContentResolver();
                                        AILogRequester aILogRequester2 = AILogRequester.f8452a;
                                        long j16 = AILogRequester.f8456e;
                                        aILogRequester2.getClass();
                                        contentResolver.call(uri, "aiCheckLog", "", AILogRequester.m4799a(str6, str7, i13, j16, j15));
                                    } catch (Exception e2) {
                                        AILogRequester.f8453b.m4852c("Fail to call content provider", e2);
                                    }
                                }
                            }
                        });
                    }
                });
            }
        }
    }
}
