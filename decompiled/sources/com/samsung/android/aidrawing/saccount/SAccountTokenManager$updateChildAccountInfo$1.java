package com.samsung.android.aidrawing.saccount;

import android.content.SharedPreferences;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;
import tj.C9808m;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, m14256d2 = {"<anonymous>", "", "it"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.saccount.SAccountTokenManager$updateChildAccountInfo$1", m18691f = "SAccountTokenManager.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class SAccountTokenManager$updateChildAccountInfo$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ SharedPreferences f9411e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SAccountTokenManager$updateChildAccountInfo$1(SharedPreferences sharedPreferences, Continuation continuation) {
        super(2, continuation);
        this.f9411e = sharedPreferences;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new SAccountTokenManager$updateChildAccountInfo$1(this.f9411e, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        SAccountTokenManager$updateChildAccountInfo$1 sAccountTokenManager$updateChildAccountInfo$1 = (SAccountTokenManager$updateChildAccountInfo$1) create((Unit) obj, (Continuation) obj2);
        Unit unit = Unit.f28134a;
        sAccountTokenManager$updateChildAccountInfo$1.invokeSuspend(unit);
        return unit;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        SharedPreferences sharedPreferences = this.f9411e;
        String string = sharedPreferences.getString("sa_child_cc", "");
        String str = string != null ? string : "";
        int i11 = sharedPreferences.getInt("sa_child_cc_legal_age", 14);
        SAccountTokenManager.f9392a.getClass();
        if (SAccountTokenManager.m5004h()) {
            if (str.length() == 0 || i11 == 0) {
                SAccountTokenManager.m5011p(new C9808m(17), new C9808m(17));
            }
        } else if (str.length() > 0 || i11 != 0) {
            SAccountTokenManager.m5008l();
        }
        return Unit.f28134a;
    }
}
