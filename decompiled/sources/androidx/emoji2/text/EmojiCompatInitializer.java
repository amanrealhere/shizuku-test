package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.AbstractC0557q;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import p235j6.C6105a;
import p235j6.InterfaceC6106b;
import p336o4.C7801h;
import p336o4.C7802i;
import p336o4.C7804k;
import p336o4.C7808o;

/* JADX INFO: loaded from: classes.dex */
public class EmojiCompatInitializer implements InterfaceC6106b {
    @Override // p235j6.InterfaceC6106b
    /* JADX INFO: renamed from: a */
    public final List mo1244a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // p235j6.InterfaceC6106b
    public final Object create(Context context) {
        Object objM13881b;
        C7808o c7808o = new C7808o(new C7804k(context, 0));
        c7808o.f24412a = 1;
        if (C7801h.f32593k == null) {
            synchronized (C7801h.f32592j) {
                try {
                    if (C7801h.f32593k == null) {
                        C7801h.f32593k = new C7801h(c7808o);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        C6105a c6105aM13879c = C6105a.m13879c(context);
        c6105aM13879c.getClass();
        synchronized (C6105a.f27196e) {
            try {
                objM13881b = c6105aM13879c.f27197a.get(ProcessLifecycleInitializer.class);
                if (objM13881b == null) {
                    objM13881b = c6105aM13879c.m13881b(ProcessLifecycleInitializer.class, new HashSet());
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        AbstractC0557q lifecycle = ((LifecycleOwner) objM13881b).getLifecycle();
        lifecycle.mo1512a(new C7802i(this, lifecycle));
        return Boolean.TRUE;
    }
}
