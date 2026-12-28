package com.samsung.android.app.smartcapture.aiassist.rewind;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.samsung.android.app.smartcapture.aiassist.databinding.RewindImageItemBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/rewind/RewindImageAdapterLargeScreen;", "Lcom/samsung/android/app/smartcapture/aiassist/rewind/RewindImageAdapter;", "RewindImageViewHolderLargeScreen", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class RewindImageAdapterLargeScreen extends RewindImageAdapter {

    /* JADX INFO: renamed from: h */
    public final Point f12179h;

    @Metadata(m14255d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00060\u0001R\u00020\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/rewind/RewindImageAdapterLargeScreen$RewindImageViewHolderLargeScreen;", "Lcom/samsung/android/app/smartcapture/aiassist/rewind/RewindImageAdapter$RewindImageViewHolder;", "Lcom/samsung/android/app/smartcapture/aiassist/rewind/RewindImageAdapter;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public final class RewindImageViewHolderLargeScreen extends RewindImageAdapter.RewindImageViewHolder {

        /* JADX INFO: renamed from: z */
        public final RewindImageItemBinding f12181z;

        public RewindImageViewHolderLargeScreen(RewindImageItemBinding rewindImageItemBinding) {
            super(rewindImageItemBinding);
            this.f12181z = rewindImageItemBinding;
        }

        @Override // com.samsung.android.app.smartcapture.aiassist.rewind.RewindImageAdapter.RewindImageViewHolder
        /* JADX INFO: renamed from: q */
        public final void mo6021q(int i11, Bitmap bitmap) {
            RewindImageItemBinding rewindImageItemBinding = this.f12181z;
            ViewGroup.LayoutParams layoutParams = rewindImageItemBinding.f11959a.getLayoutParams();
            Point point = RewindImageAdapterLargeScreen.this.f12179h;
            layoutParams.width = point.x;
            layoutParams.height = point.y;
            rewindImageItemBinding.f11959a.setLayoutParams(layoutParams);
            super.mo6021q(i11, bitmap);
        }
    }

    public RewindImageAdapterLargeScreen(Point point) {
        this.f12179h = point;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.rewind.RewindImageAdapter
    /* JADX INFO: renamed from: a */
    public final RewindImageAdapter.RewindImageViewHolder mo6017a(ViewGroup parent) {
        AbstractC6405j.m14278f(parent, "parent");
        return new RewindImageViewHolderLargeScreen(RewindImageItemBinding.m5956a(LayoutInflater.from(parent.getContext()), parent));
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.rewind.RewindImageAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i11) {
        return mo6017a(viewGroup);
    }
}
