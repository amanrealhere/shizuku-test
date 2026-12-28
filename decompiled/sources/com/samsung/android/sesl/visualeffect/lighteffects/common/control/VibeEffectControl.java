package com.samsung.android.sesl.visualeffect.lighteffects.common.control;

import android.view.View;
import com.samsung.android.sesl.visualeffect.lighteffects.common.runtimshader.VibeRenderEffect;
import com.samsung.android.sesl.visualeffect.utils.WeakViewArrayList;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0011\u001a\u00020\rH&J\b\u0010\u0012\u001a\u00020\rH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\"\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u0013"}, m14256d2 = {"Lcom/samsung/android/sesl/visualeffect/lighteffects/common/control/VibeEffectControl;", "", "views", "Lcom/samsung/android/sesl/visualeffect/utils/WeakViewArrayList;", "getViews", "()Lcom/samsung/android/sesl/visualeffect/utils/WeakViewArrayList;", "vibeRenderEffect", "Ljava/util/ArrayList;", "Lcom/samsung/android/sesl/visualeffect/lighteffects/common/runtimshader/VibeRenderEffect;", "Lkotlin/collections/ArrayList;", "getVibeRenderEffect", "()Ljava/util/ArrayList;", "add", "", "view", "Landroid/view/View;", "remove", "start", "stop", "sesl-visualeffect-INTERNAL-2.1.10_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public interface VibeEffectControl {

    @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class DefaultImpls {
        public static void add(VibeEffectControl vibeEffectControl, View view) {
            AbstractC6405j.m14278f(view, "view");
            vibeEffectControl.getViews().add(view);
            Iterator<T> it = vibeEffectControl.getVibeRenderEffect().iterator();
            while (it.hasNext()) {
                ((VibeRenderEffect) it.next()).add(view);
            }
        }

        public static void remove(VibeEffectControl vibeEffectControl, View view) {
            AbstractC6405j.m14278f(view, "view");
            vibeEffectControl.getViews().remove(view);
            Iterator<T> it = vibeEffectControl.getVibeRenderEffect().iterator();
            while (it.hasNext()) {
                ((VibeRenderEffect) it.next()).remove(view);
            }
        }
    }

    void add(View view);

    ArrayList<VibeRenderEffect> getVibeRenderEffect();

    WeakViewArrayList getViews();

    void remove(View view);

    void start();

    void stop();
}
