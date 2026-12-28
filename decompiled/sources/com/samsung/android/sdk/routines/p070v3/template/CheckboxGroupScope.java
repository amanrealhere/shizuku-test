package com.samsung.android.sdk.routines.p070v3.template;

import android.os.Bundle;
import com.samsung.android.sdk.globalpostprocmgr.parameter.GPPInterfaceKey;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.AlarmParameter;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p566xx.AbstractC12165o;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\r¢\u0006\u0004\b\u000b\u0010\u000eJ1\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00022\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\u000f¢\u0006\u0004\b\u000b\u0010\u0011J1\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\r2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\u000f¢\u0006\u0004\b\u000b\u0010\u0012R*\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u00140\u0013j\b\u0012\u0004\u0012\u00020\u0014`\u00158\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/template/CheckboxGroupScope;", "", "", "sourceKey", "Lcom/samsung/android/sdk/routines/v3/template/ConfigTemplateScope;", "childScope", "<init>", "(Ljava/lang/String;Lcom/samsung/android/sdk/routines/v3/template/ConfigTemplateScope;)V", "value", AlarmParameter.FIELD_LABEL, "", GPPInterfaceKey.JSON_KEY_OPTION, "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/samsung/android/sdk/routines/v3/template/UiText;", "(Ljava/lang/String;Lcom/samsung/android/sdk/routines/v3/template/UiText;)V", "Lkotlin/Function1;", "block", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "(Ljava/lang/String;Lcom/samsung/android/sdk/routines/v3/template/UiText;Lkotlin/jvm/functions/Function1;)V", "Ljava/util/ArrayList;", "Landroid/os/Bundle;", "Lkotlin/collections/ArrayList;", "c", "Ljava/util/ArrayList;", "getOptions$routine_plugin_sdk_4_0_27_release", "()Ljava/util/ArrayList;", "options", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class CheckboxGroupScope {

    /* JADX INFO: renamed from: a */
    public final String f18153a;

    /* JADX INFO: renamed from: b */
    public final ConfigTemplateScope f18154b;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final ArrayList options;

    public CheckboxGroupScope(String sourceKey, ConfigTemplateScope childScope) {
        AbstractC6405j.m14278f(sourceKey, "sourceKey");
        AbstractC6405j.m14278f(childScope, "childScope");
        this.f18153a = sourceKey;
        this.f18154b = childScope;
        this.options = new ArrayList();
    }

    public final ArrayList<Bundle> getOptions$routine_plugin_sdk_4_0_27_release() {
        return this.options;
    }

    public final void option(String value, String label) {
        AbstractC6405j.m14278f(value, "value");
        AbstractC6405j.m14278f(label, "label");
        option(value, new UiText.Literal(label, null, 2, null));
    }

    public final void option(String value, UiText label) {
        AbstractC6405j.m14278f(value, "value");
        AbstractC6405j.m14278f(label, "label");
        if (AbstractC12165o.m21648C(value)) {
            throw new IllegalArgumentException("option value must not be blank");
        }
        ArrayList arrayList = this.options;
        Bundle bundle = new Bundle();
        bundle.putString("value", value);
        bundle.putBundle(AlarmParameter.FIELD_LABEL, UiTextKt.toWireBundle(label));
        arrayList.add(bundle);
    }

    public final void option(String value, String label, Function1 block) {
        AbstractC6405j.m14278f(value, "value");
        AbstractC6405j.m14278f(label, "label");
        AbstractC6405j.m14278f(block, "block");
        option(value, new UiText.Literal(label, null, 2, null), block);
    }

    public final void option(String value, UiText label, Function1 block) {
        AbstractC6405j.m14278f(value, "value");
        AbstractC6405j.m14278f(label, "label");
        AbstractC6405j.m14278f(block, "block");
        option(value, label);
        this.f18154b.visibleWhen(ActivationDslKt.contains(this.f18153a, new ActivationOperand.Enum(value)), block);
    }
}
