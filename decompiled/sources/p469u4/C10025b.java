package p469u4;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import p426rm.C8956d;

/* JADX INFO: renamed from: u4.b */
/* JADX INFO: loaded from: classes.dex */
public final class C10025b extends AbstractC10027d {

    /* JADX INFO: renamed from: b */
    public final boolean f41035b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10025b(List cubics, boolean z9) {
        super(cubics);
        AbstractC6405j.m14278f(cubics, "cubics");
        this.f41035b = z9;
    }

    public final String toString() {
        return "Corner: cubics=" + AbstractC7332o.m15727O(this.f41036a, ArcCommonLog.TAG_COMMA, null, null, new C8956d(15), 30) + " convex=" + this.f41035b;
    }
}
