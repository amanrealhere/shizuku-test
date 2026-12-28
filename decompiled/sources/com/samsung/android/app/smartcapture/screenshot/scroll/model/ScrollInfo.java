package com.samsung.android.app.smartcapture.screenshot.scroll.model;

import android.graphics.Rect;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import mu.C7339v;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenshot/scroll/model/ScrollInfo;", "", "<init>", "()V", "Companion", "screenshot_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ScrollInfo {

    /* JADX INFO: renamed from: a */
    public final LoggerBase f15067a;

    /* JADX INFO: renamed from: b */
    public String f15068b;

    /* JADX INFO: renamed from: c */
    public String f15069c;

    /* JADX INFO: renamed from: d */
    public Rect f15070d;

    /* JADX INFO: renamed from: e */
    public Rect f15071e;

    /* JADX INFO: renamed from: f */
    public float f15072f;

    /* JADX INFO: renamed from: g */
    public float f15073g;

    /* JADX INFO: renamed from: h */
    public boolean f15074h;

    /* JADX INFO: renamed from: i */
    public boolean f15075i;

    /* JADX INFO: renamed from: j */
    public final ArrayList f15076j;

    /* JADX INFO: renamed from: k */
    public final ArrayList f15077k;

    /* JADX INFO: renamed from: l */
    public final ArrayList f15078l;

    /* JADX INFO: renamed from: m */
    public final ArrayList f15079m;

    @Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenshot/scroll/model/ScrollInfo$Companion;", "", "<init>", "()V", "DEFAULT_IMAGE_MATCH_TOLERANCE", "", "TAG", "", "screenshot_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    public ScrollInfo() {
        Logger.f13199a.getClass();
        this.f15067a = Logger.Companion.m6513b("ScrollInfo");
        this.f15073g = 2.0f;
        this.f15076j = new ArrayList();
        this.f15077k = new ArrayList();
        this.f15078l = new ArrayList();
        this.f15079m = new ArrayList();
    }

    /* JADX INFO: renamed from: a */
    public final List m7432a(Rect rect) {
        if (rect == null) {
            return C7339v.f30921a;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f15078l.iterator();
        while (it.hasNext()) {
            Rect rectM7431b = ((RemoteAppViewInfo) it.next()).m7431b(this.f15070d);
            if (rectM7431b != null) {
                arrayList.add(rectM7431b);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (Rect.intersects(rect, (Rect) obj)) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }
}
