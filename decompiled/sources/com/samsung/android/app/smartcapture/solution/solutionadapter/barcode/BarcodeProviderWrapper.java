package com.samsung.android.app.smartcapture.solution.solutionadapter.barcode;

import android.content.Context;
import android.graphics.Bitmap;
import com.samsung.android.app.sdk.deepsky.barcode.BarcodeScanner;
import com.samsung.android.app.smartcapture.solution.solutionadapter.DeepskyEngineLock;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p008a7.C0130f0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/barcode/BarcodeProviderWrapper;", "", "<init>", "()V", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class BarcodeProviderWrapper {

    /* JADX INFO: renamed from: a */
    public static final BarcodeProviderWrapper f16970a = new BarcodeProviderWrapper();

    /* JADX INFO: renamed from: b */
    public static BarcodeScanner f16971b;

    private BarcodeProviderWrapper() {
    }

    /* JADX INFO: renamed from: a */
    public static List m8048a(Context context, Bitmap bitmap, Integer num) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(bitmap, "bitmap");
        DeepskyEngineLock deepskyEngineLock = DeepskyEngineLock.f16967a;
        DeepskyEngineLock.Engine engine = DeepskyEngineLock.Engine.BARCODE;
        C0130f0 c0130f0 = new C0130f0(context, num, bitmap, 9);
        deepskyEngineLock.getClass();
        return (List) DeepskyEngineLock.m8044a(engine, "BarcodeProviderWrapper", c0130f0);
    }
}
