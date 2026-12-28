package io.ktor.utils.p222io.internal;

import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import p326nt.C7649f;
import p522w9.AbstractC11409ya;

/* JADX INFO: renamed from: io.ktor.utils.io.internal.h */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5763h {

    /* JADX INFO: renamed from: a */
    public static final int f26120a;

    /* JADX INFO: renamed from: b */
    public static final C7649f f26121b;

    /* JADX INFO: renamed from: c */
    public static final C5762g f26122c;

    /* JADX INFO: renamed from: d */
    public static final C5761f f26123d;

    static {
        int iM20677a = AbstractC11409ya.m20677a(SpenSettingSelectionInfo.FIND_TYPE_WEB, "BufferSize");
        f26120a = iM20677a;
        int iM20677a2 = AbstractC11409ya.m20677a(SpenSettingSelectionInfo.FIND_TYPE_TABLE, "BufferPoolSize");
        int iM20677a3 = AbstractC11409ya.m20677a(SpenSettingSelectionInfo.FIND_TYPE_FORMULA, "BufferObjectPoolSize");
        f26121b = new C7649f(iM20677a2, iM20677a);
        f26122c = new C5762g(iM20677a3);
        f26123d = new C5761f(0);
    }
}
