package p355os;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6406k;

/* JADX INFO: renamed from: os.q */
/* JADX INFO: loaded from: classes2.dex */
public final class C7993q extends AbstractC6406k implements Function0 {

    /* JADX INFO: renamed from: c */
    public static final C7993q f33898c;

    /* JADX INFO: renamed from: d */
    public static final C7993q f33899d;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f33900b;

    static {
        int i11 = 0;
        f33898c = new C7993q(i11, 0);
        f33899d = new C7993q(i11, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7993q(int i11, int i12) {
        super(i11);
        this.f33900b = i12;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f33900b) {
            case 0:
                break;
        }
        return new ArrayList();
    }
}
