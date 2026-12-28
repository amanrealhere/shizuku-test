package androidx.recyclerview.widget;

import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: androidx.recyclerview.widget.m */
/* JADX INFO: loaded from: classes.dex */
public final class C0606m {

    /* JADX INFO: renamed from: a */
    public RecyclerView.ViewHolder f3012a;

    /* JADX INFO: renamed from: b */
    public RecyclerView.ViewHolder f3013b;

    /* JADX INFO: renamed from: c */
    public int f3014c;

    /* JADX INFO: renamed from: d */
    public int f3015d;

    /* JADX INFO: renamed from: e */
    public int f3016e;

    /* JADX INFO: renamed from: f */
    public int f3017f;

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ChangeInfo{oldHolder=");
        sb2.append(this.f3012a);
        sb2.append(", newHolder=");
        sb2.append(this.f3013b);
        sb2.append(", fromX=");
        sb2.append(this.f3014c);
        sb2.append(", fromY=");
        sb2.append(this.f3015d);
        sb2.append(", toX=");
        sb2.append(this.f3016e);
        sb2.append(", toY=");
        return AbstractC0073a.m166r(sb2, this.f3017f, '}');
    }
}
