package com.google.android.material.appbar.model;

import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m14256d2 = {"Lcom/google/android/material/appbar/model/ButtonListModel;", "", "Lcom/google/android/material/appbar/model/ButtonStyle;", "buttonStyle", "", "Lcom/google/android/material/appbar/model/ButtonModel;", "buttonModels", "<init>", "(Lcom/google/android/material/appbar/model/ButtonStyle;Ljava/util/List;)V", "material_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class ButtonListModel {

    /* JADX INFO: renamed from: a */
    public final ButtonStyle f6992a;

    /* JADX INFO: renamed from: b */
    public final List f6993b;

    public ButtonListModel(ButtonStyle buttonStyle, List<? extends ButtonModel> buttonModels) {
        boolean z9;
        AbstractC6405j.m14278f(buttonStyle, "buttonStyle");
        AbstractC6405j.m14278f(buttonModels, "buttonModels");
        this.f6992a = buttonStyle;
        this.f6993b = buttonModels;
        boolean z11 = true;
        if (!buttonModels.isEmpty()) {
            Iterator<T> it = buttonModels.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z9 = false;
                    break;
                } else if (((ButtonModel) it.next()) instanceof ButtonModel.CustomButton) {
                    z9 = true;
                    break;
                }
            }
        } else {
            z9 = false;
            break;
        }
        List list = this.f6993b;
        if (list != null && list.isEmpty()) {
            z11 = false;
            break;
        }
        Iterator it2 = list.iterator();
        do {
            if (!it2.hasNext()) {
                z11 = false;
                break;
            }
        } while (((ButtonModel) it2.next()) instanceof ButtonModel.CustomButton);
        if (z9 && z11) {
            throw new IllegalArgumentException("ButtonListModel does not support mixing ButtonModel.CustomButton with regular ButtonModel entries in the same card — use all CustomButton or all regular Button.");
        }
    }
}
