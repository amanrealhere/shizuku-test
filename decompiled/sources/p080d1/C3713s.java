package p080d1;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6406k;

/* JADX INFO: renamed from: d1.s */
/* JADX INFO: loaded from: classes.dex */
public final class C3713s extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f19871b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Collection f19872c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3713s(int i11, Collection collection) {
        super(1);
        this.f19871b = i11;
        this.f19872c = collection;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f19871b) {
            case 0:
                return Boolean.valueOf(((List) obj).retainAll(this.f19872c));
            case 1:
                return Boolean.valueOf(this.f19872c.contains(obj));
            default:
                return Boolean.valueOf(this.f19872c.contains(obj));
        }
    }
}
