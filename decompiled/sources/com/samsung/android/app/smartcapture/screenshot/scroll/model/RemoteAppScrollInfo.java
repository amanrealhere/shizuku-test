package com.samsung.android.app.smartcapture.screenshot.scroll.model;

import android.graphics.Rect;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import p474u9.AbstractC10177l0;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenshot/scroll/model/RemoteAppScrollInfo;", "", "screenshot_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class RemoteAppScrollInfo {

    /* JADX INFO: renamed from: a */
    public Rect f15052a;

    /* JADX INFO: renamed from: b */
    public int f15053b;

    /* JADX INFO: renamed from: c */
    public String f15054c;

    /* JADX INFO: renamed from: d */
    public String f15055d;

    /* JADX INFO: renamed from: e */
    public Rect f15056e;

    /* JADX INFO: renamed from: f */
    public float f15057f;

    /* JADX INFO: renamed from: g */
    public ArrayList f15058g;

    /* JADX INFO: renamed from: h */
    public ArrayList f15059h;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RemoteAppScrollInfo)) {
            return false;
        }
        RemoteAppScrollInfo remoteAppScrollInfo = (RemoteAppScrollInfo) obj;
        return AbstractC6405j.m14274b(this.f15052a, remoteAppScrollInfo.f15052a) && this.f15053b == remoteAppScrollInfo.f15053b && AbstractC6405j.m14274b(this.f15054c, remoteAppScrollInfo.f15054c) && AbstractC6405j.m14274b(this.f15055d, remoteAppScrollInfo.f15055d) && AbstractC6405j.m14274b(this.f15056e, remoteAppScrollInfo.f15056e) && Float.compare(this.f15057f, remoteAppScrollInfo.f15057f) == 0 && AbstractC6405j.m14274b(this.f15058g, remoteAppScrollInfo.f15058g) && AbstractC6405j.m14274b(this.f15059h, remoteAppScrollInfo.f15059h);
    }

    public final int hashCode() {
        Rect rect = this.f15052a;
        int iM8485b = AbstractC2834b.m8485b(this.f15053b, (rect == null ? 0 : rect.hashCode()) * 31, 31);
        String str = this.f15054c;
        int iHashCode = (iM8485b + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f15055d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Rect rect2 = this.f15056e;
        return this.f15059h.hashCode() + ((this.f15058g.hashCode() + AbstractC0073a.m149a(this.f15057f, (iHashCode2 + (rect2 != null ? rect2.hashCode() : 0)) * 31, 31)) * 31);
    }

    public final String toString() {
        String str = this.f15054c;
        String str2 = this.f15055d;
        int size = this.f15058g.size();
        int size2 = this.f15059h.size();
        Rect rect = this.f15052a;
        int i11 = this.f15053b;
        StringBuilder sbM17555p = AbstractC8471a.m17555p(" Pkg=", str, " / Activity=", str2, " / S_Cnt=");
        AbstractC6317a.m14178v(sbM17555p, size, " / US_Cnt=", size2, " / WinRect=");
        sbM17555p.append(rect);
        sbM17555p.append(" / Layer=");
        sbM17555p.append(i11);
        String string = sbM17555p.toString();
        StringBuilder sb2 = new StringBuilder();
        Iterator it = this.f15058g.iterator();
        AbstractC6405j.m14277e(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            AbstractC6405j.m14277e(next, "next(...)");
            RemoteAppViewInfo remoteAppViewInfo = (RemoteAppViewInfo) next;
            sb2.append("\nCandidate View ");
            sb2.append(remoteAppViewInfo.m7430a());
            sb2.append(" ");
            sb2.append(remoteAppViewInfo.f15061b);
            sb2.append("\n");
            Iterator it2 = remoteAppViewInfo.f15062c.iterator();
            AbstractC6405j.m14277e(it2, "iterator(...)");
            while (it2.hasNext()) {
                AbstractC10177l0.m19458x(sb2, "  + ", (String) it2.next(), "\n");
            }
        }
        return string + ((Object) sb2);
    }
}
