package p081d2;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.view.View;
import androidx.lifecycle.C0550m0;
import androidx.lifecycle.C0554o0;
import com.samsung.android.app.smartcapture.R;
import java.util.LinkedHashMap;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineStart;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p021ay.C0921r1;
import p086d7.C3952j;
import p106dy.C4061j;
import p131ey.AbstractC4374e1;
import p131ey.C4383h1;
import p131ey.C4401n1;
import p131ey.C4410q1;
import p131ey.C4428y0;
import p131ey.InterfaceC4387j;
import p131ey.InterfaceC4404o1;
import p203hy.AbstractC5528m;
import p203hy.C5518c;
import p252jy.C6237f;
import p403qr.C8626f1;
import p450t0.AbstractC9669q;
import p474u9.AbstractC10326z6;
import p545x9.AbstractC11960z6;

/* JADX INFO: renamed from: d2.p2 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3785p2 {

    /* JADX INFO: renamed from: a */
    public static final LinkedHashMap f20148a = new LinkedHashMap();

    /* JADX INFO: renamed from: a */
    public static final InterfaceC4404o1 m11116a(Context context) {
        InterfaceC4404o1 interfaceC4404o1;
        LinkedHashMap linkedHashMap = f20148a;
        synchronized (linkedHashMap) {
            try {
                Object c4428y0 = linkedHashMap.get(context);
                if (c4428y0 == null) {
                    ContentResolver contentResolver = context.getContentResolver();
                    Uri uriFor = Settings.Global.getUriFor("animator_duration_scale");
                    C4061j c4061jM19579a = AbstractC10326z6.m19579a(-1, 6, null);
                    C3952j c3952j = new C3952j(new C0554o0(contentResolver, uriFor, new C3781o2(c4061jM19579a, Handler.createAsync(Looper.getMainLooper())), c4061jM19579a, context, null));
                    C0921r1 c0921r1M2363e = AbstractC0878d0.m2363e();
                    C6237f c6237f = AbstractC0899k0.f3948a;
                    C5518c c5518c = new C5518c(AbstractC11960z6.m21366c(AbstractC5528m.f25392a, c0921r1M2363e));
                    C4401n1 c4401n1 = new C4401n1();
                    Float fValueOf = Float.valueOf(Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f));
                    C8626f1 c8626f1M11843j = AbstractC4374e1.m11843j(c3952j);
                    C4410q1 c4410q1M11836c = AbstractC4374e1.m11836c(fValueOf);
                    c4428y0 = new C4428y0(c4410q1M11836c, AbstractC0878d0.m2344B(c5518c, (CoroutineContext) c8626f1M11843j.f36356d, c4401n1.equals(C4383h1.f21807a) ? CoroutineStart.DEFAULT : CoroutineStart.UNDISPATCHED, new C0550m0(c4401n1, (InterfaceC4387j) c8626f1M11843j.f36354b, c4410q1M11836c, fValueOf, (Continuation) null)));
                    linkedHashMap.put(context, c4428y0);
                }
                interfaceC4404o1 = (InterfaceC4404o1) c4428y0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC4404o1;
    }

    /* JADX INFO: renamed from: b */
    public static final AbstractC9669q m11117b(View view) {
        Object tag = view.getTag(R.id.androidx_compose_ui_view_composition_context);
        if (tag instanceof AbstractC9669q) {
            return (AbstractC9669q) tag;
        }
        return null;
    }
}
