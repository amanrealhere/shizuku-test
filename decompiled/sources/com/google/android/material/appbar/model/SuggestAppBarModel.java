package com.google.android.material.appbar.model;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.google.android.material.appbar.model.view.SuggestAppBarView;
import com.samsung.android.settings.external.DynamicActionBar.DynamicActionBarProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0017\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u0001%Bi\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\"\u001a\u00028\u00002\u0006\u0010#\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010$R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\f\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0011\u0010\r\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u0006&"}, m14256d2 = {"Lcom/google/android/material/appbar/model/SuggestAppBarModel;", "T", "Lcom/google/android/material/appbar/model/view/SuggestAppBarView;", "Lcom/google/android/material/appbar/model/AppBarModel;", "kclazz", "Lkotlin/reflect/KClass;", "context", "Landroid/content/Context;", "title", "", "titleMaxLine", "", "subTitle", "subTitleMaxLine", "imageDrawable", "Landroid/graphics/drawable/Drawable;", "closeClickListener", "Lcom/google/android/material/appbar/model/AppBarModel$OnClickListener;", "buttonListModel", "Lcom/google/android/material/appbar/model/ButtonListModel;", "<init>", "(Lkotlin/reflect/KClass;Landroid/content/Context;Ljava/lang/String;ILjava/lang/String;ILandroid/graphics/drawable/Drawable;Lcom/google/android/material/appbar/model/AppBarModel$OnClickListener;Lcom/google/android/material/appbar/model/ButtonListModel;)V", DynamicActionBarProvider.METHOD_GET_DATA, "()Ljava/lang/String;", "getTitleMaxLine", "()I", "getSubTitle", "getSubTitleMaxLine", "getImageDrawable", "()Landroid/graphics/drawable/Drawable;", "getCloseClickListener", "()Lcom/google/android/material/appbar/model/AppBarModel$OnClickListener;", "getButtonListModel", "()Lcom/google/android/material/appbar/model/ButtonListModel;", "init", "moduleView", "(Lcom/google/android/material/appbar/model/view/SuggestAppBarView;)Lcom/google/android/material/appbar/model/view/SuggestAppBarView;", "Builder", "material_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public class SuggestAppBarModel<T extends SuggestAppBarView> extends AppBarModel<T> {
    private final ButtonListModel buttonListModel;
    private final AppBarModel.OnClickListener closeClickListener;
    private final Drawable imageDrawable;
    private final String subTitle;
    private final int subTitleMaxLine;
    private final String title;
    private final int titleMaxLine;

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m14256d2 = {"Lcom/google/android/material/appbar/model/SuggestAppBarModel$Builder;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "material_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Builder {
        public Builder(Context context) {
            AbstractC6405j.m14278f(context, "context");
        }
    }

    public /* synthetic */ SuggestAppBarModel(KClass kClass, Context context, String str, int i11, String str2, int i12, Drawable drawable, AppBarModel.OnClickListener onClickListener, ButtonListModel buttonListModel, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(kClass, context, str, (i13 & 8) != 0 ? 0 : i11, (i13 & 16) != 0 ? null : str2, (i13 & 32) != 0 ? 0 : i12, (i13 & 64) != 0 ? null : drawable, (i13 & 128) != 0 ? null : onClickListener, buttonListModel);
    }

    public final ButtonListModel getButtonListModel() {
        return this.buttonListModel;
    }

    public final AppBarModel.OnClickListener getCloseClickListener() {
        return this.closeClickListener;
    }

    public final Drawable getImageDrawable() {
        return this.imageDrawable;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final int getSubTitleMaxLine() {
        return this.subTitleMaxLine;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getTitleMaxLine() {
        return this.titleMaxLine;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SuggestAppBarModel(KClass kclazz, Context context, String str, int i11, String str2, int i12, Drawable drawable, AppBarModel.OnClickListener onClickListener, ButtonListModel buttonListModel) {
        super(kclazz, context);
        AbstractC6405j.m14278f(kclazz, "kclazz");
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(buttonListModel, "buttonListModel");
        this.title = str;
        this.titleMaxLine = i11;
        this.subTitle = str2;
        this.subTitleMaxLine = i12;
        this.imageDrawable = drawable;
        this.closeClickListener = onClickListener;
        this.buttonListModel = buttonListModel;
    }

    @Override // com.google.android.material.appbar.model.AppBarModel
    public T init(T moduleView) {
        AbstractC6405j.m14278f(moduleView, "moduleView");
        moduleView.setModel(this);
        moduleView.setTitle(this.title, this.titleMaxLine);
        moduleView.setSubTitle(this.subTitle, this.subTitleMaxLine);
        moduleView.setImage(this.imageDrawable);
        moduleView.setCloseClickListener(this.closeClickListener);
        moduleView.setButtonModules(this.buttonListModel);
        Context context = moduleView.getContext();
        AbstractC6405j.m14277e(context, "getContext(...)");
        moduleView.updateResource(context);
        return moduleView;
    }
}
