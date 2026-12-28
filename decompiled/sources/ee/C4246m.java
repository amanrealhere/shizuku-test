package ee;

import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: renamed from: ee.m */
/* JADX INFO: loaded from: classes.dex */
public final class C4246m extends AbstractC4251r {

    /* JADX INFO: renamed from: b */
    public final String f21448b;

    /* JADX INFO: renamed from: c */
    public final String f21449c;

    /* JADX INFO: renamed from: d */
    public final String f21450d;

    /* JADX INFO: renamed from: e */
    public final String f21451e;

    /* JADX INFO: renamed from: f */
    public final String f21452f;

    /* JADX INFO: renamed from: g */
    public final String f21453g;

    /* JADX INFO: renamed from: h */
    public final String f21454h;

    /* JADX INFO: renamed from: i */
    public final String f21455i;

    /* JADX INFO: renamed from: j */
    public final String f21456j;

    /* JADX INFO: renamed from: k */
    public final String f21457k;

    /* JADX INFO: renamed from: l */
    public final String f21458l;

    /* JADX INFO: renamed from: m */
    public final String f21459m;

    /* JADX INFO: renamed from: n */
    public final String f21460n;

    /* JADX INFO: renamed from: o */
    public final HashMap f21461o;

    public C4246m(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, HashMap map) {
        super(EnumC4252s.PRODUCT);
        this.f21448b = str;
        this.f21449c = str2;
        this.f21450d = str3;
        this.f21451e = str4;
        this.f21452f = str5;
        this.f21453g = str6;
        this.f21454h = str7;
        this.f21455i = str8;
        this.f21456j = str9;
        this.f21457k = str10;
        this.f21458l = str11;
        this.f21459m = str12;
        this.f21460n = str13;
        this.f21461o = map;
    }

    @Override // ee.AbstractC4251r
    /* JADX INFO: renamed from: a */
    public final String mo11723a() {
        return String.valueOf(this.f21448b);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C4246m)) {
            return false;
        }
        C4246m c4246m = (C4246m) obj;
        return Objects.equals(this.f21449c, c4246m.f21449c) && Objects.equals(this.f21450d, c4246m.f21450d) && Objects.equals(this.f21451e, c4246m.f21451e) && Objects.equals(this.f21452f, c4246m.f21452f) && Objects.equals(this.f21453g, c4246m.f21453g) && Objects.equals(this.f21454h, c4246m.f21454h) && Objects.equals(this.f21455i, c4246m.f21455i) && Objects.equals(this.f21456j, c4246m.f21456j) && Objects.equals(this.f21457k, c4246m.f21457k) && Objects.equals(this.f21458l, c4246m.f21458l) && Objects.equals(this.f21459m, c4246m.f21459m) && Objects.equals(this.f21460n, c4246m.f21460n) && this.f21461o.equals(c4246m.f21461o);
    }

    public final int hashCode() {
        return this.f21461o.hashCode() ^ (((((((((((Objects.hashCode(this.f21449c) ^ Objects.hashCode(this.f21450d)) ^ Objects.hashCode(this.f21451e)) ^ Objects.hashCode(this.f21452f)) ^ Objects.hashCode(this.f21453g)) ^ Objects.hashCode(this.f21454h)) ^ Objects.hashCode(this.f21455i)) ^ Objects.hashCode(this.f21456j)) ^ Objects.hashCode(this.f21457k)) ^ Objects.hashCode(this.f21458l)) ^ Objects.hashCode(this.f21459m)) ^ Objects.hashCode(this.f21460n));
    }
}
