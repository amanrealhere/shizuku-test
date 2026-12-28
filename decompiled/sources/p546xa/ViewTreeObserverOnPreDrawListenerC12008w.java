package p546xa;

import ai.C0260c;
import android.view.ViewTreeObserver;
import com.samsung.android.lvmmanager.utils.logger.C2829a;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import p191hb.C5380l;
import p430rr.RunnableC9043k0;
import p495v3.AbstractC10659a;

/* JADX INFO: renamed from: xa.w */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewTreeObserverOnPreDrawListenerC12008w implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f45768a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f45769b;

    public /* synthetic */ ViewTreeObserverOnPreDrawListenerC12008w(int i11, Object obj) {
        this.f45768a = i11;
        this.f45769b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        int i11 = this.f45768a;
        Object obj = this.f45769b;
        switch (i11) {
            case 0:
                C5380l c5380l = (C5380l) obj;
                ((C11984k) c5380l.f24953b).invoke();
                c5380l.m12892e();
                break;
            default:
                AbstractC12005u0 abstractC12005u0 = (AbstractC12005u0) obj;
                ArrayList arrayList = new ArrayList();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (!abstractC12005u0.f45561U2) {
                    abstractC12005u0.f45579n2.forEach(new C2829a(8, new C0260c(abstractC12005u0, arrayList, linkedHashMap)));
                    if (!arrayList.isEmpty() && !abstractC12005u0.f45553N2) {
                        abstractC12005u0.f45553N2 = true;
                        abstractC12005u0.f45552M2.postDelayed(new RunnableC9043k0(24, arrayList, abstractC12005u0, false), 10L);
                        linkedHashMap.forEach(new C2829a(9, new C12011y(abstractC12005u0, 1)));
                        linkedHashMap.forEach(new C2829a(7, new C12011y(abstractC12005u0, 0)));
                    }
                } else {
                    AbstractC10659a.m20000a(abstractC12005u0, "onPreDrawListener blockBlurInvalidate ".concat(abstractC12005u0.getClass().getSimpleName()));
                }
                break;
        }
        return true;
    }
}
