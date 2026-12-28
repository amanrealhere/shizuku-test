package com.samsung.android.vexfwk.sdk.common.runtime;

import af.C0244b;
import android.util.Log;
import com.samsung.android.vexfwk.metadata.VexFwkMetadataKey;
import com.samsung.android.vexfwk.metadata.VexFwkMetadataNative;
import com.samsung.android.vexfwk.session.VexFwkUsecase;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.AbstractC6405j;
import p522w9.AbstractC11248pe;
import p522w9.AbstractC11267qe;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0083 J\t\u0010\f\u001a\u00020\u000bH\u0083 J\u0010\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R!\u0010\u0010\u001a\u00020\u000b8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u0012\u0004\b\u0011\u0010\u0003\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkProvider;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "fetchPropertiesNative", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataNative;", "usecaseId", "", "getNdkVersionNative", "fetchProperties", "usecase", "Lcom/samsung/android/vexfwk/session/VexFwkUsecase;", "ndkVersion", "getNdkVersion$annotations", "getNdkVersion", "()I", "ndkVersion$delegate", "Lkotlin/Lazy;", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkProvider {
    public static final VexFwkProvider INSTANCE = new VexFwkProvider();
    private static final String TAG = "VexFwkProvider";

    /* JADX INFO: renamed from: ndkVersion$delegate, reason: from kotlin metadata */
    private static final Lazy ndkVersion = AbstractC11248pe.m20529b(new C0244b(13));

    private VexFwkProvider() {
    }

    public static final VexFwkMetadataNative fetchProperties(VexFwkUsecase usecase) {
        Object objM20541a;
        AbstractC6405j.m14278f(usecase, "usecase");
        try {
            objM20541a = fetchPropertiesNative(usecase.getId());
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        Object obj = objM20541a;
        if (thM14262a != null) {
            VexFwkMetadataNative vexFwkMetadataNative = new VexFwkMetadataNative();
            vexFwkMetadataNative.set(VexFwkMetadataKey.PROPERTY_IS_AVAILABLE.INSTANCE, Boolean.FALSE);
            obj = vexFwkMetadataNative;
        }
        return (VexFwkMetadataNative) obj;
    }

    private static final native VexFwkMetadataNative fetchPropertiesNative(int usecaseId);

    public static final int getNdkVersion() {
        return ((Number) ndkVersion.getValue()).intValue();
    }

    public static /* synthetic */ void getNdkVersion$annotations() {
    }

    private static final native int getNdkVersionNative();

    /* JADX INFO: Access modifiers changed from: private */
    public static final int ndkVersion_delegate$lambda$6() {
        Object objM20541a;
        try {
            int ndkVersionNative = getNdkVersionNative();
            Log.i(TAG, "NDK version is " + ndkVersionNative);
            objM20541a = Integer.valueOf(ndkVersionNative);
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a != null) {
            Log.w(TAG, "Failed to get NDK version. Returning 0.", thM14262a);
            objM20541a = 0;
        }
        return ((Number) objM20541a).intValue();
    }
}
