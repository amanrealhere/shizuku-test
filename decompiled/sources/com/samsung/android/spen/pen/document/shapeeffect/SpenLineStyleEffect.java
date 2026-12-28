package com.samsung.android.spen.pen.document.shapeeffect;

import android.content.pm.PackageManager;
import com.samsung.android.sdk.globalpostprocmgr.parameter.IParameterKey;
import com.samsung.android.spen.SpenLoader;
import com.samsung.android.spen.pen.document.ISpenLineStyleEffect;
import java.security.NoSuchAlgorithmException;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0006J\u0006\u0010\u0019\u001a\u00020\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR$\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u00108F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u0016\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u00108F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015¨\u0006\u001b"}, m14256d2 = {"Lcom/samsung/android/spen/pen/document/shapeeffect/SpenLineStyleEffect;", "", "coreImpl", "Lcom/samsung/android/spen/pen/document/ISpenLineStyleEffect;", "<init>", "(Lcom/samsung/android/spen/pen/document/ISpenLineStyleEffect;)V", "()V", "getCoreImpl$SPenApi_release", "()Lcom/samsung/android/spen/pen/document/ISpenLineStyleEffect;", "value", "", IParameterKey.SRC_WIDTH, "getWidth", "()F", "setWidth", "(F)V", "", "capType", "getCapType", "()I", "setCapType", "(I)V", "joinType", "getJoinType", "setJoinType", "unwrap", "Companion", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class SpenLineStyleEffect {
    public static final int CAP_TYPE_BUTT = 0;
    public static final int CAP_TYPE_ROUND = 1;
    public static final int CAP_TYPE_SQUARE = 2;
    public static final int JOIN_TYPE_BEVEL = 2;
    public static final int JOIN_TYPE_MITER = 0;
    public static final int JOIN_TYPE_ROUND = 1;
    private final ISpenLineStyleEffect coreImpl;

    public SpenLineStyleEffect(ISpenLineStyleEffect coreImpl) {
        AbstractC6405j.m14278f(coreImpl, "coreImpl");
        this.coreImpl = coreImpl;
    }

    public final int getCapType() {
        return this.coreImpl.getCapType();
    }

    /* JADX INFO: renamed from: getCoreImpl$SPenApi_release, reason: from getter */
    public final ISpenLineStyleEffect getCoreImpl() {
        return this.coreImpl;
    }

    public final int getJoinType() {
        return this.coreImpl.getJoinType();
    }

    public final float getWidth() {
        return this.coreImpl.getWidth();
    }

    public final void setCapType(int i11) {
        this.coreImpl.setCapType(i11);
    }

    public final void setJoinType(int i11) {
        this.coreImpl.setJoinType(i11);
    }

    public final void setWidth(float f11) {
        this.coreImpl.setWidth(f11);
    }

    public final Object unwrap() {
        return this.coreImpl.getRawObject();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SpenLineStyleEffect() throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        ISpenLineStyleEffect iSpenLineStyleEffectCreateSpenLineStyleEffect = SpenLoader.INSTANCE.createSpenLineStyleEffect();
        AbstractC6405j.m14275c(iSpenLineStyleEffectCreateSpenLineStyleEffect);
        this(iSpenLineStyleEffectCreateSpenLineStyleEffect);
    }
}
