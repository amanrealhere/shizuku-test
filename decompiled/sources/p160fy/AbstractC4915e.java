package p160fy;

import androidx.lifecycle.C0548l0;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.google.protobuf.EnumC1814f0;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import mu.AbstractC7332o;
import p008a7.C0154r0;
import p021ay.AbstractC0878d0;
import p106dy.C4076y;
import p106dy.EnumC4052c;
import p106dy.InterfaceC4051b0;
import p106dy.InterfaceC4077z;
import p131ey.InterfaceC4387j;
import p131ey.InterfaceC4390k;
import p405qu.C8703g;
import p474u9.AbstractC10326z6;
import q00.AbstractC8471a;
import ru.EnumC9174a;

/* JADX INFO: renamed from: fy.e */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4915e implements InterfaceC4929s {

    /* JADX INFO: renamed from: a */
    public final CoroutineContext f23367a;

    /* JADX INFO: renamed from: b */
    public final int f23368b;

    /* JADX INFO: renamed from: c */
    public final EnumC4052c f23369c;

    public AbstractC4915e(CoroutineContext coroutineContext, int i11, EnumC4052c enumC4052c) {
        this.f23367a = coroutineContext;
        this.f23368b = i11;
        this.f23369c = enumC4052c;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0015  */
    @Override // p160fy.InterfaceC4929s
    /* JADX INFO: renamed from: b */
    public final InterfaceC4387j mo11819b(CoroutineContext coroutineContext, int i11, EnumC4052c enumC4052c) {
        CoroutineContext coroutineContext2 = this.f23367a;
        CoroutineContext coroutineContextMo2091j = coroutineContext.mo2091j(coroutineContext2);
        EnumC4052c enumC4052c2 = EnumC4052c.SUSPEND;
        EnumC4052c enumC4052c3 = this.f23369c;
        int i12 = this.f23368b;
        if (enumC4052c == enumC4052c2) {
            if (i12 != -3) {
                if (i11 == -3) {
                    i11 = i12;
                } else if (i12 != -2) {
                    if (i11 == -2) {
                        i11 = i12;
                    } else {
                        i11 += i12;
                        if (i11 < 0) {
                            i11 = EnumC1814f0.EDITION_MAX_VALUE;
                        }
                    }
                }
            }
            enumC4052c = enumC4052c3;
        }
        return (AbstractC6405j.m14274b(coroutineContextMo2091j, coroutineContext2) && i11 == i12 && enumC4052c == enumC4052c3) ? this : mo11814i(coroutineContextMo2091j, i11, enumC4052c);
    }

    @Override // p131ey.InterfaceC4387j
    /* JADX INFO: renamed from: c */
    public Object mo2086c(InterfaceC4390k interfaceC4390k, Continuation continuation) {
        Object objM2372n = AbstractC0878d0.m2372n(new C0154r0(interfaceC4390k, this, (Continuation) null, 19), continuation);
        return objM2372n == EnumC9174a.COROUTINE_SUSPENDED ? objM2372n : Unit.f28134a;
    }

    /* JADX INFO: renamed from: f */
    public String mo11815f() {
        return null;
    }

    /* JADX INFO: renamed from: h */
    public abstract Object mo11813h(InterfaceC4077z interfaceC4077z, Continuation continuation);

    /* JADX INFO: renamed from: i */
    public abstract AbstractC4915e mo11814i(CoroutineContext coroutineContext, int i11, EnumC4052c enumC4052c);

    /* JADX INFO: renamed from: j */
    public InterfaceC4387j mo11816j() {
        return null;
    }

    /* JADX INFO: renamed from: k */
    public InterfaceC4051b0 mo11817k(CoroutineScope coroutineScope) {
        int i11 = this.f23368b;
        if (i11 == -3) {
            i11 = -2;
        }
        CoroutineStart coroutineStart = CoroutineStart.ATOMIC;
        Function2 c0548l0 = new C0548l0(this, (Continuation) null, 17);
        C4076y c4076y = new C4076y(AbstractC0878d0.m2346D(coroutineScope, this.f23367a), AbstractC10326z6.m19579a(i11, 4, this.f23369c), true, true);
        c4076y.m2331s0(coroutineStart, c4076y, c0548l0);
        return c4076y;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        String strMo11815f = mo11815f();
        if (strMo11815f != null) {
            arrayList.add(strMo11815f);
        }
        C8703g c8703g = C8703g.f36530a;
        CoroutineContext coroutineContext = this.f23367a;
        if (coroutineContext != c8703g) {
            arrayList.add("context=" + coroutineContext);
        }
        int i11 = this.f23368b;
        if (i11 != -3) {
            arrayList.add("capacity=" + i11);
        }
        EnumC4052c enumC4052c = EnumC4052c.SUSPEND;
        EnumC4052c enumC4052c2 = this.f23369c;
        if (enumC4052c2 != enumC4052c) {
            arrayList.add("onBufferOverflow=" + enumC4052c2);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getSimpleName());
        sb2.append('[');
        return AbstractC8471a.m17550k(sb2, AbstractC7332o.m15727O(arrayList, ArcCommonLog.TAG_COMMA, null, null, null, 62), ']');
    }
}
