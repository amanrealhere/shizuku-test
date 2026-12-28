package p003a2;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6403h;
import p104dv.AbstractC4040a;

/* JADX INFO: renamed from: a2.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0010a extends AbstractC6403h implements Function2 {

    /* JADX INFO: renamed from: a */
    public static final C0010a f34a = new C0010a(2, AbstractC4040a.class, "min", "min(II)I", 1);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return Integer.valueOf(Math.min(((Number) obj).intValue(), ((Number) obj2).intValue()));
    }
}
