package com.samsung.android.app.smartcapture.aiassist.contextual.multievent;

import android.widget.Toast;
import com.samsung.android.app.smartcapture.R;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p004a3.AbstractC0073a;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p228j.DialogInterfaceC5952n;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.contextual.multievent.MultiAddEventActivity$insertSelected$1", m18691f = "MultiAddEventActivity.kt", m18692l = {157}, m18693m = "invokeSuspend", m18694v = 1)
final class MultiAddEventActivity$insertSelected$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public int f10303e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ MultiAddEventActivity f10304f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ ArrayList f10305s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiAddEventActivity$insertSelected$1(MultiAddEventActivity multiAddEventActivity, ArrayList arrayList, Continuation continuation) {
        super(2, continuation);
        this.f10304f = multiAddEventActivity;
        this.f10305s = arrayList;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new MultiAddEventActivity$insertSelected$1(this.f10304f, this.f10305s, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MultiAddEventActivity$insertSelected$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) throws Throwable {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f10303e;
        ArrayList arrayList = this.f10305s;
        MultiAddEventActivity multiAddEventActivity = this.f10304f;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            C6237f c6237f = AbstractC0899k0.f3948a;
            ExecutorC6236e executorC6236e = ExecutorC6236e.f27668c;
            MultiAddEventActivity$insertSelected$1$ok$1 multiAddEventActivity$insertSelected$1$ok$1 = new MultiAddEventActivity$insertSelected$1$ok$1(multiAddEventActivity, arrayList, null);
            this.f10303e = 1;
            obj = AbstractC0878d0.m2355M(executorC6236e, multiAddEventActivity$insertSelected$1$ok$1, this);
            if (obj == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        multiAddEventActivity.f10295s2.mo6511c(AbstractC0073a.m164p("insert result: ", zBooleanValue), new Object[0]);
        if (zBooleanValue) {
            Toast.makeText(multiAddEventActivity.getApplicationContext(), multiAddEventActivity.getResources().getQuantityString(R.plurals.multi_add_event_added, arrayList.size(), new Integer(arrayList.size())), 0).show();
        }
        DialogInterfaceC5952n dialogInterfaceC5952n = multiAddEventActivity.f10297u2;
        if (dialogInterfaceC5952n != null) {
            dialogInterfaceC5952n.dismiss();
        }
        multiAddEventActivity.finish();
        return Unit.f28134a;
    }
}
