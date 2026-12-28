package p330ny;

import com.samsung.android.ocr.AbstractC2834b;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;

/* JADX INFO: renamed from: ny.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C7697b extends C7703h {

    /* JADX INFO: renamed from: a */
    public final List f32176a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7697b(List missingFields, String str, C7697b c7697b) {
        super(str, c7697b);
        AbstractC6405j.m14278f(missingFields, "missingFields");
        this.f32176a = missingFields;
    }

    public C7697b(String str) {
        this(AbstractC7333p.m15779i(str), AbstractC2834b.m8493j("Field '", str, "' is required, but it was missing"), null);
    }
}
