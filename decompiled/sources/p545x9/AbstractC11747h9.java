package p545x9;

import com.samsung.android.ocr.AbstractC2834b;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import p409qy.InterfaceC8733c;
import p409qy.InterfaceC8734d;
import p463ty.C9925x;
import sy.InterfaceC9573k;

/* JADX INFO: renamed from: x9.h9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11747h9 {
    /* JADX INFO: renamed from: a */
    public static final void m21055a(InterfaceC8734d interfaceC8734d) {
        AbstractC6405j.m14278f(interfaceC8734d, "<this>");
        if ((interfaceC8734d instanceof C9925x ? (C9925x) interfaceC8734d : null) != null) {
            return;
        }
        throw new IllegalStateException(AbstractC2834b.m8498o(AbstractC6416u.f28156a, interfaceC8734d.getClass(), new StringBuilder("This serializer can be used only with Json format.Expected Encoder to be JsonEncoder, got ")));
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC9573k m21056b(InterfaceC8733c interfaceC8733c) {
        AbstractC6405j.m14278f(interfaceC8733c, "<this>");
        InterfaceC9573k interfaceC9573k = interfaceC8733c instanceof InterfaceC9573k ? (InterfaceC9573k) interfaceC8733c : null;
        if (interfaceC9573k != null) {
            return interfaceC9573k;
        }
        throw new IllegalStateException(AbstractC2834b.m8498o(AbstractC6416u.f28156a, interfaceC8733c.getClass(), new StringBuilder("This serializer can be used only with Json format.Expected Decoder to be JsonDecoder, got ")));
    }
}
