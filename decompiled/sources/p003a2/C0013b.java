package p003a2;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6403h;
import p104dv.AbstractC4040a;

/* JADX INFO: renamed from: a2.b */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0013b extends AbstractC6403h implements Function2 {

    /* JADX INFO: renamed from: a */
    public static final C0013b f42a = new C0013b(2, AbstractC4040a.class, "max", "max(II)I", 1);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return Integer.valueOf(Math.max(((Number) obj).intValue(), ((Number) obj2).intValue()));
    }
}
