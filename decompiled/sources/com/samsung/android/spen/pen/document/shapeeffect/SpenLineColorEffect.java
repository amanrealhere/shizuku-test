package com.samsung.android.spen.pen.document.shapeeffect;

import android.content.pm.PackageManager;
import com.samsung.android.spen.SpenLoader;
import com.samsung.android.spen.pen.document.ISpenLineColorEffect;
import java.security.NoSuchAlgorithmException;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0006J\u0006\u0010\u0010\u001a\u00020\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR$\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m14256d2 = {"Lcom/samsung/android/spen/pen/document/shapeeffect/SpenLineColorEffect;", "", "coreImpl", "Lcom/samsung/android/spen/pen/document/ISpenLineColorEffect;", "<init>", "(Lcom/samsung/android/spen/pen/document/ISpenLineColorEffect;)V", "()V", "getCoreImpl$SPenApi_release", "()Lcom/samsung/android/spen/pen/document/ISpenLineColorEffect;", "value", "", "solidColor", "getSolidColor", "()I", "setSolidColor", "(I)V", "unwrap", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class SpenLineColorEffect {
    private final ISpenLineColorEffect coreImpl;

    public SpenLineColorEffect(ISpenLineColorEffect coreImpl) {
        AbstractC6405j.m14278f(coreImpl, "coreImpl");
        this.coreImpl = coreImpl;
    }

    /* JADX INFO: renamed from: getCoreImpl$SPenApi_release, reason: from getter */
    public final ISpenLineColorEffect getCoreImpl() {
        return this.coreImpl;
    }

    public final int getSolidColor() {
        return this.coreImpl.getSolidColor();
    }

    public final void setSolidColor(int i11) {
        this.coreImpl.setSolidColor(i11);
    }

    public final Object unwrap() {
        return this.coreImpl.getRawObject();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SpenLineColorEffect() throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        ISpenLineColorEffect iSpenLineColorEffectCreateSpenLineColorEffect = SpenLoader.INSTANCE.createSpenLineColorEffect();
        AbstractC6405j.m14275c(iSpenLineColorEffectCreateSpenLineColorEffect);
        this(iSpenLineColorEffectCreateSpenLineColorEffect);
    }
}
