package com.samsung.context.sdk.samsunganalytics.internal.sender;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import java.util.List;
import java.util.Map;
import p016an.C0275a;
import p088d9.C3977g;
import p124en.EnumC4277d;
import p143f9.C4678k;
import p474u9.AbstractC10237q7;

/* JADX INFO: renamed from: com.samsung.context.sdk.samsunganalytics.internal.sender.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3292a {

    /* JADX INFO: renamed from: a */
    public final Object f18768a;

    /* JADX INFO: renamed from: b */
    public final Object f18769b;

    /* JADX INFO: renamed from: c */
    public final Object f18770c;

    /* JADX INFO: renamed from: d */
    public final Object f18771d;

    public AbstractC3292a(String str, Rect rect, List list, String str2) {
        this.f18768a = str;
        this.f18769b = new Rect(rect);
        Point[] pointArr = new Point[list.size()];
        for (int i11 = 0; i11 < list.size(); i11++) {
            pointArr[i11] = new Point((Point) list.get(i11));
        }
        this.f18770c = pointArr;
        this.f18771d = str2;
    }

    /* JADX INFO: renamed from: a */
    public static EnumC3293b m10003a(Map map) {
        return "dl".equals((String) map.get("t")) ? EnumC3293b.DEVICE : EnumC3293b.UIX;
    }

    /* JADX INFO: renamed from: b */
    public void m10004b(Map map) {
        ((C0275a) this.f18770c).m589m(new C3295d((String) map.get("t"), Long.parseLong((String) map.get("ts")), AbstractC10237q7.m19503f(mo10006d(map), EnumC4277d.ONE_DEPTH), m10003a(map)));
    }

    /* JADX INFO: renamed from: c */
    public abstract int mo10005c(Map map);

    /* JADX INFO: renamed from: d */
    public abstract Map mo10006d(Map map);

    /* JADX INFO: renamed from: e */
    public String m10007e() {
        String str = (String) this.f18768a;
        return str == null ? "" : str;
    }

    public AbstractC3292a(Context context, C4678k c4678k) {
        this.f18768a = context.getApplicationContext();
        this.f18769b = c4678k;
        this.f18771d = C3977g.m11415i();
        this.f18770c = C0275a.m580k(context, c4678k);
    }
}
