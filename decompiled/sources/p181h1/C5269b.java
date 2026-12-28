package p181h1;

import android.os.Looper;
import android.util.LongSparseArray;
import android.view.translation.TranslationRequestValue;
import android.view.translation.TranslationResponseValue;
import android.view.translation.ViewTranslationRequest;
import android.view.translation.ViewTranslationResponse;
import java.util.List;
import java.util.function.Consumer;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p008a7.RunnableC0129f;
import p081d2.C3804u1;
import p208i2.AbstractC5611h;
import p208i2.C5604a;
import p208i2.C5616m;
import p208i2.C5619p;
import p256k2.C6285c;
import p578y9.AbstractC12649tc;

/* JADX INFO: renamed from: h1.b */
/* JADX INFO: loaded from: classes.dex */
public final class C5269b {

    /* JADX INFO: renamed from: a */
    public static final C5269b f24444a = new C5269b();

    /* JADX INFO: renamed from: a */
    public static void m12734a(ViewOnAttachStateChangeListenerC5271d viewOnAttachStateChangeListenerC5271d, LongSparseArray longSparseArray) {
        TranslationResponseValue value;
        CharSequence text;
        C3804u1 c3804u1;
        C5616m c5616m;
        Function1 function1;
        int i11 = 0;
        while (i11 < longSparseArray.size()) {
            int i12 = i11 + 1;
            long jKeyAt = longSparseArray.keyAt(i11);
            ViewTranslationResponse viewTranslationResponse = (ViewTranslationResponse) longSparseArray.get(jKeyAt);
            if (viewTranslationResponse != null && (value = viewTranslationResponse.getValue("android:text")) != null && (text = value.getText()) != null && (c3804u1 = (C3804u1) viewOnAttachStateChangeListenerC5271d.m12738b().m22453d((int) jKeyAt)) != null && (c5616m = c3804u1.f20287a) != null) {
                Object obj = c5616m.f25625d.f25615a.get(AbstractC5611h.f25598j);
                if (obj == null) {
                    obj = null;
                }
                C5604a c5604a = (C5604a) obj;
                if (c5604a != null && (function1 = (Function1) c5604a.f25577b) != null) {
                }
            }
            i11 = i12;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m12735b(ViewOnAttachStateChangeListenerC5271d viewOnAttachStateChangeListenerC5271d, long[] jArr, int[] iArr, Consumer<ViewTranslationRequest> consumer) {
        C5616m c5616m;
        String strM22168a;
        for (long j11 : jArr) {
            C3804u1 c3804u1 = (C3804u1) viewOnAttachStateChangeListenerC5271d.m12738b().m22453d((int) j11);
            if (c3804u1 != null && (c5616m = c3804u1.f20287a) != null) {
                ViewTranslationRequest.Builder builder = new ViewTranslationRequest.Builder(viewOnAttachStateChangeListenerC5271d.f24458a.getAutofillId(), c5616m.f25628g);
                Object obj = c5616m.f25625d.f25615a.get(C5619p.f25667t);
                if (obj == null) {
                    obj = null;
                }
                List list = (List) obj;
                if (list != null && (strM22168a = AbstractC12649tc.m22168a("\n", list)) != null) {
                    builder.setValue("android:text", TranslationRequestValue.forText(new C6285c(strM22168a, null, null, null)));
                    consumer.accept(builder.build());
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m12736c(ViewOnAttachStateChangeListenerC5271d viewOnAttachStateChangeListenerC5271d, LongSparseArray<ViewTranslationResponse> longSparseArray) {
        if (AbstractC6405j.m14274b(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            m12734a(viewOnAttachStateChangeListenerC5271d, longSparseArray);
        } else {
            viewOnAttachStateChangeListenerC5271d.f24458a.post(new RunnableC0129f(20, viewOnAttachStateChangeListenerC5271d, longSparseArray));
        }
    }
}
