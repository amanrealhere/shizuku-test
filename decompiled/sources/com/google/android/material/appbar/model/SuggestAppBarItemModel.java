package com.google.android.material.appbar.model;

import android.content.Context;
import android.view.View;
import com.google.android.material.appbar.model.view.SuggestAppBarItemView;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0017\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u0001\u001bBg\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00028\u00002\u0006\u0010\u0019\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u001aR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001c"}, m14256d2 = {"Lcom/google/android/material/appbar/model/SuggestAppBarItemModel;", "T", "Lcom/google/android/material/appbar/model/view/SuggestAppBarItemView;", "Lcom/google/android/material/appbar/model/SuggestAppBarModel;", "kclazz", "Lkotlin/reflect/KClass;", "context", "Landroid/content/Context;", "title", "", "titleMaxLine", "", "subTitle", "subTitleMaxLine", "contentView", "Landroid/view/View;", "closeClickListener", "Lcom/google/android/material/appbar/model/AppBarModel$OnClickListener;", "buttonListModel", "Lcom/google/android/material/appbar/model/ButtonListModel;", "<init>", "(Lkotlin/reflect/KClass;Landroid/content/Context;Ljava/lang/String;ILjava/lang/String;ILandroid/view/View;Lcom/google/android/material/appbar/model/AppBarModel$OnClickListener;Lcom/google/android/material/appbar/model/ButtonListModel;)V", "getContentView", "()Landroid/view/View;", "init", "moduleView", "(Lcom/google/android/material/appbar/model/view/SuggestAppBarItemView;)Lcom/google/android/material/appbar/model/view/SuggestAppBarItemView;", "Builder", "material_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public class SuggestAppBarItemModel<T extends SuggestAppBarItemView> extends SuggestAppBarModel<T> {
    private final View contentView;

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m14256d2 = {"Lcom/google/android/material/appbar/model/SuggestAppBarItemModel$Builder;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "material_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Builder {
        public Builder(Context context) {
            AbstractC6405j.m14278f(context, "context");
        }
    }

    public /* synthetic */ SuggestAppBarItemModel(KClass kClass, Context context, String str, int i11, String str2, int i12, View view, AppBarModel.OnClickListener onClickListener, ButtonListModel buttonListModel, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(kClass, context, str, (i13 & 8) != 0 ? 0 : i11, (i13 & 16) != 0 ? null : str2, (i13 & 32) != 0 ? 0 : i12, (i13 & 64) != 0 ? null : view, (i13 & 128) != 0 ? null : onClickListener, buttonListModel);
    }

    public final View getContentView() {
        return this.contentView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SuggestAppBarItemModel(KClass kclazz, Context context, String str, int i11, String str2, int i12, View view, AppBarModel.OnClickListener onClickListener, ButtonListModel buttonListModel) {
        super(kclazz, context, str, i11, str2, i12, null, onClickListener, buttonListModel);
        AbstractC6405j.m14278f(kclazz, "kclazz");
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(buttonListModel, "buttonListModel");
        this.contentView = view;
    }

    @Override // com.google.android.material.appbar.model.SuggestAppBarModel, com.google.android.material.appbar.model.AppBarModel
    public T init(T moduleView) {
        AbstractC6405j.m14278f(moduleView, "moduleView");
        moduleView.setModel(this);
        moduleView.setTitle(getTitle(), getTitleMaxLine());
        moduleView.setSubTitle(getSubTitle(), getSubTitleMaxLine());
        moduleView.setContentView(this.contentView);
        moduleView.setCloseClickListener(getCloseClickListener());
        moduleView.setButtonModules(getButtonListModel());
        Context context = moduleView.getContext();
        AbstractC6405j.m14277e(context, "getContext(...)");
        moduleView.updateResource(context);
        return moduleView;
    }
}
