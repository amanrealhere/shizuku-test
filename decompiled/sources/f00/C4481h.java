package f00;

import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.scs.p071ai.downloader.ModelDownloader;
import java.math.BigInteger;
import java.util.Hashtable;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.C8759i;

/* JADX INFO: renamed from: f00.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C4481h extends AbstractC8774n {

    /* JADX INFO: renamed from: b */
    public static final String[] f22028b = {"unspecified", "keyCompromise", "cACompromise", "affiliationChanged", "superseded", "cessationOfOperation", "certificateHold", ModelDownloader.MODEL_FEATURE_UNKNOWN, "removeFromCRL", "privilegeWithdrawn", "aACompromise"};

    /* JADX INFO: renamed from: c */
    public static final Hashtable f22029c = new Hashtable();

    /* JADX INFO: renamed from: a */
    public C8759i f22030a;

    /* JADX INFO: renamed from: q */
    public static C4481h m11899q(C8759i c8759i) {
        if (c8759i == null) {
            return null;
        }
        int iM17975D = C8759i.m17974C(c8759i).m17975D();
        Integer numValueOf = Integer.valueOf(iM17975D);
        Hashtable hashtable = f22029c;
        if (!hashtable.containsKey(numValueOf)) {
            C4481h c4481h = new C4481h();
            if (iM17975D < 0) {
                throw new IllegalArgumentException("Invalid CRL reason : not in (0..MAX)");
            }
            c4481h.f22030a = new C8759i(iM17975D);
            hashtable.put(numValueOf, c4481h);
        }
        return (C4481h) hashtable.get(numValueOf);
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        return this.f22030a;
    }

    public final String toString() {
        C8759i c8759i = this.f22030a;
        c8759i.getClass();
        int iIntValue = new BigInteger(c8759i.f36657a).intValue();
        return AbstractC2834b.m8492i("CRLReason: ", (iIntValue < 0 || iIntValue > 10) ? "invalid" : f22028b[iIntValue]);
    }
}
