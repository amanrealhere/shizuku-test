package p081d2;

import android.view.View;
import android.view.translation.ViewTranslationCallback;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p181h1.EnumC5268a;
import p181h1.ViewOnAttachStateChangeListenerC5271d;
import p208i2.AbstractC5611h;
import p208i2.C5604a;
import p208i2.C5612i;
import p208i2.C5619p;
import p522w9.AbstractC11112ia;
import p600z.C12949p;

/* JADX INFO: renamed from: d2.h0 */
/* JADX INFO: loaded from: classes.dex */
public final class ViewTranslationCallbackC3751h0 implements ViewTranslationCallback {

    /* JADX INFO: renamed from: a */
    public static final ViewTranslationCallbackC3751h0 f20033a = new ViewTranslationCallbackC3751h0();

    @Override // android.view.translation.ViewTranslationCallback
    public final boolean onClearTranslation(View view) {
        C5604a c5604a;
        Function0 function0;
        AbstractC6405j.m14276d(view, "null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView");
        ViewOnAttachStateChangeListenerC5271d contentCaptureManager$ui_release = ((C3790r) view).getContentCaptureManager$ui_release();
        contentCaptureManager$ui_release.f24466s = EnumC5268a.SHOW_ORIGINAL;
        C12949p c12949pM12738b = contentCaptureManager$ui_release.m12738b();
        Object[] objArr = c12949pM12738b.f47881c;
        long[] jArr = c12949pM12738b.f47879a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i11 = 0;
        while (true) {
            long j11 = jArr[i11];
            if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i12 = 8 - ((~(i11 - length)) >>> 31);
                for (int i13 = 0; i13 < i12; i13++) {
                    if ((255 & j11) < 128) {
                        C5612i c5612i = ((C3804u1) objArr[(i11 << 3) + i13]).f20287a.f25625d;
                        if (AbstractC11112ia.m20408a(c5612i, C5619p.f25669v) != null && (c5604a = (C5604a) AbstractC11112ia.m20408a(c5612i, AbstractC5611h.f25600l)) != null && (function0 = (Function0) c5604a.f25577b) != null) {
                        }
                    }
                    j11 >>= 8;
                }
                if (i12 != 8) {
                    return true;
                }
            }
            if (i11 == length) {
                return true;
            }
            i11++;
        }
    }

    @Override // android.view.translation.ViewTranslationCallback
    public final boolean onHideTranslation(View view) {
        C5604a c5604a;
        Function1 function1;
        AbstractC6405j.m14276d(view, "null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView");
        ViewOnAttachStateChangeListenerC5271d contentCaptureManager$ui_release = ((C3790r) view).getContentCaptureManager$ui_release();
        contentCaptureManager$ui_release.f24466s = EnumC5268a.SHOW_ORIGINAL;
        C12949p c12949pM12738b = contentCaptureManager$ui_release.m12738b();
        Object[] objArr = c12949pM12738b.f47881c;
        long[] jArr = c12949pM12738b.f47879a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i11 = 0;
        while (true) {
            long j11 = jArr[i11];
            if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i12 = 8 - ((~(i11 - length)) >>> 31);
                for (int i13 = 0; i13 < i12; i13++) {
                    if ((255 & j11) < 128) {
                        C5612i c5612i = ((C3804u1) objArr[(i11 << 3) + i13]).f20287a.f25625d;
                        if (AbstractC6405j.m14274b(AbstractC11112ia.m20408a(c5612i, C5619p.f25669v), Boolean.TRUE) && (c5604a = (C5604a) AbstractC11112ia.m20408a(c5612i, AbstractC5611h.f25599k)) != null && (function1 = (Function1) c5604a.f25577b) != null) {
                        }
                    }
                    j11 >>= 8;
                }
                if (i12 != 8) {
                    return true;
                }
            }
            if (i11 == length) {
                return true;
            }
            i11++;
        }
    }

    @Override // android.view.translation.ViewTranslationCallback
    public final boolean onShowTranslation(View view) {
        C5604a c5604a;
        Function1 function1;
        AbstractC6405j.m14276d(view, "null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView");
        ViewOnAttachStateChangeListenerC5271d contentCaptureManager$ui_release = ((C3790r) view).getContentCaptureManager$ui_release();
        contentCaptureManager$ui_release.f24466s = EnumC5268a.SHOW_TRANSLATED;
        C12949p c12949pM12738b = contentCaptureManager$ui_release.m12738b();
        Object[] objArr = c12949pM12738b.f47881c;
        long[] jArr = c12949pM12738b.f47879a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i11 = 0;
        while (true) {
            long j11 = jArr[i11];
            if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i12 = 8 - ((~(i11 - length)) >>> 31);
                for (int i13 = 0; i13 < i12; i13++) {
                    if ((255 & j11) < 128) {
                        C5612i c5612i = ((C3804u1) objArr[(i11 << 3) + i13]).f20287a.f25625d;
                        if (AbstractC6405j.m14274b(AbstractC11112ia.m20408a(c5612i, C5619p.f25669v), Boolean.FALSE) && (c5604a = (C5604a) AbstractC11112ia.m20408a(c5612i, AbstractC5611h.f25599k)) != null && (function1 = (Function1) c5604a.f25577b) != null) {
                        }
                    }
                    j11 >>= 8;
                }
                if (i12 != 8) {
                    return true;
                }
            }
            if (i11 == length) {
                return true;
            }
            i11++;
        }
    }
}
