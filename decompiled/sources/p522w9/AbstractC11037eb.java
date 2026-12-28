package p522w9;

import androidx.fragment.app.C0436e0;
import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.internal.AbstractC6405j;
import p226ix.C5897c;
import p271kx.C6452l;
import p407qw.AbstractC8725b;
import p407qw.C8724a;
import p432rv.InterfaceC9182a0;
import p489uw.C10470c;
import p511vw.AbstractC10811a;
import p511vw.C10819e;
import p511vw.C10823g;
import p511vw.C10843t;
import p545x9.AbstractC11673b7;
import p578y9.AbstractC12417gd;
import pw.C8287a;
import pw.C8309h0;

/* JADX INFO: renamed from: w9.eb */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11037eb {
    /* JADX WARN: Code duplicated, block: B:15:0x004c A[Catch: all -> 0x0066, TryCatch #0 {all -> 0x0066, blocks: (B:3:0x000a, B:10:0x002a, B:12:0x0043, B:13:0x0046, B:15:0x004c, B:17:0x0050, B:18:0x0060, B:20:0x0062, B:21:0x0065), top: B:35:0x000a, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:17:0x0050 A[Catch: all -> 0x0066, TryCatch #0 {all -> 0x0066, blocks: (B:3:0x000a, B:10:0x002a, B:12:0x0043, B:13:0x0046, B:15:0x004c, B:17:0x0050, B:18:0x0060, B:20:0x0062, B:21:0x0065), top: B:35:0x000a, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x0069  */
    /* JADX INFO: renamed from: a */
    public static C5897c m20368a(C10470c fqName, C6452l c6452l, InterfaceC9182a0 module, InputStream inputStream) throws IOException {
        C8309h0 c8309h0;
        AbstractC10811a abstractC10811a;
        AbstractC6405j.m14278f(fqName, "fqName");
        AbstractC6405j.m14278f(module, "module");
        try {
            C8724a c8724a = C8724a.f36593f;
            C8724a c8724aM20958a = AbstractC11673b7.m20958a(inputStream);
            C8724a ourVersion = C8724a.f36593f;
            int i11 = c8724aM20958a.f38114c;
            AbstractC6405j.m14278f(ourVersion, "ourVersion");
            int i12 = ourVersion.f38114c;
            int i13 = ourVersion.f38113b;
            int i14 = c8724aM20958a.f38113b;
            if (i14 == 0) {
                if (i13 == 0 && i11 == i12) {
                    C10823g c10823g = new C10823g();
                    AbstractC8725b.m17877a(c10823g);
                    C8287a c8287a = C8309h0.f35037Q;
                    c8287a.getClass();
                    C10819e c10819e = new C10819e(inputStream);
                    abstractC10811a = (AbstractC10811a) c8287a.mo17376a(c10819e, c10823g);
                    try {
                        c10819e.m20172a(0);
                        if (abstractC10811a.mo17391b()) {
                            C10843t c10843t = new C10843t(new C0436e0().getMessage());
                            c10843t.f43168a = abstractC10811a;
                            throw c10843t;
                        }
                        c8309h0 = (C8309h0) abstractC10811a;
                    } catch (C10843t e2) {
                        e2.f43168a = abstractC10811a;
                        throw e2;
                    }
                } else {
                    c8309h0 = null;
                }
            } else if (i14 != i13 || i11 > i12) {
                c8309h0 = null;
            } else {
                C10823g c10823g2 = new C10823g();
                AbstractC8725b.m17877a(c10823g2);
                C8287a c8287a2 = C8309h0.f35037Q;
                c8287a2.getClass();
                C10819e c10819e2 = new C10819e(inputStream);
                abstractC10811a = (AbstractC10811a) c8287a2.mo17376a(c10819e2, c10823g2);
                c10819e2.m20172a(0);
                if (abstractC10811a.mo17391b()) {
                    C10843t c10843t2 = new C10843t(new C0436e0().getMessage());
                    c10843t2.f43168a = abstractC10811a;
                    throw c10843t2;
                }
                c8309h0 = (C8309h0) abstractC10811a;
            }
            C8309h0 c8309h1 = c8309h0;
            inputStream.close();
            if (c8309h1 != null) {
                return new C5897c(fqName, c6452l, module, c8309h1, c8724aM20958a);
            }
            throw new UnsupportedOperationException("Kotlin built-in definition format version is not supported: expected " + ourVersion + ", actual " + c8724aM20958a + ". Please update Kotlin");
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AbstractC12417gd.m21935a(inputStream, th2);
                throw th3;
            }
        }
    }
}
