package org.bouncycastle.jcajce.provider.asymmetric.util;

import b10.C0980c;
import h00.InterfaceC5232d;
import h20.C5296m;

/* JADX INFO: loaded from: classes2.dex */
public class IESUtil {
    /* JADX INFO: renamed from: a */
    public static C5296m m16754a(C0980c c0980c) {
        if (c0980c == null) {
            return new C5296m(null, null, 128, -1, null, false);
        }
        InterfaceC5232d interfaceC5232d = c0980c.f24440k;
        if (interfaceC5232d.mo11669b().equals("DES") || interfaceC5232d.mo11669b().equals("RC2") || interfaceC5232d.mo11669b().equals("RC5-32") || interfaceC5232d.mo11669b().equals("RC5-64")) {
            return new C5296m(null, null, 64, 64, null, false);
        }
        if (interfaceC5232d.mo11669b().equals("SKIPJACK")) {
            return new C5296m(null, null, 80, 80, null, false);
        }
        return interfaceC5232d.mo11669b().equals("GOST28147") ? new C5296m(null, null, 256, 256, null, false) : new C5296m(null, null, 128, 128, null, false);
    }
}
