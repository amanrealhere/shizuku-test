package com.google.android.material.appbar.model;

import android.content.Context;
import android.util.AttributeSet;
import ga.AbstractC5124a;
import java.lang.reflect.Constructor;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.reflect.KClass;
import p578y9.AbstractC12670uf;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\u0001\u000eB\u001d\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\r¨\u0006\u000f"}, m14256d2 = {"Lcom/google/android/material/appbar/model/AppBarModel;", "Lga/a;", "T", "", "Lkotlin/reflect/KClass;", "kclazz", "Landroid/content/Context;", "context", "<init>", "(Lkotlin/reflect/KClass;Landroid/content/Context;)V", "create", "()Lga/a;", "Lkotlin/reflect/KClass;", "Landroid/content/Context;", "OnClickListener", "material_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public class AppBarModel<T extends AbstractC5124a> {
    private final Context context;
    private final KClass kclazz;

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0002À\u0006\u0001"}, m14256d2 = {"Lcom/google/android/material/appbar/model/AppBarModel$OnClickListener;", "", "material_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public interface OnClickListener {
        /* JADX INFO: renamed from: a */
        void m3671a();
    }

    public AppBarModel(KClass kclazz, Context context) {
        AbstractC6405j.m14278f(kclazz, "kclazz");
        AbstractC6405j.m14278f(context, "context");
        this.kclazz = kclazz;
        this.context = context;
    }

    public T create() throws NoSuchMethodException {
        Constructor declaredConstructor = AbstractC12670uf.m22192b(this.kclazz).getDeclaredConstructor(Context.class, AttributeSet.class);
        declaredConstructor.setAccessible(true);
        AbstractC5124a abstractC5124a = (AbstractC5124a) declaredConstructor.newInstance(this.context, null);
        AbstractC6405j.m14275c(abstractC5124a);
        return (T) init(abstractC5124a);
    }

    public AbstractC5124a init(AbstractC5124a abstractC5124a) {
        return abstractC5124a;
    }
}
