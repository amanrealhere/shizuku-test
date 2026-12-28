package p160fy;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;
import p131ey.InterfaceC4387j;
import p131ey.InterfaceC4390k;
import su.AbstractC9534h;

/* JADX INFO: renamed from: fy.q */
/* JADX INFO: loaded from: classes2.dex */
public final class C4927q extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public int f23401H;

    /* JADX INFO: renamed from: L */
    public int f23402L;

    /* JADX INFO: renamed from: M */
    public /* synthetic */ Object f23403M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ InterfaceC4387j[] f23404Q;

    /* JADX INFO: renamed from: X */
    public final /* synthetic */ Function0 f23405X;

    /* JADX INFO: renamed from: Y */
    public final /* synthetic */ AbstractC9534h f23406Y;

    /* JADX INFO: renamed from: Z */
    public final /* synthetic */ InterfaceC4390k f23407Z;

    /* JADX INFO: renamed from: e */
    public Channel f23408e;

    /* JADX INFO: renamed from: f */
    public byte[] f23409f;

    /* JADX INFO: renamed from: s */
    public int f23410s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C4927q(InterfaceC4387j[] interfaceC4387jArr, Function0 function0, Function3 function3, InterfaceC4390k interfaceC4390k, Continuation continuation) {
        super(2, continuation);
        this.f23404Q = interfaceC4387jArr;
        this.f23405X = function0;
        this.f23406Y = (AbstractC9534h) function3;
        this.f23407Z = interfaceC4390k;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [kotlin.jvm.functions.Function3, su.h] */
    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        C4927q c4927q = new C4927q(this.f23404Q, this.f23405X, this.f23406Y, this.f23407Z, continuation);
        c4927q.f23403M = obj;
        return c4927q;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C4927q) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c2 A[DONT_INVERT, EDGE_INSN: B:33:0x00c2->B:19:0x0083 BREAK  A[LOOP:0: B:26:0x00a3->B:44:?]] */
    /* JADX WARN: Code duplicated, block: B:34:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:? A[LOOP:0: B:26:0x00a3->B:44:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r14v4, types: [kotlin.jvm.functions.Function3, su.h] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00e2 -> B:19:0x0083). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00fa -> B:19:0x0083). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:36:0x00d2
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // su.AbstractC9527a
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instruction units count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p160fy.C4927q.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
