package sn;

import p141f7.AbstractC4628f;
import p324nn.C7569g;
import p324nn.InterfaceC7564b;
import p348on.AbstractC7883a;
import p348on.C7886d;
import p522w9.AbstractC11099hg;
import p545x9.AbstractC11962z8;
import p556xn.AbstractC12036b;

/* JADX INFO: renamed from: sn.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC9460a {

    /* JADX INFO: renamed from: c */
    public static final Object f38886c = new Object();

    /* JADX INFO: renamed from: a */
    public final AbstractC4628f f38887a;

    /* JADX INFO: renamed from: b */
    public boolean f38888b = false;

    public AbstractC9460a(AbstractC4628f abstractC4628f) {
        this.f38887a = abstractC4628f;
    }

    /* JADX INFO: renamed from: d */
    public static void m18604d(InterfaceC7564b interfaceC7564b) {
        synchronized (f38886c) {
            try {
                C7569g c7569gM20405b = AbstractC11099hg.m20405b(interfaceC7564b, false);
                if (!c7569gM20405b.f31667a) {
                    throw new C7886d(c7569gM20405b.f31668b, c7569gM20405b.f31669c);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo18605a() {
        if (AbstractC12036b.m21477d((String) AbstractC7883a.f32789a.f30697b)) {
            throw new C7886d(80000000, "SDK is not set up. please check if Scsp.setUp has been called.");
        }
    }

    /* JADX INFO: renamed from: b */
    public void mo18606b() {
        mo18605a();
        synchronized (f38886c) {
            this.f38887a.mo12086c();
            this.f38888b = true;
            ((AbstractC11962z8) this.f38887a.f22787e).mo18617b();
        }
    }

    /* JADX INFO: renamed from: c */
    public abstract void mo18607c();
}
