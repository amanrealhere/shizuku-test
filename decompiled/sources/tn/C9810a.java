package tn;

import com.samsung.android.app.C2115b;
import java.util.HashMap;
import java.util.Map;
import p321nd.C7539a;
import p522w9.AbstractC11099hg;

/* JADX INFO: renamed from: tn.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C9810a {

    /* JADX INFO: renamed from: a */
    public final String f40246a;

    /* JADX INFO: renamed from: b */
    public final boolean f40247b;

    /* JADX INFO: renamed from: c */
    public final int f40248c;

    /* JADX INFO: renamed from: d */
    public String f40249d;

    /* JADX INFO: renamed from: e */
    public String f40250e;

    /* JADX INFO: renamed from: g */
    public String f40252g;

    /* JADX INFO: renamed from: i */
    public final HashMap f40254i;

    /* JADX INFO: renamed from: f */
    public C7539a f40251f = null;

    /* JADX INFO: renamed from: h */
    public final boolean f40253h = false;

    public C9810a(Map map, String str, int i11, boolean z9) {
        HashMap map2 = new HashMap();
        this.f40254i = map2;
        this.f40246a = str;
        this.f40248c = i11;
        this.f40247b = z9;
        map2.putAll(map);
        AbstractC11099hg.m20405b(new C2115b(16, this, str), false);
    }

    /* JADX INFO: renamed from: a */
    public final void m19048a(String str) {
        this.f40254i.put("Content-Type", "application/json;charset=UTF-8");
        this.f40249d = "application/json;charset=UTF-8";
        this.f40250e = str;
        this.f40251f = new C7539a(20);
    }
}
