package com.samsung.android.honeyboard.settings.common.search;

import android.text.TextUtils;
import android.view.View;
import androidx.preference.Preference;
import androidx.preference.PreferenceGroup;
import androidx.preference.PreferenceViewHolder;
import androidx.recyclerview.widget.RecyclerView;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.WiggleAnimationConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p261kb.RunnableC6343c;
import p303m5.C7195z;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J'\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0016\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u0018R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u001aR\u0016\u0010\u001b\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m14256d2 = {"Lcom/samsung/android/honeyboard/settings/common/search/HighlightablePreferenceGroupAdapter;", "Lm5/z;", "Landroidx/preference/PreferenceGroup;", "preferenceGroup", "", "mHighlightKey", "", "mHighlightRequested", "<init>", "(Landroidx/preference/PreferenceGroup;Ljava/lang/String;Z)V", "Landroidx/preference/PreferenceViewHolder;", "holder", "", WiggleAnimationConfig.KEY_POSITION, "", "applyHighlight", "(Landroidx/preference/PreferenceViewHolder;I)V", "onBindViewHolder", "Landroid/view/View;", "root", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "force", "requestHighlight", "(Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Z)V", "Ljava/lang/String;", "Z", "mHighlightPosition", "I", "Companion", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class HighlightablePreferenceGroupAdapter extends C7195z {
    public static final long DELAY_HIGHLIGHT_DURATION_MILLIS = 600;
    private String mHighlightKey;
    private int mHighlightPosition;
    private boolean mHighlightRequested;

    public HighlightablePreferenceGroupAdapter(PreferenceGroup preferenceGroup, String str, boolean z9) {
        super(preferenceGroup);
        this.mHighlightKey = str;
        this.mHighlightRequested = z9;
        this.mHighlightPosition = -1;
    }

    private final void applyHighlight(PreferenceViewHolder holder, int position) {
        View itemView = holder.f2861a;
        AbstractC6405j.m14277e(itemView, "itemView");
        itemView.setTag(getItem(position));
        if (position == this.mHighlightPosition) {
            itemView.postDelayed(new RunnableC6343c(13, itemView, this), 600L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void applyHighlight$lambda$0(View view, HighlightablePreferenceGroupAdapter highlightablePreferenceGroupAdapter) {
        if (view.getTag() instanceof Preference) {
            Object tag = view.getTag();
            AbstractC6405j.m14276d(tag, "null cannot be cast to non-null type androidx.preference.Preference");
            String str = ((Preference) tag).f2563Y;
            if (!TextUtils.isEmpty(str) && AbstractC6405j.m14274b(str, highlightablePreferenceGroupAdapter.mHighlightKey) && highlightablePreferenceGroupAdapter.mHighlightRequested) {
                if (view.getBackground() != null) {
                    view.getBackground().setHotspot(view.getWidth() / 2, view.getHeight() / 2);
                }
                view.setPressed(true);
                view.setPressed(false);
                highlightablePreferenceGroupAdapter.mHighlightPosition = -1;
                highlightablePreferenceGroupAdapter.mHighlightRequested = false;
                highlightablePreferenceGroupAdapter.mHighlightKey = "";
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestHighlight$lambda$0(HighlightablePreferenceGroupAdapter highlightablePreferenceGroupAdapter, RecyclerView recyclerView) {
        String str = highlightablePreferenceGroupAdapter.mHighlightKey;
        AbstractC6405j.m14275c(str);
        int preferenceAdapterPosition = highlightablePreferenceGroupAdapter.getPreferenceAdapterPosition(str);
        if (preferenceAdapterPosition < 0) {
            return;
        }
        recyclerView.m1790L0(preferenceAdapterPosition);
        highlightablePreferenceGroupAdapter.mHighlightPosition = preferenceAdapterPosition;
        highlightablePreferenceGroupAdapter.notifyItemChanged(preferenceAdapterPosition);
    }

    public final void requestHighlight(View root, RecyclerView recyclerView, boolean force) {
        AbstractC6405j.m14278f(root, "root");
        if (force) {
            this.mHighlightRequested = false;
        }
        if (this.mHighlightRequested || recyclerView == null || TextUtils.isEmpty(this.mHighlightKey)) {
            return;
        }
        this.mHighlightRequested = true;
        root.postDelayed(new RunnableC6343c(12, this, recyclerView), 600L);
    }

    @Override // p303m5.C7195z, androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(PreferenceViewHolder holder, int position) {
        AbstractC6405j.m14278f(holder, "holder");
        super.onBindViewHolder(holder, position);
        applyHighlight(holder, position);
    }
}
