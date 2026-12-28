package tn;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;
import p321nd.C7539a;

/* JADX INFO: renamed from: tn.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C9811b {

    /* JADX INFO: renamed from: a */
    public String f40255a;

    /* JADX INFO: renamed from: b */
    public final int f40256b;

    /* JADX INFO: renamed from: c */
    public final boolean f40257c;

    /* JADX INFO: renamed from: d */
    public final String f40258d;

    /* JADX INFO: renamed from: e */
    public final boolean f40259e;

    /* JADX INFO: renamed from: f */
    public final boolean f40260f;

    /* JADX INFO: renamed from: g */
    public final ArrayList f40261g;

    /* JADX INFO: renamed from: h */
    public final ArrayList f40262h;

    /* JADX INFO: renamed from: i */
    public final String f40263i;

    /* JADX INFO: renamed from: j */
    public final String f40264j;

    /* JADX INFO: renamed from: k */
    public final C7539a f40265k;

    public C9811b(C9810a c9810a) {
        ArrayList arrayList = new ArrayList();
        this.f40261g = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f40262h = arrayList2;
        this.f40255a = c9810a.f40246a;
        this.f40256b = c9810a.f40248c;
        this.f40257c = c9810a.f40247b;
        this.f40263i = c9810a.f40249d;
        this.f40264j = c9810a.f40250e;
        this.f40265k = c9810a.f40251f;
        HashMap map = c9810a.f40254i;
        Set<String> setKeySet = map.keySet();
        arrayList.clear();
        arrayList2.clear();
        for (String str : setKeySet) {
            this.f40261g.add(str);
            this.f40262h.add((String) map.get(str));
        }
        this.f40258d = c9810a.f40252g;
        this.f40260f = true;
        this.f40259e = c9810a.f40253h;
        map.clear();
    }
}
