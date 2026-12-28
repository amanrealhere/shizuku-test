package com.samsung.android.sdk.routines.p070v3.template;

import android.os.Bundle;
import com.samsung.android.sdk.bixby2.state.StateHandler;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.AlarmParameter;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p566xx.AbstractC12165o;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\n¢\u0006\u0004\b\b\u0010\u000bR*\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R*\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0014j\b\u0012\u0004\u0012\u00020\u0004`\u00158\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/template/DiscreteSliderScope;", "", "<init>", "()V", "", "value", AlarmParameter.FIELD_LABEL, "", "step", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/samsung/android/sdk/routines/v3/template/UiText;", "(Ljava/lang/String;Lcom/samsung/android/sdk/routines/v3/template/UiText;)V", "Ljava/util/ArrayList;", "Landroid/os/Bundle;", "Lkotlin/collections/ArrayList;", "a", "Ljava/util/ArrayList;", "getSteps$routine_plugin_sdk_4_0_27_release", "()Ljava/util/ArrayList;", "steps", "Ljava/util/LinkedHashSet;", "Lkotlin/collections/LinkedHashSet;", "b", "Ljava/util/LinkedHashSet;", "getValues$routine_plugin_sdk_4_0_27_release", "()Ljava/util/LinkedHashSet;", StateHandler.VALUES, "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class DiscreteSliderScope {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final ArrayList steps = new ArrayList();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final LinkedHashSet values = new LinkedHashSet();

    public final ArrayList<Bundle> getSteps$routine_plugin_sdk_4_0_27_release() {
        return this.steps;
    }

    public final LinkedHashSet<String> getValues$routine_plugin_sdk_4_0_27_release() {
        return this.values;
    }

    public final void step(String value, String label) {
        AbstractC6405j.m14278f(value, "value");
        AbstractC6405j.m14278f(label, "label");
        step(value, new UiText.Literal(label, null, 2, null));
    }

    public final void step(String value, UiText label) {
        AbstractC6405j.m14278f(value, "value");
        AbstractC6405j.m14278f(label, "label");
        if (AbstractC12165o.m21648C(value)) {
            throw new IllegalArgumentException("step value must not be blank");
        }
        if (!this.values.add(value)) {
            throw new IllegalArgumentException("step values must be unique");
        }
        ArrayList arrayList = this.steps;
        Bundle bundle = new Bundle();
        bundle.putString("value", value);
        bundle.putBundle(AlarmParameter.FIELD_LABEL, UiTextKt.toWireBundle(label));
        arrayList.add(bundle);
    }
}
