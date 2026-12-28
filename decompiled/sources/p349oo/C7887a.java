package p349oo;

import cr.C3524a;
import cr.C3526c;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import p376pp.C8243b;
import p376pp.C8245d;
import p557xo.C12046j;
import p566xx.AbstractC12165o;

/* JADX INFO: renamed from: oo.a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C7887a implements Function2 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f32801a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C3526c f32802b;

    public /* synthetic */ C7887a(C3526c c3526c, int i11) {
        this.f32801a = i11;
        this.f32802b = c3526c;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C8243b c8243b;
        int i11 = this.f32801a;
        C3526c c3526c = this.f32802b;
        switch (i11) {
            case 0:
                C12046j c12046j = (C12046j) obj;
                ((Boolean) obj2).getClass();
                if (!c3526c.f19301b.get()) {
                    try {
                        if (!c3526c.f19300a.offer(new C3524a(c12046j, null, 6), 5000L, TimeUnit.MILLISECONDS)) {
                            throw new C8245d("Stream queue full - consumer cannot keep up with producer", 800004, 0);
                        }
                        c3526c.f19299L = System.currentTimeMillis();
                    } catch (InterruptedException e2) {
                        Thread.currentThread().interrupt();
                        throw new IllegalStateException("Interrupted while offering chunk to queue", e2);
                    } catch (Exception e11) {
                        c3526c.m10767d(e11);
                    }
                }
                return Unit.f28134a;
            default:
                String str = (String) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (str == null || AbstractC12165o.m21648C(str)) {
                    str = null;
                }
                if (iIntValue == 800017) {
                    if (str == null) {
                        str = "Request cancelled by caller";
                    }
                    c8243b = new C8243b(str, 0, (byte) 0);
                } else {
                    if (str == null) {
                        str = "";
                    }
                    c8243b = new C8243b(iIntValue, 7, str, false);
                }
                c3526c.m10767d(c8243b);
                return Unit.f28134a;
        }
    }
}
