package com.samsung.android.livetranslation.task;

import android.util.Size;
import com.samsung.android.livetranslation.text.SceneText;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class ParaBlockData {
    int blockHeight;
    int blockWidth;
    ArrayList<SceneText> linesInBlock;
    SceneText paragraph;

    public ParaBlockData(ArrayList<SceneText> arrayList, SceneText sceneText) {
        this.linesInBlock = arrayList;
        this.paragraph = sceneText;
        Size sizeCalculateBlockDimensions = sceneText.calculateBlockDimensions();
        this.blockWidth = sizeCalculateBlockDimensions.getWidth();
        this.blockHeight = sizeCalculateBlockDimensions.getHeight();
    }
}
