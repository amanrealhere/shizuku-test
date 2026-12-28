package p525wd;

import android.graphics.Rect;
import com.samsung.context.sdk.samsunganalytics.internal.sender.AbstractC3292a;
import java.util.AbstractList;
import java.util.List;
import p263kd.C6359a;
import p578y9.AbstractC12310ae;
import p578y9.C12671ug;

/* JADX INFO: renamed from: wd.b */
/* JADX INFO: loaded from: classes.dex */
public final class C11442b extends AbstractC3292a {

    /* JADX INFO: renamed from: e */
    public final AbstractList f44358e;

    /* JADX INFO: renamed from: f */
    public final float f44359f;

    public C11442b(C12671ug c12671ug, float f11) {
        super(c12671ug.f47088a, c12671ug.f47089b, c12671ug.f47090c, c12671ug.f47091d);
        this.f44358e = AbstractC12310ae.m21842a(c12671ug.f47092e, new C6359a(20));
        this.f44359f = f11;
    }

    public C11442b(String str, Rect rect, List list, String str2, AbstractList abstractList, float f11) {
        super(str, rect, list, str2);
        this.f44358e = abstractList;
        this.f44359f = f11;
    }
}
