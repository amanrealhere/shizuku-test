package com.samsung.android.sdk.routines.p070v3.template;

import android.content.Context;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0001\u0010\u0003\u001a\u00020\u0004\u001a-\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0001\u0010\u0003\u001a\u00020\u00042\u0012\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0006\"\u00020\u0007¢\u0006\u0002\u0010\b\u001a\u001c\u0010\t\u001a\u00020\n*\u00020\u00022\b\b\u0001\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004\u001a5\u0010\t\u001a\u00020\n*\u00020\u00022\b\b\u0001\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0012\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0006\"\u00020\u0007¢\u0006\u0002\u0010\f¨\u0006\r"}, m14256d2 = {"uiText", "Lcom/samsung/android/sdk/routines/v3/template/UiText$StringResource;", "Landroid/content/Context;", "resourceId", "", "formatArgs", "", "", "(Landroid/content/Context;I[Ljava/lang/Object;)Lcom/samsung/android/sdk/routines/v3/template/UiText$StringResource;", "uiPlural", "Lcom/samsung/android/sdk/routines/v3/template/UiText$PluralResource;", "quantity", "(Landroid/content/Context;II[Ljava/lang/Object;)Lcom/samsung/android/sdk/routines/v3/template/UiText$PluralResource;", "routine-plugin-sdk-4.0.27_release"}, m14257k = 2, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class UiTextResourcesKt {
    public static final UiText.PluralResource uiPlural(Context context, int i11, int i12) {
        AbstractC6405j.m14278f(context, "<this>");
        String quantityString = context.getResources().getQuantityString(i11, i12);
        AbstractC6405j.m14277e(quantityString, "getQuantityString(...)");
        return new UiText.PluralResource(i11, i12, quantityString, null, 8, null);
    }

    public static final UiText.StringResource uiText(Context context, int i11) {
        AbstractC6405j.m14278f(context, "<this>");
        String string = context.getString(i11);
        AbstractC6405j.m14277e(string, "getString(...)");
        return new UiText.StringResource(i11, string, null, 4, null);
    }

    public static final UiText.PluralResource uiPlural(Context context, int i11, int i12, Object... formatArgs) {
        AbstractC6405j.m14278f(context, "<this>");
        AbstractC6405j.m14278f(formatArgs, "formatArgs");
        String quantityString = context.getResources().getQuantityString(i11, i12, Arrays.copyOf(formatArgs, formatArgs.length));
        AbstractC6405j.m14277e(quantityString, "getQuantityString(...)");
        return new UiText.PluralResource(i11, i12, quantityString, null, 8, null);
    }

    public static final UiText.StringResource uiText(Context context, int i11, Object... formatArgs) {
        AbstractC6405j.m14278f(context, "<this>");
        AbstractC6405j.m14278f(formatArgs, "formatArgs");
        String string = context.getString(i11, Arrays.copyOf(formatArgs, formatArgs.length));
        AbstractC6405j.m14277e(string, "getString(...)");
        return new UiText.StringResource(i11, string, null, 4, null);
    }
}
