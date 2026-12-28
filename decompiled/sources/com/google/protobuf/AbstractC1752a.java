package com.google.protobuf;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;
import p027b4.C0998f;
import p474u9.AbstractC10116f5;

/* JADX INFO: renamed from: com.google.protobuf.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1752a extends AbstractC1789d implements InterfaceC1906m8 {
    /* JADX INFO: renamed from: N */
    public static C2015v9 m3854N(AbstractC1777c abstractC1777c) {
        ArrayList<String> arrayList = new ArrayList();
        AbstractC10116f5.m19354a(abstractC1777c, "", arrayList);
        StringBuilder sb2 = new StringBuilder("Message missing required fields: ");
        boolean z9 = true;
        for (String str : arrayList) {
            if (z9) {
                z9 = false;
            } else {
                sb2.append(ArcCommonLog.TAG_COMMA);
            }
            sb2.append(str);
        }
        return new C2015v9(sb2.toString());
    }

    /* JADX INFO: renamed from: A */
    public abstract AbstractC1777c mo3894t();

    /* JADX INFO: renamed from: B */
    public void mo3856B() {
        throw new IllegalStateException("Should be overridden by subclasses.");
    }

    /* JADX INFO: renamed from: C */
    public abstract AbstractC1752a mo3857C(C1878k4 c1878k4);

    /* JADX INFO: renamed from: E */
    public C2039x9 mo3858E() {
        C1776ba c1776baMo4225n = mo4225n();
        C2039x9 c2039x9M3946j = C1776ba.m3946j();
        c2039x9M3946j.m4748B(c1776baMo4225n);
        return c2039x9M3946j;
    }

    /* JADX INFO: renamed from: F */
    public void mo3859F() {
        throw new IllegalStateException("Should be overridden by subclasses.");
    }

    /* JADX INFO: renamed from: G */
    public AbstractC1752a mo3863J(AbstractC1777c abstractC1777c) {
        Map mapMo4227u = abstractC1777c.mo4227u();
        if (abstractC1777c.mo3893g() != mo3893g()) {
            throw new IllegalArgumentException("mergeFrom(Message) can only merge messages of the same type.");
        }
        for (Map.Entry entry : mapMo4227u.entrySet()) {
            C1878k4 c1878k4 = (C1878k4) entry.getKey();
            if (c1878k4.m4213y()) {
                Iterator it = ((List) entry.getValue()).iterator();
                while (it.hasNext()) {
                    mo3873w(c1878k4, it.next());
                }
            } else if (c1878k4.m4203o() == EnumC1854i4.MESSAGE) {
                AbstractC1777c abstractC1777c2 = (AbstractC1777c) mo4226o(c1878k4);
                if (abstractC1777c2 == abstractC1777c2.mo3881a()) {
                    mo3867O(c1878k4, entry.getValue());
                } else {
                    mo3867O(c1878k4, abstractC1777c2.mo3886q().mo3863J(abstractC1777c2).mo3863J((AbstractC1777c) entry.getValue()).mo3874z());
                }
            } else {
                mo3867O(c1878k4, entry.getValue());
            }
        }
        mo3865L(abstractC1777c.mo4225n());
        return this;
    }

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public AbstractC1752a mo3872s(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        abstractC1957r.getClass();
        C2039x9 c2039x9Mo3858E = mo3858E();
        C0998f c0998f = new C0998f((Object) this, 2, false);
        C1757a4 c1757a4Mo3893g = mo3893g();
        while (true) {
            int iMo4358D = abstractC1957r.mo4358D();
            if (iMo4358D == 0) {
                break;
            }
            AbstractC1957r abstractC1957r2 = abstractC1957r;
            C1795d5 c1795d6 = c1795d5;
            if (!AbstractC10116f5.m19355b(abstractC1957r2, c2039x9Mo3858E, c1795d6, c1757a4Mo3893g, c0998f, iMo4358D)) {
                break;
            }
            abstractC1957r = abstractC1957r2;
            c1795d5 = c1795d6;
        }
        if (c2039x9Mo3858E != null) {
            mo3868P(c2039x9Mo3858E);
        }
        return this;
    }

    /* JADX INFO: renamed from: J */
    public abstract AbstractC1752a mo3863J(AbstractC1777c abstractC1777c);

    /* JADX INFO: renamed from: K */
    public final void m3864K(ByteString byteString, C1795d5 c1795d5) {
        try {
            AbstractC1957r abstractC1957rMo3847x = byteString.mo3847x();
            mo3872s(abstractC1957rMo3847x, c1795d5);
            abstractC1957rMo3847x.mo4368a(0);
        } catch (C1760a7 e2) {
            throw e2;
        } catch (IOException e11) {
            throw new RuntimeException("Reading " + getClass().getName() + " from a ByteString threw an IOException (should never happen).", e11);
        }
    }

    /* JADX INFO: renamed from: L */
    public abstract AbstractC1752a mo3865L(C1776ba c1776ba);

    /* JADX INFO: renamed from: M */
    public abstract AbstractC1752a mo3866M(C1878k4 c1878k4);

    /* JADX INFO: renamed from: O */
    public abstract AbstractC1752a mo3867O(C1878k4 c1878k4, Object obj);

    /* JADX INFO: renamed from: P */
    public void mo3868P(C2039x9 c2039x9) {
        mo3869Q(c2039x9.mo3874z());
    }

    /* JADX INFO: renamed from: Q */
    public abstract AbstractC1752a mo3869Q(C1776ba c1776ba);

    @Override // com.google.protobuf.AbstractC1789d
    /* JADX INFO: renamed from: m */
    public final AbstractC1789d mo3870m(AbstractC1801e abstractC1801e) {
        return mo3863J((AbstractC1777c) abstractC1801e);
    }

    @Override // com.google.protobuf.AbstractC1789d, com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: r */
    public final InterfaceC1858i8 mo3871r(InterfaceC1870j8 interfaceC1870j8) {
        if (mo3881a().getClass().isInstance(interfaceC1870j8)) {
            return mo3870m((AbstractC1801e) interfaceC1870j8);
        }
        throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
    }

    public final String toString() {
        Logger logger = AbstractC1979s9.f8084a;
        return C1967r9.f8048c.m4568c(this);
    }

    /* JADX INFO: renamed from: w */
    public abstract AbstractC1752a mo3873w(C1878k4 c1878k4, Object obj);

    /* JADX INFO: renamed from: z */
    public abstract AbstractC1777c mo3874z();
}
