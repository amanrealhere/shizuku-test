package com.samsung.android.app.smartcapture.screenshot.scroll;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.IBinder;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.screenshot.scroll.model.RemoteAppScrollInfo;
import com.samsung.android.app.smartcapture.screenshot.scroll.model.RemoteAppViewInfo;
import com.samsung.android.content.smartclip.SemRemoteAppDataExtractionManager;
import com.samsung.android.scloud.lib.platform.api.ScpmApiContract;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenshot/scroll/ScrollInfoExtractor;", "", "Companion", "screenshot_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ScrollInfoExtractor {

    /* JADX INFO: renamed from: a */
    public final LoggerBase f14996a;

    /* JADX INFO: renamed from: b */
    public final Context f14997b;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenshot/scroll/ScrollInfoExtractor$Companion;", "", "<init>", "()V", "TAG", "", "screenshot_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    public ScrollInfoExtractor(Context context) {
        AbstractC6405j.m14278f(context, "context");
        Logger.f13199a.getClass();
        this.f14996a = Logger.Companion.m6513b("ScrollInfoExtractor");
        Context applicationContext = context.getApplicationContext();
        AbstractC6405j.m14277e(applicationContext, "getApplicationContext(...)");
        this.f14997b = applicationContext;
    }

    /* JADX INFO: renamed from: a */
    public static ArrayList m7409a(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            Object obj = arrayList.get(i11);
            AbstractC6405j.m14277e(obj, "get(...)");
            RemoteAppViewInfo remoteAppViewInfoM7410b = m7410b((Bundle) obj);
            if (remoteAppViewInfoM7410b != null) {
                arrayList2.add(remoteAppViewInfoM7410b);
            }
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: b */
    public static RemoteAppViewInfo m7410b(Bundle bundle) {
        ArrayList parcelableArrayList;
        if (bundle.isEmpty()) {
            return null;
        }
        if (bundle.containsKey("targetView")) {
            Bundle bundle2 = (Bundle) bundle.getParcelable("targetView");
            RemoteAppViewInfo remoteAppViewInfoM7410b = bundle2 != null ? m7410b(bundle2) : null;
            if (remoteAppViewInfoM7410b != null && (parcelableArrayList = bundle.getParcelableArrayList("childViews")) != null) {
                remoteAppViewInfoM7410b.f15063d = m7409a(parcelableArrayList);
            }
            return remoteAppViewInfoM7410b;
        }
        RemoteAppViewInfo remoteAppViewInfo = new RemoteAppViewInfo();
        remoteAppViewInfo.f15061b = (Rect) bundle.getParcelable("screenRect");
        remoteAppViewInfo.f15060a = bundle.getInt("hashCode");
        ArrayList<String> stringArrayList = bundle.getStringArrayList("hierarchy");
        if (stringArrayList != null) {
            remoteAppViewInfo.f15062c.addAll(stringArrayList);
        }
        remoteAppViewInfo.f15064e = bundle.getBoolean("scrollYSupported", false);
        remoteAppViewInfo.f15065f = bundle.getFloat("scrollY", 0.0f);
        remoteAppViewInfo.f15066g = (Rect) bundle.getParcelable("browserVisibleRect");
        ArrayList parcelableArrayList2 = bundle.getParcelableArrayList("childViews");
        if (parcelableArrayList2 != null) {
            remoteAppViewInfo.f15063d = m7409a(parcelableArrayList2);
        }
        return remoteAppViewInfo;
    }

    /* JADX INFO: renamed from: c */
    public final RemoteAppScrollInfo m7411c(IBinder iBinder, Rect rect) {
        LoggerBase loggerBase = this.f14996a;
        loggerBase.m6514d("extractScrollInfoFromRemoteApp", new Object[0]);
        Bundle scrollableAreaInfo = new SemRemoteAppDataExtractionManager(this.f14997b).getScrollableAreaInfo(rect, iBinder);
        if (scrollableAreaInfo == null) {
            loggerBase.mo6510b("extractScrollInfoFromRemoteApp : Result bundle is null!!", new Object[0]);
            return null;
        }
        if (scrollableAreaInfo.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        RemoteAppScrollInfo remoteAppScrollInfo = new RemoteAppScrollInfo();
        remoteAppScrollInfo.f15052a = null;
        remoteAppScrollInfo.f15053b = 0;
        remoteAppScrollInfo.f15054c = null;
        remoteAppScrollInfo.f15055d = null;
        remoteAppScrollInfo.f15056e = null;
        remoteAppScrollInfo.f15057f = 0.0f;
        remoteAppScrollInfo.f15058g = arrayList;
        remoteAppScrollInfo.f15059h = arrayList2;
        remoteAppScrollInfo.f15052a = (Rect) scrollableAreaInfo.getParcelable("windowRect");
        remoteAppScrollInfo.f15053b = scrollableAreaInfo.getInt("windowLayer", -1);
        remoteAppScrollInfo.f15055d = scrollableAreaInfo.getString("activityName");
        remoteAppScrollInfo.f15054c = scrollableAreaInfo.getString(ScpmApiContract.Key.PACKAGE_NAME);
        remoteAppScrollInfo.f15056e = (Rect) scrollableAreaInfo.getParcelable("visibleDisplayFrame");
        remoteAppScrollInfo.f15057f = scrollableAreaInfo.getFloat("dssScale", 1.0f);
        ArrayList parcelableArrayList = scrollableAreaInfo.getParcelableArrayList("scrollableViews");
        ArrayList parcelableArrayList2 = scrollableAreaInfo.getParcelableArrayList("unscrollableViews");
        if (parcelableArrayList != null) {
            remoteAppScrollInfo.f15058g = m7409a(parcelableArrayList);
        }
        if (parcelableArrayList2 != null) {
            remoteAppScrollInfo.f15059h = m7409a(parcelableArrayList2);
        }
        return remoteAppScrollInfo;
    }

    /* JADX INFO: renamed from: d */
    public final RemoteAppViewInfo m7412d(int i11, IBinder iBinder) {
        String hexString = Integer.toHexString(i11);
        AbstractC6405j.m14277e(hexString, "toHexString(...)");
        Locale locale = Locale.getDefault();
        AbstractC6405j.m14277e(locale, "getDefault(...)");
        String upperCase = hexString.toUpperCase(locale);
        AbstractC6405j.m14277e(upperCase, "toUpperCase(...)");
        this.f14996a.m6514d("extractViewInfoFromRemoteApp : @".concat(upperCase), new Object[0]);
        Context context = this.f14997b;
        Bundle scrollableViewInfo = new SemRemoteAppDataExtractionManager(context).getScrollableViewInfo(DeviceUtils.m6348x(context), i11, iBinder);
        if (scrollableViewInfo != null) {
            return m7410b(scrollableViewInfo);
        }
        return null;
    }
}
