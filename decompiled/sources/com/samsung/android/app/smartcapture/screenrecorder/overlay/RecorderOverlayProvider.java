package com.samsung.android.app.smartcapture.screenrecorder.overlay;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.view.SurfaceControl;
import android.view.View;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.baseutil.view.ExcludingScreenCapture;
import java.lang.reflect.Method;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenrecorder/overlay/RecorderOverlayProvider;", "Landroid/content/ContentProvider;", "<init>", "()V", "Companion", "screenrecorder_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class RecorderOverlayProvider extends ContentProvider {

    /* JADX INFO: renamed from: a */
    public final LoggerBase f13999a;

    @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenrecorder/overlay/RecorderOverlayProvider$Companion;", "", "<init>", "()V", "METHOD_GET_OVERLAY_LAYERS", "", "KEY_OVERLAY_LAYERS", "screenrecorder_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    public RecorderOverlayProvider() {
        Logger.f13199a.getClass();
        this.f13999a = Logger.Companion.m6513b("RecorderOverlayProvider");
    }

    @Override // android.content.ContentProvider
    public final Bundle call(String method, String str, Bundle bundle) {
        SurfaceControl[] surfaceControlArr;
        SurfaceControl surfaceControlM6733c;
        AbstractC6405j.m14278f(method, "method");
        if (!method.equals("getOverlayLayers")) {
            return null;
        }
        Bundle bundle2 = new Bundle();
        try {
            Class<?> cls = Class.forName("android.view.WindowManagerGlobal");
            Object objInvoke = cls.getMethod("getInstance", null).invoke(null, null);
            Object objInvoke2 = cls.getMethod("getViewRootNames", null).invoke(objInvoke, null);
            AbstractC6405j.m14276d(objInvoke2, "null cannot be cast to non-null type kotlin.Array<*>");
            Method method2 = cls.getMethod("getRootView", String.class);
            ArrayList arrayList = new ArrayList();
            for (Object obj : (Object[]) objInvoke2) {
                Object objInvoke3 = method2.invoke(objInvoke, obj);
                View view = objInvoke3 instanceof View ? (View) objInvoke3 : null;
                if (view != null) {
                    ExcludingScreenCapture.f13454a.getClass();
                    surfaceControlM6733c = ExcludingScreenCapture.m6733c(view);
                } else {
                    surfaceControlM6733c = null;
                }
                if (surfaceControlM6733c != null) {
                    arrayList.add(surfaceControlM6733c);
                }
            }
            surfaceControlArr = (SurfaceControl[]) arrayList.toArray(new SurfaceControl[0]);
        } catch (Exception e2) {
            this.f13999a.mo6510b(AbstractC10177l0.m19440f(e2, "could not list this process's windows : "), new Object[0]);
            surfaceControlArr = new SurfaceControl[0];
        }
        bundle2.putParcelableArray("overlayLayers", surfaceControlArr);
        return bundle2;
    }

    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        AbstractC6405j.m14278f(uri, "uri");
        return 0;
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        AbstractC6405j.m14278f(uri, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        AbstractC6405j.m14278f(uri, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        AbstractC6405j.m14278f(uri, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        AbstractC6405j.m14278f(uri, "uri");
        return 0;
    }
}
