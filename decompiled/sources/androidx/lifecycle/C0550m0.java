package androidx.lifecycle;

import android.graphics.Rect;
import android.view.ScrollCaptureSession;
import androidx.room.C0666o0;
import androidx.room.C0667o1;
import androidx.room.RoomDatabase;
import bt.C1202f;
import com.sec.spac.core.domain.model.PublicMetadata;
import com.sec.spac.core.domain.model.tuf.TufMetadataBundle;
import io.ktor.utils.p222io.C5743c0;
import io.ktor.utils.p222io.C5797m0;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.channels.spi.AbstractSelector;
import java.nio.charset.Charset;
import java.util.List;
import java.util.function.Consumer;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.C6415t;
import kotlinx.coroutines.CoroutineScope;
import my.C7414b;
import np.C7608l1;
import p008a7.C0138j0;
import p021ay.C0904m;
import p040c0.C1271d;
import p106dy.C4068q;
import p106dy.C4071t;
import p106dy.InterfaceC4077z;
import p108e0.C4120j;
import p108e0.C4143q1;
import p108e0.InterfaceC4102d;
import p131ey.EnumC4380g1;
import p131ey.InterfaceC4386i1;
import p131ey.InterfaceC4387j;
import p131ey.InterfaceC4390k;
import p131ey.InterfaceC4422v0;
import p160fy.AbstractC4912b;
import p182h2.ScrollCaptureCallbackC5276c;
import p292lp.C6800f;
import p292lp.C6815m0;
import p326nt.InterfaceC7650g;
import p382q0.C8386e2;
import p450t0.InterfaceC9679t0;
import p517w1.C10918w;
import p522w9.AbstractC11267qe;
import p578y9.AbstractC12417gd;
import ru.EnumC9174a;
import su.AbstractC9534h;
import t00.C9699a;
import us.C10404d;
import us.C10411k;
import us.InterfaceC10416p;
import ws.C11478h0;

