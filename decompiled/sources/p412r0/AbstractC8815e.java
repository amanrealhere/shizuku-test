package p412r0;

import com.samsung.android.ocr.MOCRLang;
import p040c0.AbstractC1315z;
import p040c0.C1302s0;
import p040c0.C1307v;

/* JADX INFO: renamed from: r0.e */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8815e {

    /* JADX INFO: renamed from: a */
    public static final C1302s0 f36760a;

    /* JADX INFO: renamed from: b */
    public static final C1302s0 f36761b;

    /* JADX INFO: renamed from: c */
    public static final C1302s0 f36762c;

    static {
        C1307v c1307v = new C1307v(0.4f, 0.0f, 0.6f, 1.0f);
        f36760a = new C1302s0(MOCRLang.KANNADA, AbstractC1315z.f5424a, 2);
        f36761b = new C1302s0(150, c1307v, 2);
        f36762c = new C1302s0(MOCRLang.KANNADA, c1307v, 2);
    }
}
