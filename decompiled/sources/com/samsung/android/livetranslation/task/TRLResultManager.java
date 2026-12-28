package com.samsung.android.livetranslation.task;

import android.content.Context;
import com.samsung.android.livetranslation.text.KeyFrame;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class TRLResultManager {
    private Context mContext;
    private KeyFrame mKeyFrame;
    private TRLResultOrganizer mOrganizer;
    private List<String> mTRLResult;

    public TRLResultManager(Context context, KeyFrame keyFrame, List<String> list) {
        this.mKeyFrame = keyFrame;
        this.mTRLResult = list;
        this.mContext = context;
    }

    public TRLResultOrganizer getOrganizer() {
        VisionTRLResultOrganizer visionTRLResultOrganizer = new VisionTRLResultOrganizer(this.mContext, this.mKeyFrame, this.mTRLResult);
        this.mOrganizer = visionTRLResultOrganizer;
        return visionTRLResultOrganizer;
    }
}
