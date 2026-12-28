package p077ct;

import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6406k;
import p474u9.AbstractC10305x5;

/* JADX INFO: renamed from: ct.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C3545f extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: c */
    public static final C3545f f19354c;

    /* JADX INFO: renamed from: d */
    public static final C3545f f19355d;

    /* JADX INFO: renamed from: e */
    public static final C3545f f19356e;

    /* JADX INFO: renamed from: f */
    public static final C3545f f19357f;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f19358b;

    static {
        int i11 = 1;
        f19354c = new C3545f(i11, 0);
        f19355d = new C3545f(i11, 1);
        f19356e = new C3545f(i11, 2);
        f19357f = new C3545f(i11, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3545f(int i11, int i12) {
        super(i11);
        this.f19358b = i12;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f19358b) {
            case 0:
                Map.Entry $receiver = (Map.Entry) obj;
                AbstractC6405j.m14278f($receiver, "$this$$receiver");
                return new C3554o(((C3547h) $receiver.getKey()).f19360a, $receiver.getValue());
            case 1:
                Map.Entry $receiver2 = (Map.Entry) obj;
                AbstractC6405j.m14278f($receiver2, "$this$$receiver");
                return new C3554o(AbstractC10305x5.m19559a((String) $receiver2.getKey()), $receiver2.getValue());
            case 2:
                C3547h $receiver3 = (C3547h) obj;
                AbstractC6405j.m14278f($receiver3, "$this$$receiver");
                return $receiver3.f19360a;
            default:
                String $receiver4 = (String) obj;
                AbstractC6405j.m14278f($receiver4, "$this$$receiver");
                return AbstractC10305x5.m19559a($receiver4);
        }
    }
}
