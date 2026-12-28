package com.samsung.android.app.smartcapture.aiassist.rewind;

import ai.C0260c;
import ai.C0261d;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.AbstractC0616t;
import androidx.recyclerview.widget.RecyclerView;
import com.samsung.android.app.smartcapture.aiassist.databinding.RewindImageItemBinding;
import com.samsung.android.app.smartcapture.aiassist.rewind.RewindImageAdapter;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p367p5.AbstractC8125b;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0002\u0006\u0007B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/rewind/RewindImageAdapter;", "Landroidx/recyclerview/widget/t;", "Landroid/graphics/Bitmap;", "Lcom/samsung/android/app/smartcapture/aiassist/rewind/RewindImageAdapter$RewindImageViewHolder;", "<init>", "()V", "RewindImageViewHolder", "DiffCallback", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public class RewindImageAdapter extends AbstractC0616t {

    /* JADX INFO: renamed from: b */
    public C0260c f12166b;

    /* JADX INFO: renamed from: c */
    public C0261d f12167c;

    /* JADX INFO: renamed from: d */
    public final int f12168d;

    /* JADX INFO: renamed from: e */
    public int f12169e;

    /* JADX INFO: renamed from: f */
    public int f12170f;

    /* JADX INFO: renamed from: g */
    public WeakReference f12171g;

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/rewind/RewindImageAdapter$DiffCallback;", "Lp5/b;", "Landroid/graphics/Bitmap;", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class DiffCallback extends AbstractC8125b {
        @Override // p367p5.AbstractC8125b
        /* JADX INFO: renamed from: b */
        public final boolean mo6019b(Object obj, Object obj2) {
            return ((Bitmap) obj).sameAs((Bitmap) obj2);
        }

        @Override // p367p5.AbstractC8125b
        /* JADX INFO: renamed from: c */
        public final boolean mo6020c(Object obj, Object obj2) {
            return ((Bitmap) obj).sameAs((Bitmap) obj2);
        }
    }

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0096\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/rewind/RewindImageAdapter$RewindImageViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public class RewindImageViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: y */
        public static final /* synthetic */ int f12172y = 0;

        /* JADX INFO: renamed from: v */
        public final RewindImageItemBinding f12173v;

        /* JADX INFO: renamed from: w */
        public AnimatorSet f12174w;

        public RewindImageViewHolder(RewindImageItemBinding rewindImageItemBinding) {
            super(rewindImageItemBinding.f11959a);
            this.f12173v = rewindImageItemBinding;
        }

        /* JADX INFO: renamed from: q */
        public void mo6021q(final int i11, final Bitmap bitmap) {
            final RewindImageAdapter rewindImageAdapter = RewindImageAdapter.this;
            boolean z9 = i11 == rewindImageAdapter.f12169e;
            if (z9) {
                AnimatorSet animatorSetM6022r = m6022r(1.2f, 8.0f, new Animator.AnimatorListener() { // from class: com.samsung.android.app.smartcapture.aiassist.rewind.RewindImageAdapter$RewindImageViewHolder$animateSelectedItemScale$1
                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        AbstractC6405j.m14278f(animation, "animation");
                        RewindImageAdapter rewindImageAdapter2 = rewindImageAdapter;
                        rewindImageAdapter2.getClass();
                        rewindImageAdapter2.f12170f = 0;
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        AbstractC6405j.m14278f(animation, "animation");
                        RewindImageAdapter rewindImageAdapter2 = rewindImageAdapter;
                        rewindImageAdapter2.getClass();
                        rewindImageAdapter2.f12170f = 0;
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animation) {
                        AbstractC6405j.m14278f(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        AbstractC6405j.m14278f(animation, "animation");
                        this.f12177a.f12173v.f11959a.setTranslationZ(10.0f);
                        RewindImageAdapter rewindImageAdapter2 = rewindImageAdapter;
                        rewindImageAdapter2.f12170f = rewindImageAdapter2.f12168d;
                    }
                });
                this.f12174w = animatorSetM6022r;
                animatorSetM6022r.start();
            } else {
                m6022r(1.0f, 0.0f, new Animator.AnimatorListener() { // from class: com.samsung.android.app.smartcapture.aiassist.rewind.RewindImageAdapter$RewindImageViewHolder$animateDeselectedItemScale$1
                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        AbstractC6405j.m14278f(animation, "animation");
                        this.f12176a.f12173v.f11959a.setTranslationZ(0.0f);
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        AbstractC6405j.m14278f(animation, "animation");
                        this.f12176a.f12173v.f11959a.setTranslationZ(0.0f);
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animation) {
                        AbstractC6405j.m14278f(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        AbstractC6405j.m14278f(animation, "animation");
                    }
                }).start();
            }
            RewindImageItemBinding rewindImageItemBinding = this.f12173v;
            RewindImageView rewindImageView = rewindImageItemBinding.f11960b;
            FrameLayout frameLayout = rewindImageItemBinding.f11959a;
            rewindImageView.f12191s = bitmap;
            rewindImageView.setSelection(z9);
            frameLayout.setSelected(z9);
            frameLayout.setOnClickListener(new View.OnClickListener() { // from class: ai.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i12 = RewindImageAdapter.RewindImageViewHolder.f12172y;
                    RewindImageAdapter rewindImageAdapter2 = rewindImageAdapter;
                    int i13 = rewindImageAdapter2.f12169e;
                    int i14 = i11;
                    if (i14 != i13) {
                        rewindImageAdapter2.m6018b(i14);
                    }
                    C0260c c0260c = rewindImageAdapter2.f12166b;
                    if (c0260c != null) {
                        c0260c.invoke(bitmap, Integer.valueOf(i14));
                    }
                }
            });
            rewindImageItemBinding.f11960b.invalidate();
        }

        /* JADX INFO: renamed from: r */
        public final AnimatorSet m6022r(float f11, float f12, Animator.AnimatorListener animatorListener) {
            AnimatorSet animatorSet = new AnimatorSet();
            RewindImageItemBinding rewindImageItemBinding = this.f12173v;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(rewindImageItemBinding.f11959a, "scaleX", f11);
            FrameLayout frameLayout = rewindImageItemBinding.f11959a;
            animatorSet.playTogether(objectAnimatorOfFloat, ObjectAnimator.ofFloat(frameLayout, "scaleY", f11), ObjectAnimator.ofFloat(frameLayout, "elevation", f12));
            animatorSet.setDuration(200L);
            animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
            animatorSet.addListener(animatorListener);
            return animatorSet;
        }
    }

    public RewindImageAdapter() {
        super(new DiffCallback());
        this.f12168d = 1;
        this.f12169e = -1;
        this.f12170f = 0;
    }

    /* JADX INFO: renamed from: a */
    public RewindImageViewHolder mo6017a(ViewGroup parent) {
        AbstractC6405j.m14278f(parent, "parent");
        return new RewindImageViewHolder(RewindImageItemBinding.m5956a(LayoutInflater.from(parent.getContext()), parent));
    }

    /* JADX INFO: renamed from: b */
    public final void m6018b(int i11) {
        WeakReference weakReference;
        RecyclerView recyclerView;
        int i12 = this.f12169e;
        if (i12 == i11) {
            return;
        }
        this.f12169e = i11;
        if (i12 != -1) {
            if (this.f12170f == this.f12168d && (weakReference = this.f12171g) != null && (recyclerView = (RecyclerView) weakReference.get()) != null) {
                RecyclerView.ViewHolder viewHolderM1800R = recyclerView.m1800R(i12);
                RewindImageViewHolder rewindImageViewHolder = viewHolderM1800R instanceof RewindImageViewHolder ? (RewindImageViewHolder) viewHolderM1800R : null;
                if (rewindImageViewHolder != null) {
                    AnimatorSet animatorSet = rewindImageViewHolder.f12174w;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                    }
                    rewindImageViewHolder.f12174w = null;
                    RewindImageItemBinding rewindImageItemBinding = rewindImageViewHolder.f12173v;
                    RewindImageView rewindImageView = rewindImageItemBinding.f11960b;
                    FrameLayout frameLayout = rewindImageItemBinding.f11959a;
                    rewindImageView.setSelection(false);
                    frameLayout.setTranslationZ(0.0f);
                    frameLayout.setElevation(0.0f);
                    frameLayout.setScaleX(1.0f);
                    frameLayout.setScaleY(1.0f);
                    rewindImageItemBinding.f11960b.invalidate();
                }
            }
            notifyItemChanged(i12);
        }
        notifyItemChanged(i11);
        C0261d c0261d = this.f12167c;
        if (c0261d != null) {
            c0261d.invoke(Integer.valueOf(i11));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        AbstractC6405j.m14278f(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.f12171g = new WeakReference(recyclerView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i11) {
        RewindImageViewHolder holder = (RewindImageViewHolder) viewHolder;
        AbstractC6405j.m14278f(holder, "holder");
        Object obj = this.f3072a.f2921f.get(i11);
        AbstractC6405j.m14277e(obj, "getItem(...)");
        holder.mo6021q(i11, (Bitmap) obj);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i11) {
        return mo6017a(viewGroup);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        AbstractC6405j.m14278f(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        this.f12171g = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        RewindImageViewHolder holder = (RewindImageViewHolder) viewHolder;
        AbstractC6405j.m14278f(holder, "holder");
        AnimatorSet animatorSet = holder.f12174w;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        holder.f12174w = null;
        super.onViewRecycled(holder);
    }
}
