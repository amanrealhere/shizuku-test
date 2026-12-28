package org.bouncycastle.jcajce.provider.asymmetric.util;

import f00.C4469b;
import f00.C4478f0;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8804x;
import p599yz.C12918q;

/* JADX INFO: loaded from: classes2.dex */
public class KeyUtil {
    /* JADX INFO: renamed from: a */
    public static byte[] m16758a(C4469b c4469b, AbstractC8774n abstractC8774n) {
        try {
            return new C12918q(c4469b, abstractC8774n.mo2505f(), (AbstractC8804x) null, (byte[]) null).m18007m("DER");
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m16759b(C4469b c4469b, AbstractC8774n abstractC8774n) {
        try {
            return m16760c(new C4478f0(c4469b, abstractC8774n));
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static byte[] m16760c(C4478f0 c4478f0) {
        try {
            return c4478f0.m18007m("DER");
        } catch (Exception unused) {
            return null;
        }
    }
}
