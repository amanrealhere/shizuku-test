package androidx.room;

import com.sec.spac.core.data.local.p075db.model.FPTModel;
import com.sec.spac.core.domain.model.Policies;
import com.sec.spac.core.domain.model.tuf.TufBootstrapResult;
import ec.C4223b;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.C6415t;
import np.C7586e0;
import np.C7608l1;
import p004a3.C0080h;
import p046c6.C1566f;
import p131ey.InterfaceC4390k;
import p160fy.AbstractC4913c;
import p233j4.AbstractC6047c1;
import p233j4.C6040a0;
import p233j4.C6084t0;
import p233j4.C6093y;
import p233j4.InterfaceC6062i0;
import p233j4.InterfaceC6088v0;
import p522w9.AbstractC11267qe;
import p522w9.AbstractC11283rb;
import p578y9.AbstractC12417gd;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: androidx.room.n0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0663n0 extends AbstractC9534h implements Function1 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ Object f3240H;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f3241e;

    /* JADX INFO: renamed from: f */
    public int f3242f;

    /* JADX INFO: renamed from: s */
    public Object f3243s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0663n0(RoomDatabase roomDatabase, Continuation continuation, Function1 function1) {
        super(1, continuation);
        this.f3241e = 0;
        this.f3243s = roomDatabase;
        this.f3240H = (AbstractC9534h) function1;
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [kotlin.jvm.functions.Function1, su.h] */
    @Override // su.AbstractC9527a
    public final Continuation create(Continuation continuation) {
        switch (this.f3241e) {
            case 0:
                return new C0663n0((RoomDatabase) this.f3243s, continuation, (Function1) this.f3240H);
            case 1:
                return new C0663n0((RoomDatabase) this.f3243s, (Function1) this.f3240H, continuation, 1);
            case 2:
                return new C0663n0((C0080h) this.f3243s, (FPTModel) this.f3240H, continuation, 2);
            case 3:
                return new C0663n0((InterfaceC4390k) this.f3243s, (C6415t) this.f3240H, continuation, 3);
            case 4:
                return new C0663n0((C6093y) this.f3240H, continuation, 4);
            case 5:
                return new C0663n0((C6040a0) this.f3240H, continuation, 5);
            case 6:
                return new C0663n0((C7586e0) this.f3243s, (Policies) this.f3240H, continuation, 6);
            default:
                return new C0663n0((C7608l1) this.f3243s, (Policies) this.f3240H, continuation, 7);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.f3241e) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
        }
        return ((C0663n0) create(continuation)).invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v6, types: [int] */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v2, types: [kotlin.jvm.functions.Function1, su.h] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) throws Exception {
        Throwable th2;
        AbstractC6047c1 c6084t0;
        Throwable th3;
        FileInputStream fileInputStream;
        switch (this.f3241e) {
            case 0:
                RoomDatabase roomDatabase = (RoomDatabase) this.f3243s;
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i11 = this.f3242f;
                try {
                    if (i11 == 0) {
                        AbstractC11267qe.m20542b(obj);
                        roomDatabase.beginTransaction();
                        ?? r11 = (AbstractC9534h) this.f3240H;
                        this.f3242f = 1;
                        obj = r11.invoke(this);
                        if (obj == enumC9174a) {
                            return enumC9174a;
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC11267qe.m20542b(obj);
                    }
                    roomDatabase.setTransactionSuccessful();
                    roomDatabase.endTransaction();
                    return obj;
                } catch (Throwable th4) {
                    roomDatabase.endTransaction();
                    throw th4;
                }
            case 1:
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                int i12 = this.f3242f;
                if (i12 != 0) {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    return obj;
                }
                AbstractC11267qe.m20542b(obj);
                RoomDatabase roomDatabase2 = (RoomDatabase) this.f3243s;
                C1566f c1566f = new C1566f(roomDatabase2, null, (Function1) this.f3240H, 0);
                this.f3242f = 1;
                Object objUseConnection = roomDatabase2.useConnection(false, c1566f, this);
                return objUseConnection == enumC9174a2 ? enumC9174a2 : objUseConnection;
            case 2:
                C0080h c0080h = (C0080h) this.f3243s;
                EnumC9174a enumC9174a3 = EnumC9174a.COROUTINE_SUSPENDED;
                int i13 = this.f3242f;
                if (i13 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    this.f3242f = 1;
                    if (c0080h.m282q(this) != enumC9174a3) {
                    }
                    return enumC9174a3;
                }
                if (i13 != 1) {
                    if (i13 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    return obj;
                }
                AbstractC11267qe.m20542b(obj);
                FPTModel fPTModel = (FPTModel) this.f3240H;
                this.f3242f = 2;
                Object objM281p = c0080h.m281p(fPTModel, this);
                if (objM281p != enumC9174a3) {
                    return objM281p;
                }
                return enumC9174a3;
            case 3:
                C6415t c6415t = (C6415t) this.f3240H;
                EnumC9174a enumC9174a4 = EnumC9174a.COROUTINE_SUSPENDED;
                int i14 = this.f3242f;
                if (i14 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    InterfaceC4390k interfaceC4390k = (InterfaceC4390k) this.f3243s;
                    C4223b c4223b = AbstractC4913c.f23364b;
                    Object obj2 = c6415t.f28155a;
                    if (obj2 == c4223b) {
                        obj2 = null;
                    }
                    this.f3242f = 1;
                    if (interfaceC4390k.mo2071h(obj2, this) == enumC9174a4) {
                        return enumC9174a4;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                }
                c6415t.f28155a = null;
                return Unit.f28134a;
            case 4:
                C6093y c6093y = (C6093y) this.f3240H;
                EnumC9174a enumC9174a5 = EnumC9174a.COROUTINE_SUSPENDED;
                int i15 = this.f3242f;
                try {
                    if (i15 == 0) {
                        AbstractC11267qe.m20542b(obj);
                        this.f3242f = 1;
                        obj = C6093y.m13870g(c6093y, true, this);
                        if (obj == enumC9174a5) {
                            return enumC9174a5;
                        }
                    } else {
                        if (i15 != 1) {
                            if (i15 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            th2 = (Throwable) this.f3243s;
                            AbstractC11267qe.m20542b(obj);
                            c6084t0 = new C6084t0(th2, ((Number) obj).intValue());
                            return new Pair(c6084t0, Boolean.TRUE);
                        }
                        AbstractC11267qe.m20542b(obj);
                    }
                    c6084t0 = (AbstractC6047c1) obj;
                    break;
                } catch (Throwable th5) {
                    InterfaceC6062i0 interfaceC6062i0M13871h = c6093y.m13871h();
                    this.f3243s = th5;
                    this.f3242f = 2;
                    Object objMo13854d = interfaceC6062i0M13871h.mo13854d(this);
                    if (objMo13854d == enumC9174a5) {
                        return enumC9174a5;
                    }
                    obj = objMo13854d;
                    th2 = th5;
                }
                return new Pair(c6084t0, Boolean.TRUE);
            case 5:
                C6040a0 c6040a0 = (C6040a0) this.f3240H;
                EnumC9174a enumC9174a6 = EnumC9174a.COROUTINE_SUSPENDED;
                ?? r5 = this.f3242f;
                try {
                    try {
                        try {
                            if (r5 == 0) {
                                AbstractC11267qe.m20542b(obj);
                                FileInputStream fileInputStream2 = new FileInputStream(c6040a0.f26982a);
                                InterfaceC6088v0 interfaceC6088v0 = c6040a0.f26983b;
                                this.f3243s = fileInputStream2;
                                this.f3242f = 1;
                                obj = interfaceC6088v0.mo6274b(fileInputStream2);
                                r5 = fileInputStream2;
                                if (obj == enumC9174a6) {
                                    return enumC9174a6;
                                }
                            } else {
                                if (r5 != 1) {
                                    if (r5 != 2) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    fileInputStream = (FileInputStream) this.f3243s;
                                    try {
                                        AbstractC11267qe.m20542b(obj);
                                        AbstractC12417gd.m21935a(fileInputStream, null);
                                        return obj;
                                    } catch (Throwable th6) {
                                        th3 = th6;
                                        try {
                                            throw th3;
                                        } catch (Throwable th7) {
                                            AbstractC12417gd.m21935a(fileInputStream, th3);
                                            throw th7;
                                        }
                                    }
                                }
                                FileInputStream fileInputStream3 = (FileInputStream) this.f3243s;
                                AbstractC11267qe.m20542b(obj);
                                r5 = fileInputStream3;
                            }
                            AbstractC12417gd.m21935a(r5, null);
                            break;
                        } catch (Throwable th8) {
                            try {
                                throw th8;
                            } catch (Throwable th9) {
                                AbstractC12417gd.m21935a(r5, th8);
                                throw th9;
                            }
                        }
                    } catch (FileNotFoundException unused) {
                        File file = c6040a0.f26982a;
                        InterfaceC6088v0 interfaceC6088v1 = c6040a0.f26983b;
                        if (!file.exists()) {
                            return interfaceC6088v1.mo6273a();
                        }
                        FileInputStream fileInputStream4 = new FileInputStream(c6040a0.f26982a);
                        try {
                            this.f3243s = fileInputStream4;
                            this.f3242f = 2;
                            Object objMo6274b = interfaceC6088v1.mo6274b(fileInputStream4);
                            if (objMo6274b == enumC9174a6) {
                                return enumC9174a6;
                            }
                            obj = objMo6274b;
                            fileInputStream = fileInputStream4;
                            AbstractC12417gd.m21935a(fileInputStream, null);
                            return obj;
                        } catch (Throwable th10) {
                            th3 = th10;
                            fileInputStream = fileInputStream4;
                            throw th3;
                        }
                    }
                    return obj;
                } catch (Exception e2) {
                    if (e2 instanceof FileNotFoundException) {
                        throw AbstractC11283rb.m20546a(c6040a0.f26982a.getParent(), (FileNotFoundException) e2);
                    }
                    throw e2;
                }
            case 6:
                EnumC9174a enumC9174a7 = EnumC9174a.COROUTINE_SUSPENDED;
                int i16 = this.f3242f;
                if (i16 != 0) {
                    if (i16 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    return obj;
                }
                AbstractC11267qe.m20542b(obj);
                C7586e0 c7586e0 = (C7586e0) this.f3243s;
                Policies policies = (Policies) this.f3240H;
                this.f3242f = 1;
                Object objM16106d = C7586e0.m16106d(c7586e0, policies, this);
                return objM16106d == enumC9174a7 ? enumC9174a7 : objM16106d;
            default:
                EnumC9174a enumC9174a8 = EnumC9174a.COROUTINE_SUSPENDED;
                int i17 = this.f3242f;
                if (i17 != 0) {
                    if (i17 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    return obj;
                }
                AbstractC11267qe.m20542b(obj);
                C7608l1 c7608l1 = (C7608l1) this.f3243s;
                Policies policies2 = (Policies) this.f3240H;
                this.f3242f = 1;
                TufBootstrapResult tufBootstrapResultM16126k = c7608l1.m16126k(policies2);
                return tufBootstrapResultM16126k == enumC9174a8 ? enumC9174a8 : tufBootstrapResultM16126k;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0663n0(Object obj, Object obj2, Continuation continuation, int i11) {
        super(1, continuation);
        this.f3241e = i11;
        this.f3243s = obj;
        this.f3240H = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0663n0(Object obj, Continuation continuation, int i11) {
        super(1, continuation);
        this.f3241e = i11;
        this.f3240H = obj;
    }
}
