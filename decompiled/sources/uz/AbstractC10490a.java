package uz;

import b50.AbstractC1071k;
import c50.AbstractC1559c;
import g00.AbstractC5006j;
import java.math.BigInteger;
import java.util.Hashtable;
import m00.C7035a;
import p410qz.C8783q;

/* JADX INFO: renamed from: uz.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC10490a {

    /* JADX INFO: renamed from: a */
    public static final Hashtable f41946a;

    /* JADX INFO: renamed from: b */
    public static final Hashtable f41947b;

    /* JADX INFO: renamed from: c */
    public static final Hashtable f41948c;

    static {
        C7035a c7035a = new C7035a(17);
        C7035a c7035a2 = new C7035a(18);
        f41946a = new Hashtable();
        f41947b = new Hashtable();
        f41948c = new Hashtable();
        m19791b("wapip192v1", InterfaceC10491b.f41956h, c7035a2);
        m19791b("wapi192v1", InterfaceC10491b.f41957i, c7035a2);
        m19791b("sm2p256v1", InterfaceC10491b.f41954f, c7035a);
    }

    /* JADX INFO: renamed from: a */
    public static BigInteger m19790a(String str) {
        return new BigInteger(1, AbstractC1559c.m3438c(str));
    }

    /* JADX INFO: renamed from: b */
    public static void m19791b(String str, C8783q c8783q, AbstractC5006j abstractC5006j) {
        f41946a.put(AbstractC1071k.m2677e(str), c8783q);
        f41948c.put(c8783q, str);
        f41947b.put(c8783q, abstractC5006j);
    }
}
