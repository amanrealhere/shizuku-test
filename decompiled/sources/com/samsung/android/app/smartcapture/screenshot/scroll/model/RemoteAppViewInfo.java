package com.samsung.android.app.smartcapture.screenshot.scroll.model;

import android.graphics.Rect;
import com.samsung.android.sdk.scs.base.utils.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenshot/scroll/model/RemoteAppViewInfo;", "", "<init>", "()V", "Companion", "screenshot_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class RemoteAppViewInfo {

    /* JADX INFO: renamed from: a */
    public int f15060a;

    /* JADX INFO: renamed from: b */
    public Rect f15061b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f15062c = new ArrayList();

    /* JADX INFO: renamed from: d */
    public ArrayList f15063d = new ArrayList();

    /* JADX INFO: renamed from: e */
    public boolean f15064e;

    /* JADX INFO: renamed from: f */
    public float f15065f;

    /* JADX INFO: renamed from: g */
    public Rect f15066g;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenshot/scroll/model/RemoteAppViewInfo$Companion;", "", "<init>", "()V", "TAG", "", "screenshot_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    /* JADX INFO: renamed from: a */
    public final String m7430a() {
        String hexString = Integer.toHexString(this.f15060a);
        AbstractC6405j.m14277e(hexString, "toHexString(...)");
        Locale locale = Locale.getDefault();
        AbstractC6405j.m14277e(locale, "getDefault(...)");
        String upperCase = hexString.toUpperCase(locale);
        AbstractC6405j.m14277e(upperCase, "toUpperCase(...)");
        return Log.TAG_SEPARATOR.concat(upperCase);
    }

    /* JADX INFO: renamed from: b */
    public final Rect m7431b(Rect rect) {
        if (rect == null) {
            return null;
        }
        Rect rect2 = new Rect(this.f15061b);
        if (rect2.intersect(rect)) {
            return rect2;
        }
        return null;
    }

    public final String toString() {
        String str = (String) AbstractC7332o.m15722J(this.f15062c);
        if (str == null) {
            str = "-";
        }
        String strM7430a = m7430a();
        Rect rect = this.f15061b;
        int size = this.f15063d.size();
        StringBuilder sbM17555p = AbstractC8471a.m17555p("View = ", strM7430a, " / ", str, " / Rect=");
        sbM17555p.append(rect);
        sbM17555p.append(" / ChildCnt = ");
        sbM17555p.append(size);
        String string = sbM17555p.toString();
        StringBuilder sb2 = new StringBuilder();
        Iterator it = this.f15063d.iterator();
        AbstractC6405j.m14277e(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            AbstractC6405j.m14277e(next, "next(...)");
            RemoteAppViewInfo remoteAppViewInfo = (RemoteAppViewInfo) next;
            sb2.append("\nChildView " + remoteAppViewInfo.m7430a() + " " + remoteAppViewInfo.f15061b + "\n");
            Iterator it2 = remoteAppViewInfo.f15062c.iterator();
            AbstractC6405j.m14277e(it2, "iterator(...)");
            while (it2.hasNext()) {
                sb2.append("  + " + ((String) it2.next()) + "\n");
            }
        }
        return string + ((Object) sb2);
    }
}
