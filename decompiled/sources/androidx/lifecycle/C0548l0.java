package androidx.lifecycle;

import android.view.View;
import androidx.room.C0667o1;
import androidx.room.C0668p;
import androidx.room.RoomDatabase;
import aq.C0726b0;
import bs.C1196a;
import io.ktor.utils.p222io.C5797m0;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p042c2.C1448m0;
import p076cs.InterfaceC3530d;
import p079d0.C3643g;
import p079d0.C3669s;
import p081d2.C3772m1;
import p086d7.C3946d;
import p106dy.InterfaceC4077z;
import p108e0.AbstractC4097b0;
import p114e7.AbstractC4199b;
import p131ey.InterfaceC4387j;
import p131ey.InterfaceC4390k;
import p131ey.InterfaceC4404o1;
import p134f0.C4459f;
import p134f0.C4460g;
import p134f0.C4462i;
import p160fy.AbstractC4915e;
import p160fy.AbstractC4918h;
import p160fy.C4935y;
import p182h2.ScrollCaptureCallbackC5276c;
import p229j0.C5973d;
import p233j4.C6048d;
import p233j4.C6064j0;
import p233j4.C6065k;
import p233j4.C6093y;
import p267ks.C6432e;
import p292lp.C6815m0;
import p450t0.C9653k1;
import p517w1.C10918w;
import rs.C9155g;
import su.AbstractC9534h;

