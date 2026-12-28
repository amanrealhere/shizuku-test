package p545x9;

import android.content.Context;
import com.samsung.android.ocr.AbstractC2834b;
import com.sec.spac.core.infra.transparency.inclusion.model.DsseConfig;
import com.sec.spac.core.infra.transparency.inclusion.model.RekorConfig;
import com.sec.spac.core.infra.transparency.inclusion.model.RekorKey;
import java.io.File;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.AbstractC6405j;
import md.C7247b;
import ng.C7551d;
import p099dq.AbstractC4012c;
import p302m4.C7151c;
import p302m4.C7153e;
import p376pp.C8250i;
import p426rm.C8956d;
import p461tq.AbstractC9875z0;
import p461tq.C9819a1;
import p461tq.C9847l0;
import p461tq.C9848m;
import p461tq.C9852o;
import p461tq.C9854p;
import p474u9.AbstractC10177l0;
import p484uq.AbstractC10398d;
import p566xx.AbstractC12165o;
import p578y9.AbstractC12476k1;
import p578y9.AbstractC12548o1;
import p578y9.AbstractC12584q1;
import tm.C9809a;

/* JADX INFO: renamed from: x9.t */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11881t {
    /* JADX INFO: renamed from: a */
    public static void m21259a(RekorConfig rekorConfig, DsseConfig dsseConfig, List tlogEndpoints, Context context, C9848m c9848m) {
        Object next;
        C7151c c7151cM15498d;
        int i11;
        AbstractC6405j.m14278f(tlogEndpoints, "tlogEndpoints");
        Iterator it = tlogEndpoints.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (AbstractC12165o.m21648C((String) next));
        String str = (String) next;
        if (str != null) {
            int i12 = 1;
            String strM21670Y = AbstractC12165o.m21670Y(str, '/');
            if (strM21670Y != null) {
                if (AbstractC12165o.m21648C(strM21670Y)) {
                    throw new C8250i("Tiled log config missing logPrefix", 0);
                }
                if (rekorConfig.getKeys().isEmpty()) {
                    throw new C8250i("Rekor config missing keys", 0);
                }
                String strM21670Y2 = AbstractC12165o.m21670Y(strM21670Y, '/');
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                ArrayList arrayList = new ArrayList();
                String strM19637a = null;
                for (RekorKey rekorKey : rekorConfig.getKeys()) {
                    String origin = rekorKey.getOrigin();
                    if (AbstractC12165o.m21648C(origin)) {
                        throw new C8250i("Rekor config contains key with blank origin", 0);
                    }
                    String lowerCase = rekorKey.getRekorVkAlgo().toLowerCase(Locale.ROOT);
                    AbstractC6405j.m14277e(lowerCase, "toLowerCase(...)");
                    try {
                        if (lowerCase.equals("ed25519")) {
                            i11 = i12;
                        } else {
                            if (lowerCase.equals("pkix_ecdsa_p256_sha_256")) {
                                i11 = 2;
                            } else {
                                AbstractC4012c.m11454f("TransparencyConfigurator", "Unsupported rekorVkAlgo: " + rekorKey.getRekorVkAlgo() + ", skipping key", null);
                            }
                            i12 = 1;
                        }
                        byte[] bArrDecode = Base64.getDecoder().decode(rekorKey.getRekorVk());
                        AbstractC6405j.m14275c(bArrDecode);
                        arrayList.add(new C9854p(origin, C7247b.m15591x(bArrDecode, origin, i11), i11, bArrDecode, rekorKey.getValidFrom()));
                        linkedHashSet.add(origin);
                        if (strM19637a == null) {
                            strM19637a = AbstractC10398d.m19637a(rekorKey);
                        }
                    } catch (Exception e2) {
                        AbstractC4012c.m11454f("TransparencyConfigurator", AbstractC2834b.m8494k("Failed to parse Rekor key for origin ", origin, ": ", e2.getMessage(), ", skipping"), null);
                    }
                    i12 = 1;
                }
                if (linkedHashSet.isEmpty() || arrayList.isEmpty()) {
                    throw new C8250i("Rekor config missing valid keys or origins", 0);
                }
                if (strM19637a == null) {
                    throw new C8250i("Rekor config missing valid keys or origins", 0);
                }
                String strM19442h = AbstractC10177l0.m19442h(strM21670Y2, "/", strM19637a);
                AbstractC4012c.m11453e("TransparencyConfigurator", AbstractC2834b.m8494k("Resolved tlog bucket prefix=", strM19442h, " (short_rekor_key_id=", strM19637a, ")"));
                C9819a1 c9819a1 = new C9819a1(strM19442h, arrayList, linkedHashSet);
                C9852o c9852o = new C9852o(8, arrayList);
                AbstractC12548o1.f46868a = rekorConfig;
                AbstractC4012c.m11453e("RekorConfigReader", "Rekor config updated (" + rekorConfig.getKeys().size() + " keys)");
                AbstractC12476k1.f46784a = dsseConfig;
                AbstractC4012c.m11453e("DsseConfigReader", "Dsse config updated");
                C9847l0 c9847l0 = AbstractC12584q1.f46888a;
                if (c9847l0 != null) {
                    synchronized (c9847l0) {
                        c9847l0.f40377a = c9819a1;
                        c9847l0.f40378b = c9852o;
                        c9847l0.f40382f.m18985u0();
                    }
                    AbstractC4012c.m11453e("TransparencyConfigurator", "Updated tiled log client config for prefix=".concat(strM21670Y));
                    return;
                }
                if (context == null) {
                    AbstractC4012c.m11454f("TransparencyConfigurator", "Tiled log client not initialized and no app context provided", null);
                    return;
                }
                C7151c c7151c = AbstractC9875z0.f40497a;
                if (c7151c == null) {
                    synchronized (AbstractC9875z0.f40498b) {
                        File filesDir = context.getApplicationContext().getFilesDir();
                        AbstractC6405j.m14277e(filesDir, "getFilesDir(...)");
                        AbstractC9875z0.f40501e = new File(filesDir, "tlog_checkpoint_integrity_loss");
                        C7151c c7151c2 = AbstractC9875z0.f40497a;
                        if (c7151c2 == null) {
                            c7151cM15498d = C7153e.m15498d(new C9809a(21, new C8956d(14)), new C7551d(context, 10), 6);
                            AbstractC9875z0.f40497a = c7151cM15498d;
                        } else {
                            c7151cM15498d = c7151c2;
                        }
                    }
                    c7151c = c7151cM15498d;
                }
                AbstractC12584q1.f46888a = new C9847l0(c9819a1, c7151c, c9848m, c9852o);
                AbstractC4012c.m11453e("TransparencyConfigurator", "Initialized tiled log client for prefix=".concat(strM21670Y));
                return;
            }
        }
        throw new C8250i("Policy response missing tlog_endpoint values", 0);
    }
}
