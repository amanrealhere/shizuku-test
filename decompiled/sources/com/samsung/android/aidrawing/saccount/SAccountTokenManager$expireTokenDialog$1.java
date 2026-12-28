package com.samsung.android.aidrawing.saccount;

import android.app.AlertDialog;
import android.content.Context;
import android.view.ContextThemeWrapper;
import com.samsung.android.app.smartcapture.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import p013ah.DialogInterfaceOnClickListenerC0256a;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;
import ye.DialogInterfaceOnDismissListenerC12802b;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, m14256d2 = {"<anonymous>", "", "it"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.saccount.SAccountTokenManager$expireTokenDialog$1", m18691f = "SAccountTokenManager.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class SAccountTokenManager$expireTokenDialog$1 extends AbstractC9534h implements Function2 {
    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new SAccountTokenManager$expireTokenDialog$1(2, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SAccountTokenManager$expireTokenDialog$1) create((Unit) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        Context context = SAccountTokenManager.f9401j;
        if (context == null) {
            return null;
        }
        AlertDialog alertDialogCreate = new AlertDialog.Builder(new ContextThemeWrapper(context, R.style.AiDrawingThemeBase)).setTitle(context.getString(R.string.ai_drawing_samsung_account)).setMessage(context.getString(R.string.ai_drawing_need_sign_in_again_error)).setOnDismissListener(new DialogInterfaceOnDismissListenerC12802b()).setPositiveButton(context.getString(R.string.ok), new DialogInterfaceOnClickListenerC0256a(7)).create();
        SAccountTokenManager.f9408q = alertDialogCreate;
        if (alertDialogCreate == null) {
            return null;
        }
        alertDialogCreate.show();
        return Unit.f28134a;
    }
}
