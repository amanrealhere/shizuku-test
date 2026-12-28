package com.samsung.android.aidrawing.imagen.data.param.controlnet;

import ad.InterfaceC0241b;
import com.samsung.android.ocr.AbstractC2834b;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\r\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0013\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0019\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m14256d2 = {"Lcom/samsung/android/aidrawing/imagen/data/param/controlnet/Condition;", "", "", "a", "Ljava/lang/String;", "getConditionName", "()Ljava/lang/String;", "conditionName", "", "b", "I", "getSamplingSteps", "()I", "samplingSteps", "", "c", "F", "getControlScale", "()F", "controlScale", "", "d", "Z", "getComputeConditionMap", "()Z", "computeConditionMap", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class Condition {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @InterfaceC0241b("conditionName")
    private final String conditionName;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @InterfaceC0241b("samplingSteps")
    private final int samplingSteps;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @InterfaceC0241b("controlScale")
    private final float controlScale;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @InterfaceC0241b("computeConditionMap")
    private final boolean computeConditionMap;

    public Condition() {
        this(0.0f, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Condition)) {
            return false;
        }
        Condition condition = (Condition) obj;
        return AbstractC6405j.m14274b(this.conditionName, condition.conditionName) && this.samplingSteps == condition.samplingSteps && Float.compare(this.controlScale, condition.controlScale) == 0 && this.computeConditionMap == condition.computeConditionMap;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.computeConditionMap) + AbstractC0073a.m149a(this.controlScale, AbstractC2834b.m8485b(this.samplingSteps, this.conditionName.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        String str = this.conditionName;
        int i11 = this.samplingSteps;
        float f11 = this.controlScale;
        boolean z9 = this.computeConditionMap;
        StringBuilder sbM171w = AbstractC0073a.m171w("Condition(conditionName=", i11, str, ", samplingSteps=", ", controlScale=");
        sbM171w.append(f11);
        sbM171w.append(", computeConditionMap=");
        sbM171w.append(z9);
        sbM171w.append(")");
        return sbM171w.toString();
    }

    public Condition(float f11, int i11) {
        int i12 = (i11 & 2) != 0 ? 30 : 16;
        f11 = (i11 & 4) != 0 ? 0.95f : f11;
        this.conditionName = "scribble";
        this.samplingSteps = i12;
        this.controlScale = f11;
        this.computeConditionMap = false;
    }
}
