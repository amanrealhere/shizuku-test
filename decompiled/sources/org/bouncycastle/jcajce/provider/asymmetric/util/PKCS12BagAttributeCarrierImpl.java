package org.bouncycastle.jcajce.provider.asymmetric.util;

import g20.InterfaceC5041h;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import p410qz.C8783q;
import p410qz.InterfaceC8753g;

/* JADX INFO: loaded from: classes2.dex */
public class PKCS12BagAttributeCarrierImpl implements InterfaceC5041h {

    /* JADX INFO: renamed from: a */
    public final Hashtable f33318a;

    /* JADX INFO: renamed from: b */
    public final Vector f33319b;

    public PKCS12BagAttributeCarrierImpl() {
        Hashtable hashtable = new Hashtable();
        Vector vector = new Vector();
        this.f33318a = hashtable;
        this.f33319b = vector;
    }

    @Override // g20.InterfaceC5041h
    /* JADX INFO: renamed from: c */
    public final InterfaceC8753g mo12515c(C8783q c8783q) {
        return (InterfaceC8753g) this.f33318a.get(c8783q);
    }

    @Override // g20.InterfaceC5041h
    /* JADX INFO: renamed from: d */
    public final void mo12516d(C8783q c8783q, InterfaceC8753g interfaceC8753g) {
        Hashtable hashtable = this.f33318a;
        boolean zContainsKey = hashtable.containsKey(c8783q);
        hashtable.put(c8783q, interfaceC8753g);
        if (zContainsKey) {
            return;
        }
        this.f33319b.addElement(c8783q);
    }

    @Override // g20.InterfaceC5041h
    /* JADX INFO: renamed from: e */
    public final Enumeration mo12517e() {
        return this.f33319b.elements();
    }
}
