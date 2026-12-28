package androidx.room;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import p605z5.C13007j;
import su.AbstractC9534h;

/* JADX INFO: renamed from: androidx.room.n1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0664n1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public int f3244H;

    /* JADX INFO: renamed from: L */
    public int f3245L;

    /* JADX INFO: renamed from: M */
    public int f3246M;

    /* JADX INFO: renamed from: Q */
    public int f3247Q;

    /* JADX INFO: renamed from: X */
    public final /* synthetic */ EnumC0680v[] f3248X;

    /* JADX INFO: renamed from: Y */
    public final /* synthetic */ C0667o1 f3249Y;

    /* JADX INFO: renamed from: Z */
    public final /* synthetic */ InterfaceC0631c1 f3250Z;

    /* JADX INFO: renamed from: e */
    public EnumC0680v[] f3251e;

    /* JADX INFO: renamed from: f */
    public C0667o1 f3252f;

    /* JADX INFO: renamed from: s */
    public InterfaceC0631c1 f3253s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0664n1(EnumC0680v[] enumC0680vArr, C0667o1 c0667o1, InterfaceC0631c1 interfaceC0631c1, Continuation continuation) {
        super(2, continuation);
        this.f3248X = enumC0680vArr;
        this.f3249Y = c0667o1;
        this.f3250Z = interfaceC0631c1;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new C0664n1(this.f3248X, this.f3249Y, this.f3250Z, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0664n1) create((C13007j) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0034  */
    /* JADX WARN: Code duplicated, block: B:26:0x007b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x007b -> B:27:0x007c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // su.AbstractC9527a
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            ru.a r0 = ru.EnumC9174a.COROUTINE_SUSPENDED
            int r1 = r11.f3247Q
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L24
            if (r1 == r3) goto Lc
            if (r1 != r2) goto L1c
        Lc:
            int r1 = r11.f3246M
            int r4 = r11.f3245L
            int r5 = r11.f3244H
            androidx.room.c1 r6 = r11.f3253s
            androidx.room.o1 r7 = r11.f3252f
            androidx.room.v[] r8 = r11.f3251e
            p522w9.AbstractC11267qe.m20542b(r12)
            goto L5d
        L1c:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L24:
            p522w9.AbstractC11267qe.m20542b(r12)
            androidx.room.v[] r12 = r11.f3248X
            int r1 = r12.length
            r4 = 0
            androidx.room.o1 r5 = r11.f3249Y
            androidx.room.c1 r6 = r11.f3250Z
            r8 = r12
            r12 = r4
            r7 = r5
        L32:
            if (r4 >= r1) goto L7e
            r5 = r8[r4]
            int r9 = r12 + 1
            int[] r10 = androidx.room.AbstractC0661m1.f3236a
            int r5 = r5.ordinal()
            r5 = r10[r5]
            if (r5 == r3) goto L7b
            if (r5 == r2) goto L66
            r10 = 3
            if (r5 != r10) goto L5f
            r11.f3251e = r8
            r11.f3252f = r7
            r11.f3253s = r6
            r11.f3244H = r9
            r11.f3245L = r4
            r11.f3246M = r1
            r11.f3247Q = r2
            java.lang.Object r12 = androidx.room.C0667o1.m2082d(r7, r6, r12, r11)
            if (r12 != r0) goto L5c
            goto L7a
        L5c:
            r5 = r9
        L5d:
            r12 = r5
            goto L7c
        L5f:
            androidx.fragment.app.e0 r11 = new androidx.fragment.app.e0
            r12 = 7
            r11.<init>(r12)
            throw r11
        L66:
            r11.f3251e = r8
            r11.f3252f = r7
            r11.f3253s = r6
            r11.f3244H = r9
            r11.f3245L = r4
            r11.f3246M = r1
            r11.f3247Q = r3
            java.lang.Object r12 = androidx.room.C0667o1.m2081c(r7, r6, r12, r11)
            if (r12 != r0) goto L5c
        L7a:
            return r0
        L7b:
            r12 = r9
        L7c:
            int r4 = r4 + r3
            goto L32
        L7e:
            kotlin.Unit r11 = kotlin.Unit.f28134a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.C0664n1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
