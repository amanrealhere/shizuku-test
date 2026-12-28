package com.samsung.android.aidrawing.view.adapter;

import android.content.ClipData;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.content.FileProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.samsung.android.aidrawing.base.p054sa.AiDrawingSamsungAnalyticsUtils;
import com.samsung.android.aidrawing.base.p054sa.Event;
import com.samsung.android.aidrawing.common.Constants;
import com.samsung.android.aidrawing.common.utils.DisplayUtils;
import com.samsung.android.aidrawing.databinding.ResultImageLayoutBinding;
import com.samsung.android.aidrawing.imagen.utils.FileUtils;
import com.samsung.android.aidrawing.view.size.PageImageParams;
import com.samsung.android.aidrawing.view.size.PageImageParamsFactory;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.ViewOnDragListenerC2158f;
import com.samsung.android.app.smartcapture.R;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p012ab.ViewOnTouchListenerC0203o;
import p210i4.AbstractC5631e;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/aidrawing/view/adapter/ResultViewPagerAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/samsung/android/aidrawing/view/adapter/ResultViewPagerAdapter$ViewHolder;", "ViewHolder", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ResultViewPagerAdapter extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a */
    public final ArrayList f9551a;

    /* JADX INFO: renamed from: b */
    public ResultImageLayoutBinding f9552b;

    /* JADX INFO: renamed from: c */
    public final PageImageParams f9553c;

    /* JADX INFO: renamed from: d */
    public final ViewOnDragListenerC2158f f9554d;

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/view/adapter/ResultViewPagerAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public final class ViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: z */
        public static final /* synthetic */ int f9555z = 0;

        /* JADX INFO: renamed from: v */
        public final ResultImageLayoutBinding f9556v;

        /* JADX INFO: renamed from: w */
        public final ImageView f9557w;

        /* JADX INFO: renamed from: x */
        public int f9558x;

        /* JADX INFO: renamed from: y */
        public final /* synthetic */ ResultViewPagerAdapter f9559y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(ResultViewPagerAdapter resultViewPagerAdapter, ResultImageLayoutBinding binding) {
            super(binding.f25716e);
            AbstractC6405j.m14278f(binding, "binding");
            this.f9559y = resultViewPagerAdapter;
            this.f9556v = binding;
            ImageView resultImageView = binding.f8884i2;
            AbstractC6405j.m14277e(resultImageView, "resultImageView");
            this.f9557w = resultImageView;
        }
    }

    public ResultViewPagerAdapter(Context context, ArrayList arrayList) {
        this.f9551a = arrayList;
        PageImageParamsFactory.f9791a.getClass();
        this.f9553c = PageImageParamsFactory.m5121a(context);
        this.f9554d = new ViewOnDragListenerC2158f(1, context);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.f9551a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i11) {
        final ViewHolder holder = (ViewHolder) viewHolder;
        AbstractC6405j.m14278f(holder, "holder");
        Bitmap bitmap = (Bitmap) this.f9551a.get(i11);
        final ImageView imageView = holder.f9557w;
        View view = holder.f9556v.f25716e;
        view.setTag(Integer.valueOf(i11));
        if (bitmap == null) {
            imageView.setVisibility(8);
            return;
        }
        ResultViewPagerAdapter resultViewPagerAdapter = holder.f9559y;
        PageImageParams pageImageParams = resultViewPagerAdapter.f9553c;
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        layoutParams.width = pageImageParams.mo5115d();
        layoutParams.height = pageImageParams.mo5115d();
        imageView.setImageBitmap(bitmap);
        imageView.setVisibility(0);
        DisplayUtils.f8715a.getClass();
        if (DisplayUtils.m4895g()) {
            view.setOnDragListener(resultViewPagerAdapter.f9554d);
            imageView.setOnTouchListener(new ViewOnTouchListenerC0203o(4, holder));
            imageView.setOnLongClickListener(new View.OnLongClickListener() { // from class: df.a
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view2) throws IOException {
                    if (holder.f9558x <= 1) {
                        FileUtils fileUtils = FileUtils.f9329a;
                        ImageView imageView2 = imageView;
                        Context context = imageView2.getContext();
                        AbstractC6405j.m14277e(context, "getContext(...)");
                        AbstractC6405j.m14276d(view2, "null cannot be cast to non-null type android.widget.ImageView");
                        ImageView imageView3 = (ImageView) view2;
                        Drawable drawable = imageView3.getDrawable();
                        AbstractC6405j.m14276d(drawable, "null cannot be cast to non-null type android.graphics.drawable.BitmapDrawable");
                        Bitmap bitmap2 = ((BitmapDrawable) drawable).getBitmap();
                        AbstractC6405j.m14277e(bitmap2, "getBitmap(...)");
                        fileUtils.getClass();
                        File fileM4984a = FileUtils.m4984a(context, bitmap2, "image/jpg", System.currentTimeMillis() + "_ai_drawing_dnd_image.jpg");
                        Uri uriM814d = fileM4984a != null ? FileProvider.m814d(context, fileM4984a, "com.samsung.android.app.smartcapture.fileprovider") : null;
                        if (uriM814d != null) {
                            AiDrawingSamsungAnalyticsUtils.f8400a.getClass();
                            Event.f8423a.getClass();
                            AiDrawingSamsungAnalyticsUtils.m4794d(AiDrawingSamsungAnalyticsUtils.m4792b(Event.f8421S.f8449a, AiDrawingSamsungAnalyticsUtils.m4793c()));
                            imageView2.getContext().grantUriPermission("com.android.systemui", uriM814d, 3);
                            Constants.f8457a.getClass();
                            imageView3.startDragAndDrop(new ClipData(Constants.f8458b, new String[]{"image/jpg"}, new ClipData.Item(uriM814d)), new View.DragShadowBuilder(view2), view2, 257);
                        }
                    }
                    return true;
                }
            });
        } else {
            imageView.setOnTouchListener(null);
            imageView.setOnLongClickListener(null);
            view.setOnDragListener(null);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i11) {
        AbstractC6405j.m14278f(parent, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        int i12 = ResultImageLayoutBinding.f8883j2;
        ResultImageLayoutBinding resultImageLayoutBinding = (ResultImageLayoutBinding) AbstractC5631e.m13150c(layoutInflaterFrom, R.layout.result_image_layout, parent, false);
        AbstractC6405j.m14277e(resultImageLayoutBinding, "inflate(...)");
        this.f9552b = resultImageLayoutBinding;
        ResultImageLayoutBinding resultImageLayoutBinding2 = this.f9552b;
        if (resultImageLayoutBinding2 != null) {
            return new ViewHolder(this, resultImageLayoutBinding2);
        }
        AbstractC6405j.m14283k("binding");
        throw null;
    }
}
