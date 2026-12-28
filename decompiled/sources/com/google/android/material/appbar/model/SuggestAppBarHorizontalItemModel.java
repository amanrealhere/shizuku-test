package com.google.android.material.appbar.model;

import android.content.Context;
import android.view.View;
import com.google.android.material.appbar.model.view.SuggestAppBarHorizontalItemView;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u0001\u0014BQ\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m14256d2 = {"Lcom/google/android/material/appbar/model/SuggestAppBarHorizontalItemModel;", "T", "Lcom/google/android/material/appbar/model/view/SuggestAppBarHorizontalItemView;", "Lcom/google/android/material/appbar/model/SuggestAppBarItemModel;", "kclazz", "Lkotlin/reflect/KClass;", "context", "Landroid/content/Context;", "title", "", "titleMaxLine", "", "contentView", "Landroid/view/View;", "closeClickListener", "Lcom/google/android/material/appbar/model/AppBarModel$OnClickListener;", "buttonListModel", "Lcom/google/android/material/appbar/model/ButtonListModel;", "<init>", "(Lkotlin/reflect/KClass;Landroid/content/Context;Ljava/lang/String;ILandroid/view/View;Lcom/google/android/material/appbar/model/AppBarModel$OnClickListener;Lcom/google/android/material/appbar/model/ButtonListModel;)V", "Builder", "material_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public class SuggestAppBarHorizontalItemModel<T extends SuggestAppBarHorizontalItemView> extends SuggestAppBarItemModel<T> {

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m14256d2 = {"Lcom/google/android/material/appbar/model/SuggestAppBarHorizontalItemModel$Builder;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "material_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Builder {
        public Builder(Context context) {
            AbstractC6405j.m14278f(context, "context");
        }
    }

    public /* synthetic */ SuggestAppBarHorizontalItemModel(KClass kClass, Context context, String str, int i11, View view, AppBarModel.OnClickListener onClickListener, ButtonListModel buttonListModel, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(kClass, context, str, (i12 & 8) != 0 ? 0 : i11, (i12 & 16) != 0 ? null : view, (i12 & 32) != 0 ? null : onClickListener, buttonListModel);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SuggestAppBarHorizontalItemModel(KClass kclazz, Context context, String str, int i11, View view, AppBarModel.OnClickListener onClickListener, ButtonListModel buttonListModel) {
        super(kclazz, context, str, i11, null, 0, view, onClickListener, buttonListModel);
        AbstractC6405j.m14278f(kclazz, "kclazz");
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(buttonListModel, "buttonListModel");
    }
}
