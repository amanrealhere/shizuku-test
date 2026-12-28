package com.samsung.android.sesl.visualeffect.utils;

import android.view.View;
import androidx.room.C0624a0;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.sdk.command.CommandContract;
import com.samsung.android.sdk.scs.p071ai.asr.tasks.C2962a;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.function.Consumer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002`\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0003J\u000e\u0010\f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0003J\u0016\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u000b\u001a\u00020\u0003J\u0014\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0011J\b\u0010\u0012\u001a\u00020\u000fH\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, m14256d2 = {"Lcom/samsung/android/sesl/visualeffect/utils/WeakViewHashSet;", "Ljava/util/HashSet;", "Ljava/lang/ref/WeakReference;", "Landroid/view/View;", "Lkotlin/collections/HashSet;", "<init>", "()V", "weakRefManager", "Lcom/samsung/android/sesl/visualeffect/utils/VUID;", "add", "", "v", "remove", "get", "forEachAlive", "", CommandContract.KEY_ACTION, "Ljava/util/function/Consumer;", ExtensionConst.VALUE_SCS_OP_CLEAR, "sesl-visualeffect-INTERNAL-2.1.10_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class WeakViewHashSet extends HashSet<WeakReference<View>> {
    private final VUID weakRefManager = new VUID(0, 1, null);

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit forEachAlive$lambda$2(Consumer consumer, WeakReference weakReference) {
        View view = (View) weakReference.get();
        if (view != null) {
            consumer.accept(view);
        }
        return Unit.f28134a;
    }

    public final boolean add(View v5) {
        AbstractC6405j.m14278f(v5, "v");
        return add(this.weakRefManager.getOrCreateMemoized(v5));
    }

    @Override // java.util.HashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.weakRefManager.clear();
        super.clear();
    }

    @Override // java.util.HashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof WeakReference) {
            return contains((WeakReference<View>) obj);
        }
        return false;
    }

    public final void forEachAlive(Consumer<View> action) {
        AbstractC6405j.m14278f(action, "action");
        super.forEach(new C2962a(5, new C0624a0(14, action)));
    }

    public final WeakReference<View> get(View v5) {
        AbstractC6405j.m14278f(v5, "v");
        return this.weakRefManager.get(v5);
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    @Override // java.util.HashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof WeakReference) {
            return remove((WeakReference<View>) obj);
        }
        return false;
    }

    @Override // java.util.HashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ int size() {
        return getSize();
    }

    public /* bridge */ boolean contains(WeakReference<View> weakReference) {
        return super.contains((Object) weakReference);
    }

    public /* bridge */ boolean remove(WeakReference<View> weakReference) {
        return super.remove((Object) weakReference);
    }

    public final boolean remove(View v5) {
        AbstractC6405j.m14278f(v5, "v");
        WeakReference<View> weakReferenceForget = this.weakRefManager.forget(v5);
        if (weakReferenceForget != null) {
            return super.remove((Object) weakReferenceForget);
        }
        return false;
    }
}
