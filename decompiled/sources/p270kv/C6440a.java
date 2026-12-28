package p270kv;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6403h;
import kotlin.jvm.internal.AbstractC6405j;
import p202hx.C5511v;
import pw.C8291b0;

/* JADX INFO: renamed from: kv.a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C6440a extends AbstractC6403h implements Function2 {

    /* JADX INFO: renamed from: a */
    public static final C6440a f28222a = new C6440a(2, C5511v.class, "loadFunction", "loadFunction(Lorg/jetbrains/kotlin/metadata/ProtoBuf$Function;)Lorg/jetbrains/kotlin/descriptors/SimpleFunctionDescriptor;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C5511v p3 = (C5511v) obj;
        C8291b0 p11 = (C8291b0) obj2;
        AbstractC6405j.m14278f(p3, "p0");
        AbstractC6405j.m14278f(p11, "p1");
        return p3.m13040f(p11);
    }
}
