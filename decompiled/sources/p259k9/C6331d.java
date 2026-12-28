package p259k9;

import java.util.Comparator;
import p088d9.C3973c;

/* JADX INFO: renamed from: k9.d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6331d implements Comparator {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ C6331d f27956a = new C6331d();

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        C3973c c3973c = (C3973c) obj;
        C3973c c3973c2 = (C3973c) obj2;
        return !c3973c.f20687a.equals(c3973c2.f20687a) ? c3973c.f20687a.compareTo(c3973c2.f20687a) : (c3973c.m11405a() > c3973c2.m11405a() ? 1 : (c3973c.m11405a() == c3973c2.m11405a() ? 0 : -1));
    }
}