/* JADX INFO: renamed from: androidx.lifecycle.m0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0550m0 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public Object f2169H;

    /* JADX INFO: renamed from: L */
    public Object f2170L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ Object f2171M;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f2172e;

    /* JADX INFO: renamed from: f */
    public int f2173f;

    /* JADX INFO: renamed from: s */
    public Object f2174s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0550m0(AbstractC0557q abstractC0557q, EnumC0555p enumC0555p, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.f2172e = 1;
        this.f2170L = abstractC0557q;
        this.f2171M = enumC0555p;
        this.f2174s = (AbstractC9534h) function2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [androidx.lifecycle.m0, su.c] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.io.Closeable] */
    /* JADX INFO: renamed from: i */
    private final Object m1507i(Object obj) throws IOException {
        AbstractSelector abstractSelectorOpenSelector;
        AbstractSelector abstractSelector;
        Throwable th2;
        AbstractSelector abstractSelector2;
        ?? r11;
        C10404d c10404d = (C10404d) this.f2171M;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f2173f;
        try {
            if (i11 == 0) {
                AbstractC11267qe.m20542b(obj);
                abstractSelectorOpenSelector = c10404d.f41653a.openSelector();
                if (abstractSelectorOpenSelector == null) {
                    throw new IllegalStateException("openSelector() = null");
                }
                c10404d.selectorRef = abstractSelectorOpenSelector;
                try {
                    C10411k c10411k = c10404d.f41658f;
                    this.f2169H = abstractSelectorOpenSelector;
                    this.f2174s = c10404d;
                    this.f2170L = abstractSelectorOpenSelector;
                    this.f2173f = 1;
                    if (C10404d.m19648a(c10404d, c10411k, abstractSelectorOpenSelector, this) == enumC9174a) {
                        return enumC9174a;
                    }
                    abstractSelector2 = abstractSelectorOpenSelector;
                    c10404d.closed = true;
                    c10404d.f41658f.m19665b();
                    c10404d.selectorRef = null;
                    C10404d.m19651l(abstractSelectorOpenSelector, null);
                    r11 = abstractSelector2;
                } catch (Throwable th3) {
                    abstractSelector = abstractSelectorOpenSelector;
                    th2 = th3;
                    this = abstractSelector;
                    c10404d.closed = true;
                    c10404d.f41658f.m19665b();
                    C10404d.m19651l(abstractSelector, th2);
                    c10404d.closed = true;
                    c10404d.f41658f.m19665b();
                    c10404d.selectorRef = null;
                    C10404d.m19651l(abstractSelector, null);
                    r11 = this;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractSelector abstractSelector3 = (AbstractSelector) this.f2170L;
                C10404d c10404d2 = (C10404d) this.f2174s;
                AbstractSelector abstractSelector4 = (AbstractSelector) this.f2169H;
                try {
                    AbstractC11267qe.m20542b(obj);
                    abstractSelectorOpenSelector = abstractSelector3;
                    c10404d = c10404d2;
                    abstractSelector2 = abstractSelector4;
                    c10404d.closed = true;
                    c10404d.f41658f.m19665b();
                    c10404d.selectorRef = null;
                    C10404d.m19651l(abstractSelectorOpenSelector, null);
                    r11 = abstractSelector2;
                } catch (Throwable th4) {
                    th2 = th4;
                    abstractSelector = abstractSelector3;
                    c10404d = c10404d2;
                    this = abstractSelector4;
                    try {
                        c10404d.closed = true;
                        c10404d.f41658f.m19665b();
                        C10404d.m19651l(abstractSelector, th2);
                        c10404d.closed = true;
                        c10404d.f41658f.m19665b();
                        c10404d.selectorRef = null;
                        C10404d.m19651l(abstractSelector, null);
                        r11 = this;
                    } catch (Throwable th5) {
                        c10404d.closed = true;
                        c10404d.f41658f.m19665b();
                        c10404d.selectorRef = null;
                        C10404d.m19651l(abstractSelector, null);
                        throw th5;
                    }
                }
            }
            while (true) {
                InterfaceC10416p interfaceC10416p = (InterfaceC10416p) c10404d.f41658f.m19667d();
                if (interfaceC10416p == null) {
                    AbstractC12417gd.m21935a(r11, null);
                    return Unit.f28134a;
                }
                C10404d.m19652r(interfaceC10416p, new C4071t("Failed to apply interest: selector closed"));
            }
        } catch (Throwable th6) {
            try {
                throw th6;
            } catch (Throwable th7) {
                AbstractC12417gd.m21935a(this, th6);
                throw th7;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [ey.v0, fy.b] */
    /* JADX WARN: Type inference failed for: r5v12, types: [ey.v0, fy.b] */
    /* JADX WARN: Type inference failed for: r9v2, types: [kotlin.jvm.functions.Function2, su.h] */
    /* JADX WARN: Type inference failed for: r9v4, types: [kotlin.jvm.functions.Function2, su.h] */
    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f2172e) {
            case 0:
                return new C0550m0((C7414b) this.f2171M, (Function2) this.f2170L, continuation);
            case 1:
                C0550m0 c0550m0 = new C0550m0((AbstractC0557q) this.f2170L, (EnumC0555p) this.f2171M, (Function2) this.f2174s, continuation);
                c0550m0.f2169H = obj;
                return c0550m0;
            case 2:
                C0550m0 c0550m1 = new C0550m0((RoomDatabase) this.f2174s, (C0904m) this.f2170L, (C0666o0) this.f2171M, continuation, 2);
                c0550m1.f2169H = obj;
                return c0550m1;
            case 3:
                C0550m0 c0550m2 = new C0550m0((C0667o1) this.f2174s, (int[]) this.f2170L, (String[]) this.f2171M, continuation, 3);
                c0550m2.f2169H = obj;
                return c0550m2;
            case 4:
                C0550m0 c0550m3 = new C0550m0((Charset) this.f2174s, (C1202f) this.f2170L, this.f2171M, continuation, 4);
                c0550m3.f2169H = obj;
                return c0550m3;
            case 5:
                return new C0550m0(this.f2169H, (C1271d) this.f2174s, (InterfaceC9679t0) this.f2170L, (InterfaceC9679t0) this.f2171M, continuation, 5);
            case 6:
                C0550m0 c0550m4 = new C0550m0((C4120j) this.f2174s, (C4143q1) this.f2170L, (InterfaceC4102d) this.f2171M, continuation, 6);
                c0550m4.f2169H = obj;
                return c0550m4;
            case 7:
                C0550m0 c0550m5 = new C0550m0((C10918w) this.f2174s, (Function3) this.f2170L, (C8386e2) this.f2171M, continuation, 7);
                c0550m5.f2169H = obj;
                return c0550m5;
            case 8:
                C0550m0 c0550m6 = new C0550m0((C6415t) this.f2170L, (InterfaceC4390k) this.f2171M, continuation, 8);
                c0550m6.f2174s = obj;
                return c0550m6;
            case 9:
                C0550m0 c0550m7 = new C0550m0((InterfaceC4387j) this.f2174s, (InterfaceC4422v0) this.f2170L, this.f2171M, continuation);
                c0550m7.f2169H = obj;
                return c0550m7;
            case 10:
                return new C0550m0((InterfaceC4386i1) this.f2169H, (InterfaceC4387j) this.f2174s, (InterfaceC4422v0) this.f2170L, this.f2171M, continuation);
            case 11:
                return new C0550m0((ScrollCaptureCallbackC5276c) this.f2169H, (ScrollCaptureSession) this.f2174s, (Rect) this.f2170L, (Consumer) this.f2171M, continuation, 11);
            case 12:
                return new C0550m0((C5743c0) this.f2174s, (Charset) this.f2170L, (StringBuilder) this.f2171M, continuation, 12);
            case 13:
                C0550m0 c0550m8 = new C0550m0((InterfaceC7650g) this.f2170L, (InputStream) this.f2171M, continuation, 13);
                c0550m8.f2174s = obj;
                return c0550m8;
            case 14:
                return new C0550m0((C6800f) this.f2174s, (C9699a) this.f2170L, (C0138j0) this.f2171M, continuation, 14);
            case 15:
                return new C0550m0((C6815m0) this.f2169H, (PublicMetadata) this.f2174s, (byte[]) this.f2170L, (byte[]) this.f2171M, continuation, 15);
            case 16:
                C0550m0 c0550m9 = new C0550m0((TufMetadataBundle) this.f2174s, (C7608l1) this.f2170L, (List) this.f2171M, continuation, 16);
                c0550m9.f2169H = obj;
                return c0550m9;
            case 17:
                return new C0550m0((C10404d) this.f2171M, continuation, 17);
            default:
                C0550m0 c0550m10 = new C0550m0((C11478h0) this.f2171M, continuation, 18);
                c0550m10.f2170L = obj;
                return c0550m10;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f2172e) {
            case 0:
                return ((C0550m0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 1:
                return ((C0550m0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 2:
                return ((C0550m0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 3:
                return ((C0550m0) create((InterfaceC4390k) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 4:
                return ((C0550m0) create((OutputStream) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 5:
                return ((C0550m0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 6:
                return ((C0550m0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 7:
                return ((C0550m0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 8:
                return ((C0550m0) create(new C4068q(((C4068q) obj).f20957a), (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 9:
                return ((C0550m0) create((EnumC4380g1) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 10:
                return ((C0550m0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 11:
                return ((C0550m0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 12:
                return ((C0550m0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 13:
                return ((C0550m0) create((C5797m0) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 14:
                return ((C0550m0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 15:
                return ((C0550m0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 16:
                return ((C0550m0) create((String) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 17:
                return ((C0550m0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            default:
                return ((C0550m0) create((InterfaceC4077z) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:140:0x02c5 A[Catch: Exception -> 0x0244, w1 -> 0x02fe, TryCatch #3 {w1 -> 0x02fe, blocks: (B:157:0x0300, B:138:0x02bd, B:140:0x02c5, B:142:0x02d3, B:146:0x02dc, B:149:0x02e3, B:158:0x030f, B:159:0x0316, B:126:0x025d, B:128:0x027a, B:133:0x0287, B:134:0x028c, B:135:0x028e), top: B:449:0x025d }] */
    /* JADX WARN: Code duplicated, block: B:151:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:158:0x030f A[Catch: Exception -> 0x0244, w1 -> 0x02fe, TryCatch #3 {w1 -> 0x02fe, blocks: (B:157:0x0300, B:138:0x02bd, B:140:0x02c5, B:142:0x02d3, B:146:0x02dc, B:149:0x02e3, B:158:0x030f, B:159:0x0316, B:126:0x025d, B:128:0x027a, B:133:0x0287, B:134:0x028c, B:135:0x028e), top: B:449:0x025d }] */
    /* JADX WARN: Code duplicated, block: B:21:0x006e  */
    /* JADX WARN: Code duplicated, block: B:23:0x0082  */
    /* JADX WARN: Code duplicated, block: B:24:0x008f  */
    /* JADX WARN: Code duplicated, block: B:26:0x0095  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:34:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:65:0x0159 A[PHI: r2 r4 r16
      0x0159: PHI (r2v65 dy.z) = (r2v63 dy.z), (r2v68 dy.z) binds: [B:39:0x00e3, B:64:0x0158] A[DONT_GENERATE, DONT_INLINE]
      0x0159: PHI (r4v38 lt.d) = (r4v37 lt.d), (r4v39 lt.d) binds: [B:39:0x00e3, B:64:0x0158] A[DONT_GENERATE, DONT_INLINE]
      0x0159: PHI (r16v9 kotlin.coroutines.Continuation) = (r9v31 kotlin.coroutines.Continuation), (r16v10 kotlin.coroutines.Continuation) binds: [B:39:0x00e3, B:64:0x0158] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:71:0x016e  */
    /* JADX WARN: Code duplicated, block: B:73:0x0176  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v54, types: [ey.k, ey.v0, fy.b] */
    /* JADX WARN: Type inference failed for: r0v59, types: [ey.j] */
    /* JADX WARN: Type inference failed for: r16v1, types: [kotlin.jvm.functions.Function2, su.h] */
    /* JADX WARN: Type inference failed for: r16v5, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v26, types: [qu.d] */
    /* JADX WARN: Type inference failed for: r2v27, types: [ey.j] */
    /* JADX WARN: Type inference failed for: r3v30, types: [ey.k, ey.v0, fy.b] */
    /* JADX WARN: Type inference failed for: r9v36 */
    /* JADX WARN: Type inference failed for: r9v37, types: [ws.n0] */
    /* JADX WARN: Type inference failed for: r9v53 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0067 -> B:19:0x0068). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00e3 -> B:65:0x0159). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x0149 -> B:60:0x014e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // su.AbstractC9527a
    public final java.lang.Object invokeSuspend(java.lang.Object r27) {
        /*
            Method dump skipped, instruction units count: 2128
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.C0550m0.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0550m0(InterfaceC4387j interfaceC4387j, InterfaceC4422v0 interfaceC4422v0, Object obj, Continuation continuation) {
        super(2, continuation);
        this.f2172e = 9;
        this.f2174s = interfaceC4387j;
        this.f2170L = (AbstractC4912b) interfaceC4422v0;
        this.f2171M = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0550m0(InterfaceC4386i1 interfaceC4386i1, InterfaceC4387j interfaceC4387j, InterfaceC4422v0 interfaceC4422v0, Object obj, Continuation continuation) {
        super(2, continuation);
        this.f2172e = 10;
        this.f2169H = interfaceC4386i1;
        this.f2174s = interfaceC4387j;
        this.f2170L = (AbstractC4912b) interfaceC4422v0;
        this.f2171M = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0550m0(Object obj, Object obj2, Object obj3, Object obj4, Continuation continuation, int i11) {
        super(2, continuation);
        this.f2172e = i11;
        this.f2169H = obj;
        this.f2174s = obj2;
        this.f2170L = obj3;
        this.f2171M = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0550m0(Object obj, Object obj2, Object obj3, Continuation continuation, int i11) {
        super(2, continuation);
        this.f2172e = i11;
        this.f2174s = obj;
        this.f2170L = obj2;
        this.f2171M = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0550m0(Object obj, Object obj2, Continuation continuation, int i11) {
        super(2, continuation);
        this.f2172e = i11;
        this.f2170L = obj;
        this.f2171M = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0550m0(CoroutineScope coroutineScope, Continuation continuation, int i11) {
        super(2, continuation);
        this.f2172e = i11;
        this.f2171M = coroutineScope;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0550m0(C7414b c7414b, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.f2172e = 0;
        this.f2171M = c7414b;
        this.f2170L = (AbstractC9534h) function2;
    }
}