/* JADX INFO: renamed from: androidx.lifecycle.l0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0548l0 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ Object f2165H;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f2166e;

    /* JADX INFO: renamed from: f */
    public int f2167f;

    /* JADX INFO: renamed from: s */
    public Object f2168s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0548l0(RoomDatabase roomDatabase, Continuation continuation, Function1 function1) {
        super(2, continuation);
        this.f2166e = 4;
        this.f2168s = roomDatabase;
        this.f2165H = function1;
    }

    /* JADX WARN: Type inference failed for: r0v40, types: [kotlin.jvm.functions.Function2, su.h] */
    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f2166e) {
            case 0:
                C0548l0 c0548l0 = new C0548l0((Function2) this.f2165H, continuation, 0);
                c0548l0.f2168s = obj;
                return c0548l0;
            case 1:
                return new C0548l0((C0667o1) this.f2168s, (Function0) this.f2165H, continuation, 1);
            case 2:
                C0548l0 c0548l1 = new C0548l0((C0726b0) this.f2165H, continuation, 2);
                c0548l1.f2168s = obj;
                return c0548l1;
            case 3:
                C0548l0 c0548l2 = new C0548l0((C1196a) this.f2165H, continuation, 3);
                c0548l2.f2168s = obj;
                return c0548l2;
            case 4:
                return new C0548l0((RoomDatabase) this.f2168s, continuation, (Function1) this.f2165H);
            case 5:
                return new C0548l0((InterfaceC3530d) this.f2168s, (C6432e) this.f2165H, continuation, 5);
            case 6:
                return new C0548l0((C4462i) this.f2168s, (C4459f) this.f2165H, continuation, 6);
            case 7:
                return new C0548l0((C4462i) this.f2168s, (C4460g) this.f2165H, continuation, 7);
            case 8:
                C0548l0 c0548l3 = new C0548l0((C3669s) this.f2165H, continuation, 8);
                c0548l3.f2168s = obj;
                return c0548l3;
            case 9:
                C0548l0 c0548l4 = new C0548l0((C3643g) this.f2165H, continuation, 9);
                c0548l4.f2168s = obj;
                return c0548l4;
            case 10:
                return new C0548l0((C9653k1) this.f2168s, (View) this.f2165H, continuation, 10);
            case 11:
                return new C0548l0((InterfaceC4404o1) this.f2168s, (C3772m1) this.f2165H, continuation, 11);
            case 12:
                return new C0548l0((C3946d) this.f2168s, (InterfaceC4077z) this.f2165H, continuation, 12);
            case 13:
                C0548l0 c0548l5 = new C0548l0((AbstractC4097b0) this.f2165H, continuation, 13);
                c0548l5.f2168s = obj;
                return c0548l5;
            case 14:
                C0548l0 c0548l6 = new C0548l0((AbstractC4199b) this.f2165H, continuation, 14);
                c0548l6.f2168s = obj;
                return c0548l6;
            case 15:
                C0548l0 c0548l7 = new C0548l0((C0668p) this.f2165H, continuation, 15);
                c0548l7.f2168s = obj;
                return c0548l7;
            case 16:
                C0548l0 c0548l8 = new C0548l0((InterfaceC4404o1) this.f2165H, continuation, 16);
                c0548l8.f2168s = obj;
                return c0548l8;
            case 17:
                C0548l0 c0548l9 = new C0548l0((AbstractC4915e) this.f2165H, continuation, 17);
                c0548l9.f2168s = obj;
                return c0548l9;
            case 18:
                C0548l0 c0548l10 = new C0548l0((AbstractC4918h) this.f2165H, continuation, 18);
                c0548l10.f2168s = obj;
                return c0548l10;
            case 19:
                return new C0548l0((InterfaceC4387j) this.f2168s, (C4935y) this.f2165H, continuation, 19);
            case 20:
                C0548l0 c0548l11 = new C0548l0((InterfaceC4390k) this.f2165H, continuation, 20);
                c0548l11.f2168s = obj;
                return c0548l11;
            case 21:
                return new C0548l0((ScrollCaptureCallbackC5276c) this.f2168s, (Runnable) this.f2165H, continuation, 21);
            case 22:
                C0548l0 c0548l12 = new C0548l0((C9155g) this.f2165H, continuation, 22);
                c0548l12.f2168s = obj;
                return c0548l12;
            case 23:
                return new C0548l0((C5973d) this.f2168s, (C1448m0) this.f2165H, continuation, 23);
            case 24:
                C0548l0 c0548l13 = new C0548l0((List) this.f2165H, continuation, 24);
                c0548l13.f2168s = obj;
                return c0548l13;
            case 25:
                return new C0548l0((C6093y) this.f2168s, (C6064j0) this.f2165H, continuation, 25);
            case 26:
                return new C0548l0((Function2) this.f2168s, (C6048d) this.f2165H, continuation);
            case 27:
                C0548l0 c0548l14 = new C0548l0((C6093y) this.f2165H, continuation, 27);
                c0548l14.f2168s = obj;
                return c0548l14;
            case 28:
                return new C0548l0((C0726b0) this.f2165H, continuation, 28);
            default:
                return new C0548l0((C6815m0) this.f2168s, (Function0) this.f2165H, continuation, 29);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f2166e) {
            case 0:
                return ((C0548l0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 1:
                return ((C0548l0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 2:
                return ((C0548l0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 3:
                return ((C0548l0) create((C5797m0) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 4:
                return ((C0548l0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 5:
                return ((C0548l0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 6:
                return ((C0548l0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 7:
                return ((C0548l0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 8:
                return ((C0548l0) create((C10918w) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 9:
                return ((C0548l0) create((C10918w) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 10:
                return ((C0548l0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 11:
                return ((C0548l0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 12:
                return ((C0548l0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 13:
                return ((C0548l0) create((C10918w) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 14:
                return ((C0548l0) create((InterfaceC4077z) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 15:
                return ((C0548l0) create((InterfaceC4077z) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 16:
                return ((C0548l0) create((InterfaceC4390k) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 17:
                return ((C0548l0) create((InterfaceC4077z) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 18:
                return ((C0548l0) create((InterfaceC4390k) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 19:
                return ((C0548l0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 20:
                return ((C0548l0) create(obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 21:
                return ((C0548l0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 22:
                return ((C0548l0) create((C5797m0) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 23:
                return ((C0548l0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 24:
                return ((C0548l0) create((C6065k) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 25:
                return ((C0548l0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 26:
                return ((C0548l0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 27:
                return ((C0548l0) create((C6064j0) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 28:
                return ((C0548l0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            default:
                return ((C0548l0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:442:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:443:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v68, types: [kotlin.jvm.functions.Function2, su.h] */
    /* JADX WARN: Type inference failed for: r3v66, types: [kotlin.jvm.functions.Function2, su.h] */
    /* JADX WARN: Type inference failed for: r3v67, types: [kotlin.jvm.functions.Function2, su.h] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00a1 -> B:36:0x00a4). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:20:0x0046
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // su.AbstractC9527a
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instruction units count: 1952
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.C0548l0.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0548l0(Object obj, Object obj2, Continuation continuation, int i11) {
        super(2, continuation);
        this.f2166e = i11;
        this.f2168s = obj;
        this.f2165H = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0548l0(Object obj, Continuation continuation, int i11) {
        super(2, continuation);
        this.f2166e = i11;
        this.f2165H = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0548l0(Function2 function2, C6048d c6048d, Continuation continuation) {
        super(2, continuation);
        this.f2166e = 26;
        this.f2168s = (AbstractC9534h) function2;
        this.f2165H = c6048d;
    }
}
