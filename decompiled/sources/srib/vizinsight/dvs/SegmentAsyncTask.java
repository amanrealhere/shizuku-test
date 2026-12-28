package srib.vizinsight.dvs;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.AsyncTask;
import android.util.Log;
import android.util.Size;
import com.samsung.android.media.SemAsyncVideoFrameDecoder;
import com.samsung.android.motionphoto.utils.p066ex.MotionPhotoVideoUtils;
import com.samsung.android.sdk.globalpostprocmgr.parameter.IFormat;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Stack;
import java.util.concurrent.BlockingDeque;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.TimeUnit;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes2.dex */
public class SegmentAsyncTask extends AsyncTask<String, Integer, Void> {
    private static final String TAG = "DVS_SegmentAyncTask";
    Context mContext;
    int mCurrentIndex;
    DVSGIFConfig mDvsGifConfig;
    SegmentResultFileCreared mListener;
    String mResultPath;
    Boolean mResultSaved;
    float mTouchX;
    float mTouchY;
    Uri mUri;
    SemAsyncVideoFrameDecoder vfd;

    public SegmentAsyncTask(Context context, DVSGIFConfig dVSGIFConfig, Boolean bool, SegmentResultFileCreared segmentResultFileCreared) {
        Boolean bool2 = Boolean.FALSE;
        this.mResultSaved = bool2;
        this.vfd = null;
        this.mContext = context;
        this.mTouchX = dVSGIFConfig.getTouchX() / dVSGIFConfig.getScreenWidth();
        this.mTouchY = dVSGIFConfig.getTouchY() / dVSGIFConfig.getScreenHeight();
        if (bool.booleanValue() || (dVSGIFConfig.getTouchX() == -1 && dVSGIFConfig.getTouchY() == -1)) {
            this.mTouchX = -1.0f;
            this.mTouchY = -1.0f;
        }
        this.mUri = dVSGIFConfig.getUrl();
        this.mCurrentIndex = dVSGIFConfig.getCurrentIndex();
        if (dVSGIFConfig.getSavePath().equalsIgnoreCase("")) {
            this.mResultPath = Utils.getResultFilePath(context, dVSGIFConfig.getUrl());
        } else {
            String savePath = dVSGIFConfig.getSavePath();
            this.mResultPath = savePath;
            Log.d("SHARAD", savePath);
            File file = new File(this.mResultPath);
            Log.d("SHARAD", file.getParent());
            file.getParentFile().mkdirs();
        }
        this.mListener = segmentResultFileCreared;
        this.mDvsGifConfig = dVSGIFConfig;
        this.mResultSaved = bool2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$doInBackground$0(ArrayList arrayList, Size size, long j11, SemAsyncVideoFrameDecoder semAsyncVideoFrameDecoder) {
        Log.d(TAG, "onInitCompletingForward");
        try {
            startSemVideoDecoder(semAsyncVideoFrameDecoder, arrayList, size);
        } catch (IllegalStateException unused) {
            Log.d(TAG, "VFD onInitCompletedForward IllegalStateException");
        }
        Log.d(TAG, "onInitCompletedForward. Time taken : " + (System.currentTimeMillis() - j11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$doInBackground$1(BlockingDeque blockingDeque, long j11, SemAsyncVideoFrameDecoder semAsyncVideoFrameDecoder, Bitmap bitmap, int i11, int i12) {
        Log.d(TAG, "onVideoFrameForward. bitmap width(" + bitmap.getWidth() + "), height(" + bitmap.getHeight() + "), requestedTimeMs(" + i11 + "), frameTimeMs(" + i12 + ")");
        blockingDeque.add(bitmap);
        StringBuilder sb2 = new StringBuilder("onVideoFrameForward. Time taken for decode until this frame : ");
        sb2.append(System.currentTimeMillis() - j11);
        Log.d(TAG, sb2.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$doInBackground$2(ArrayList arrayList, Size size, long j11, SemAsyncVideoFrameDecoder semAsyncVideoFrameDecoder) {
        Log.d(TAG, "onInitCompletingBackward");
        try {
            startSemVideoDecoder(semAsyncVideoFrameDecoder, arrayList, size);
        } catch (IllegalStateException unused) {
            Log.d(TAG, "VFD onInitCompletingBackward IllegalStateException");
        }
        Log.d(TAG, "onInitCompletedBackward. Time taken : " + (System.currentTimeMillis() - j11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$doInBackground$3(Stack stack, long j11, SemAsyncVideoFrameDecoder semAsyncVideoFrameDecoder, Bitmap bitmap, int i11, int i12) {
        Log.d(TAG, "onVideoFrameForwardBackward. bitmap width(" + bitmap.getWidth() + "), height(" + bitmap.getHeight() + "), requestedTimeMs(" + i11 + "), frameTimeMs(" + i12 + ")");
        stack.push(bitmap);
        StringBuilder sb2 = new StringBuilder("onVideoFrameForwardBackward. Time taken for decode until this frame : ");
        sb2.append(System.currentTimeMillis() - j11);
        Log.d(TAG, sb2.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$doInBackground$4(ArrayList arrayList, Size size, long j11, SemAsyncVideoFrameDecoder semAsyncVideoFrameDecoder) {
        Log.d(TAG, "onInitCompletingBackward1");
        try {
            startSemVideoDecoder(semAsyncVideoFrameDecoder, arrayList, size);
        } catch (IllegalStateException unused) {
            Log.d(TAG, "VFD onInitCompletingBackward1 IllegalStateException");
        }
        Log.d(TAG, "onInitCompletedBackward1. Time taken : " + (System.currentTimeMillis() - j11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$doInBackground$5(Stack stack, long j11, SemAsyncVideoFrameDecoder semAsyncVideoFrameDecoder, Bitmap bitmap, int i11, int i12) {
        Log.d(TAG, "onVideoFrameForwardBackward1. bitmap width(" + bitmap.getWidth() + "), height(" + bitmap.getHeight() + "), requestedTimeMs(" + i11 + "), frameTimeMs(" + i12 + ")");
        stack.push(bitmap);
        StringBuilder sb2 = new StringBuilder("onVideoFrameForwardBackward1. Time taken for decode until this frame : ");
        sb2.append(System.currentTimeMillis() - j11);
        Log.d(TAG, sb2.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$doInBackground$6(CountDownLatch countDownLatch, SemAsyncVideoFrameDecoder semAsyncVideoFrameDecoder, int i11) {
        Log.d(TAG, "onDecodingCompletionBackward1. decoded frame count(" + i11 + ")");
        countDownLatch.countDown();
        try {
            semAsyncVideoFrameDecoder.reset();
        } catch (IllegalStateException unused) {
            Log.d(TAG, "VFD onDecodingCompletionBackward1 IllegalStateException");
        }
        semAsyncVideoFrameDecoder.release();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$doInBackground$7(CountDownLatch countDownLatch, final ArrayList arrayList, final CountDownLatch countDownLatch2, final Size size, final long j11, final Stack stack, File file, boolean z9, MotionPhotoVideoUtils.VideoInfo videoInfo, SemAsyncVideoFrameDecoder semAsyncVideoFrameDecoder, int i11) {
        Log.d(TAG, "onDecodingCompletionBackward. decoded frame count(" + i11 + ")");
        countDownLatch.countDown();
        try {
            semAsyncVideoFrameDecoder.reset();
            if (arrayList.isEmpty()) {
                countDownLatch2.countDown();
                return;
            }
            System.currentTimeMillis();
            semAsyncVideoFrameDecoder.setOnInitCompleteListener(new SemAsyncVideoFrameDecoder.OnInitCompleteListener() { // from class: srib.vizinsight.dvs.g
                public final void onInitCompleted(SemAsyncVideoFrameDecoder semAsyncVideoFrameDecoder2) {
                    this.f39150a.lambda$doInBackground$4(arrayList, size, j11, semAsyncVideoFrameDecoder2);
                }
            });
            semAsyncVideoFrameDecoder.setOnVideoFrameListener(new SemAsyncVideoFrameDecoder.OnVideoFrameListener() { // from class: srib.vizinsight.dvs.h
                public final void onVideoFrame(SemAsyncVideoFrameDecoder semAsyncVideoFrameDecoder2, Bitmap bitmap, int i12, int i13) {
                    SegmentAsyncTask.lambda$doInBackground$5(stack, j11, semAsyncVideoFrameDecoder2, bitmap, i12, i13);
                }
            });
            semAsyncVideoFrameDecoder.setOnDecodingCompleteListener(new SemAsyncVideoFrameDecoder.OnDecodingCompleteListener() { // from class: srib.vizinsight.dvs.i
                public final void onDecodingCompleted(SemAsyncVideoFrameDecoder semAsyncVideoFrameDecoder2, int i12) {
                    SegmentAsyncTask.lambda$doInBackground$6(countDownLatch2, semAsyncVideoFrameDecoder2, i12);
                }
            });
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                FileDescriptor fd2 = fileInputStream.getFD();
                Log.d(TAG, "onInitStartingBackward1");
                Log.d(TAG, "FD 3" + fd2.toString() + ", is valid - " + fd2.valid());
                try {
                    if (z9) {
                        semAsyncVideoFrameDecoder.init(fd2);
                    } else {
                        semAsyncVideoFrameDecoder.init(fd2, videoInfo.getVideoOffset(), videoInfo.getVideoLength());
                    }
                } catch (IllegalStateException unused) {
                    Log.d(TAG, "VFD onInitStartingBackward1 IllegalStateException");
                }
                Log.d(TAG, "onInitStartedBackward1");
                fileInputStream.close();
            } catch (IOException e2) {
                throw new RuntimeException(e2);
            }
        } catch (IllegalStateException unused2) {
            Log.d(TAG, "VFD onDecodingCompletionBackward IllegalStateException");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$doInBackground$8(int[] iArr, final ArrayList arrayList, final CountDownLatch countDownLatch, final CountDownLatch countDownLatch2, final Size size, final long j11, final Stack stack, final ArrayList arrayList2, final Stack stack2, final File file, final boolean z9, final MotionPhotoVideoUtils.VideoInfo videoInfo, SemAsyncVideoFrameDecoder semAsyncVideoFrameDecoder, int i11) {
        Log.d(TAG, "onDecodingCompletionForward. decoded frame count(" + i11 + ")");
        iArr[0] = i11;
        try {
            semAsyncVideoFrameDecoder.reset();
            if (arrayList.isEmpty()) {
                countDownLatch.countDown();
                countDownLatch2.countDown();
                return;
            }
            System.currentTimeMillis();
            semAsyncVideoFrameDecoder.setOnInitCompleteListener(new SemAsyncVideoFrameDecoder.OnInitCompleteListener() { // from class: srib.vizinsight.dvs.a
                public final void onInitCompleted(SemAsyncVideoFrameDecoder semAsyncVideoFrameDecoder2) {
                    this.f39115a.lambda$doInBackground$2(arrayList, size, j11, semAsyncVideoFrameDecoder2);
                }
            });
            semAsyncVideoFrameDecoder.setOnVideoFrameListener(new SemAsyncVideoFrameDecoder.OnVideoFrameListener() { // from class: srib.vizinsight.dvs.b
                public final void onVideoFrame(SemAsyncVideoFrameDecoder semAsyncVideoFrameDecoder2, Bitmap bitmap, int i12, int i13) {
                    SegmentAsyncTask.lambda$doInBackground$3(stack, j11, semAsyncVideoFrameDecoder2, bitmap, i12, i13);
                }
            });
            semAsyncVideoFrameDecoder.setOnDecodingCompleteListener(new SemAsyncVideoFrameDecoder.OnDecodingCompleteListener() { // from class: srib.vizinsight.dvs.c
                public final void onDecodingCompleted(SemAsyncVideoFrameDecoder semAsyncVideoFrameDecoder2, int i12) {
                    this.f39121a.lambda$doInBackground$7(countDownLatch, arrayList2, countDownLatch2, size, j11, stack2, file, z9, videoInfo, semAsyncVideoFrameDecoder2, i12);
                }
            });
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                FileDescriptor fd2 = fileInputStream.getFD();
                Log.d(TAG, "onInitStartingBackward");
                Log.d(TAG, "FD 2" + fd2.toString() + ", is valid - " + fd2.valid());
                try {
                    if (z9) {
                        semAsyncVideoFrameDecoder.init(fd2);
                    } else {
                        semAsyncVideoFrameDecoder.init(fd2, videoInfo.getVideoOffset(), videoInfo.getVideoLength());
                    }
                } catch (IllegalStateException unused) {
                    Log.d(TAG, "VFD onInitStartingBackward IllegalStateException");
                }
                Log.d(TAG, "onInitStartedBackward");
                fileInputStream.close();
            } catch (IOException e2) {
                throw new RuntimeException(e2);
            }
        } catch (IllegalStateException unused2) {
            Log.d(TAG, "VFD onDecodingCompletionForward IllegalStateException");
        }
    }

    private void startSemVideoDecoder(SemAsyncVideoFrameDecoder semAsyncVideoFrameDecoder, ArrayList<Integer> arrayList, Size size) {
        semAsyncVideoFrameDecoder.setTargetFrameTimeList(arrayList);
        semAsyncVideoFrameDecoder.setSeekOption(3);
        semAsyncVideoFrameDecoder.setPreferredCodec(1);
        semAsyncVideoFrameDecoder.setOutputImageSize(size.getWidth(), size.getHeight(), true);
        semAsyncVideoFrameDecoder.start();
    }

    private void stopDecoder(SemAsyncVideoFrameDecoder semAsyncVideoFrameDecoder, String str) {
        Log.w(TAG, str);
        if (semAsyncVideoFrameDecoder != null) {
            try {
                Log.w(TAG, str + "decoder stop called");
                semAsyncVideoFrameDecoder.stop();
            } catch (IllegalStateException unused) {
                Log.d(TAG, "Video decode not running.");
            }
            semAsyncVideoFrameDecoder.release();
        }
        DVSegmenter.cancellationFinished.countDown();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0458 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:102:0x045a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:105:0x0469  */
    /* JADX WARN: Code duplicated, block: B:109:0x04c8  */
    /* JADX WARN: Code duplicated, block: B:111:0x04d0  */
    /* JADX WARN: Code duplicated, block: B:114:0x0578 A[Catch: IllegalStateException -> 0x0590, IOException -> 0x0941, TRY_ENTER, TryCatch #2 {IllegalStateException -> 0x0590, blocks: (B:114:0x0578, B:115:0x057e), top: B:254:0x0576, outer: #10 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x057e A[Catch: IllegalStateException -> 0x0590, IOException -> 0x0941, TRY_LEAVE, TryCatch #2 {IllegalStateException -> 0x0590, blocks: (B:114:0x0578, B:115:0x057e), top: B:254:0x0576, outer: #10 }] */
    /* JADX WARN: Code duplicated, block: B:121:0x05a3  */
    /* JADX WARN: Code duplicated, block: B:123:0x05ab  */
    /* JADX WARN: Code duplicated, block: B:127:0x05b9  */
    /* JADX WARN: Code duplicated, block: B:131:0x05c4  */
    /* JADX WARN: Code duplicated, block: B:135:0x05e7  */
    /* JADX WARN: Code duplicated, block: B:141:0x0628  */
    /* JADX WARN: Code duplicated, block: B:143:0x0630  */
    /* JADX WARN: Code duplicated, block: B:147:0x065f  */
    /* JADX WARN: Code duplicated, block: B:149:0x0667  */
    /* JADX WARN: Code duplicated, block: B:152:0x066f  */
    /* JADX WARN: Code duplicated, block: B:156:0x067c  */
    /* JADX WARN: Code duplicated, block: B:160:0x069f  */
    /* JADX WARN: Code duplicated, block: B:164:0x06e1  */
    /* JADX WARN: Code duplicated, block: B:166:0x0700  */
    /* JADX WARN: Code duplicated, block: B:167:0x0702  */
    /* JADX WARN: Code duplicated, block: B:171:0x0728  */
    /* JADX WARN: Code duplicated, block: B:173:0x0730  */
    /* JADX WARN: Code duplicated, block: B:177:0x0759  */
    /* JADX WARN: Code duplicated, block: B:179:0x0761  */
    /* JADX WARN: Code duplicated, block: B:182:0x0769  */
    /* JADX WARN: Code duplicated, block: B:185:0x0773  */
    /* JADX WARN: Code duplicated, block: B:189:0x0798  */
    /* JADX WARN: Code duplicated, block: B:193:0x07d7  */
    /* JADX WARN: Code duplicated, block: B:195:0x07f4  */
    /* JADX WARN: Code duplicated, block: B:196:0x07f6  */
    /* JADX WARN: Code duplicated, block: B:202:0x085d  */
    /* JADX WARN: Code duplicated, block: B:203:0x086b  */
    /* JADX WARN: Code duplicated, block: B:206:0x089a  */
    /* JADX WARN: Code duplicated, block: B:217:0x08b7  */
    /* JADX WARN: Code duplicated, block: B:221:0x08e9  */
    /* JADX WARN: Code duplicated, block: B:223:0x090a  */
    /* JADX WARN: Code duplicated, block: B:224:0x090c  */
    /* JADX WARN: Code duplicated, block: B:279:0x0477 A[EDGE_INSN: B:279:0x0477->B:107:0x0477 BREAK  A[LOOP:1: B:95:0x044a->B:106:0x0474], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:283:0x05c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:284:0x05df A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:285:0x060a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:286:0x08e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:290:0x06d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:292:0x0672 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:293:0x0697 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:297:0x076c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:298:0x0790 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:299:0x07cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x042c  */
    /* JADX WARN: Code duplicated, block: B:93:0x043a  */
    /* JADX WARN: Code duplicated, block: B:97:0x044e  */
    /* JADX WARN: Instruction removed from duplicated block: B:131:0x05c4, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:156:0x067c, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:185:0x0773, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:189:0x0798, please report this as an issue */
    @Override // android.os.AsyncTask
    public Void doInBackground(String... strArr) {
        MediaMetadataRetriever mediaMetadataRetriever;
        boolean z9;
        int i11;
        MotionPhotoVideoUtils.VideoInfo videoInfo;
        int i12;
        int i13;
        final ArrayList arrayList;
        final ArrayList arrayList2;
        final ArrayList arrayList3;
        int i14;
        int i15;
        final Stack stack;
        final Stack stack2;
        int i16;
        LinkedBlockingDeque linkedBlockingDeque;
        DVS dvs;
        int i17;
        final int[] iArr;
        final CountDownLatch countDownLatch;
        final CountDownLatch countDownLatch2;
        FileInputStream fileInputStream;
        FileDescriptor fd2;
        int i18;
        int i19;
        char c11;
        int i21;
        int i22;
        long jCurrentTimeMillis;
        LinkedBlockingDeque linkedBlockingDeque2;
        Bitmap bitmap;
        FileInputStream fileInputStream2;
        int i23;
        DVS dvs2;
        int i24;
        CountDownLatch countDownLatch3;
        CountDownLatch countDownLatch4;
        DVS dvs3;
        int i25;
        int i26;
        int i27;
        FileInputStream fileInputStream3;
        int i28;
        int i29;
        String str;
        int i31;
        int i32;
        int iRound;
        String str2;
        Bitmap bitmap2;
        Bitmap bitmap3;
        int i33;
        int i34;
        int i35;
        Log.d(TAG, "DVSGenerateGIF URL : " + this.mUri + " touchX: " + this.mTouchX + " touchY :" + this.mTouchY + " currentFrameIndex : " + this.mCurrentIndex);
        StringBuilder sb2 = new StringBuilder("DVSGenerateGIF screenWidth : ");
        sb2.append(this.mDvsGifConfig.getScreenWidth());
        sb2.append(" screenHeight : ");
        sb2.append(this.mDvsGifConfig.getScreenHeight());
        Log.d(TAG, sb2.toString());
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        DVS segmenter = DVSegmenter.getSegmenter(new DVSConfig());
        if (isCancelled()) {
            stopDecoder(this.vfd, "Task is cancelled, not starting task.");
            return null;
        }
        segmenter.DVSSetMaxResolution(this.mDvsGifConfig.getMax_resolution());
        segmenter.reset_frame_counter();
        try {
            String filePath = Utils.getFilePath(this.mContext, this.mUri);
            if (filePath != null && !filePath.isEmpty()) {
                int iLastIndexOf = filePath.lastIndexOf(46);
                boolean z11 = true;
                String strSubstring = iLastIndexOf > 0 ? filePath.substring(iLastIndexOf + 1) : "";
                Log.d(TAG, "File Extension is : " + strSubstring);
                Log.d(TAG, "DVSGenerateGIF : filePath : " + filePath + "URI Parse : " + Uri.parse(filePath));
                final File file = new File(filePath);
                try {
                    FileInputStream fileInputStream4 = new FileInputStream(file);
                    FileDescriptor fd3 = fileInputStream4.getFD();
                    Log.d(TAG, "FD 0" + fd3.toString() + ", is valid - " + fd3.valid());
                    MediaMetadataRetriever mediaMetadataRetriever2 = new MediaMetadataRetriever();
                    MediaExtractor mediaExtractor = new MediaExtractor();
                    boolean z12 = strSubstring.equalsIgnoreCase("mov") || strSubstring.equalsIgnoreCase(IFormat.FORMAT_MP4);
                    String str3 = "durationUs";
                    if (z12) {
                        mediaMetadataRetriever2.setDataSource(fd3);
                        try {
                            mediaExtractor.setDataSource(fd3);
                            z9 = true;
                            videoInfo = null;
                            i11 = (int) (mediaExtractor.getTrackFormat(0).getLong("durationUs") / 1000);
                            mediaMetadataRetriever = mediaMetadataRetriever2;
                        } catch (IOException e2) {
                            throw new RuntimeException(e2);
                        }
                    } else {
                        MotionPhotoVideoUtils.VideoInfo videoDataPosition = MotionPhotoVideoUtils.getVideoDataPosition(file);
                        Log.d(TAG, "VideoInfo object : ".concat(String.valueOf(videoDataPosition)));
                        if (videoDataPosition != null) {
                            try {
                                if (Utils.getSEFDataPosition(new File(filePath)) == null) {
                                    Log.e(TAG, "Motion photo info null.Invalid MP");
                                    return null;
                                }
                                Log.d(TAG, "isMotionPhotoV2: " + String.valueOf(videoDataPosition.isMotionPhotoV2()));
                                Log.d(TAG, String.valueOf(videoDataPosition.getVideoLength()));
                                Log.d(TAG, String.valueOf(videoDataPosition.getVideoOffset()));
                                try {
                                    mediaMetadataRetriever2.setDataSource(fd3, videoDataPosition.getVideoOffset(), videoDataPosition.getVideoLength());
                                    mediaMetadataRetriever = mediaMetadataRetriever2;
                                    Log.d(TAG, "data source set for retriever");
                                    mediaExtractor.setDataSource(fd3, videoDataPosition.getVideoOffset(), videoDataPosition.getVideoLength());
                                    Log.d(TAG, "data source set for extractor");
                                    int trackCount = mediaExtractor.getTrackCount();
                                    int i36 = 0;
                                    int i37 = 0;
                                    while (i37 < trackCount) {
                                        MediaFormat trackFormat = mediaExtractor.getTrackFormat(i37);
                                        boolean z13 = z11;
                                        FileInputStream fileInputStream5 = fileInputStream4;
                                        if (trackFormat.getString("mime").startsWith("video/")) {
                                            Log.d(TAG, "Track format: " + i37);
                                            i36 = (int) (trackFormat.getLong(str3) / 1000);
                                        }
                                        i37++;
                                        str3 = str3;
                                        z11 = z13;
                                        fileInputStream4 = fileInputStream5;
                                    }
                                    z9 = z11;
                                    i11 = i36;
                                    videoInfo = videoDataPosition;
                                } catch (Exception e11) {
                                    Log.e(TAG, "Extractor error:" + e11.getMessage());
                                    stopDecoder(this.vfd, "Error in getting video metadata from MediaMetadataRetriever");
                                    return null;
                                }
                            } catch (Exception e12) {
                                Log.e(TAG, "MotionPhotoInfo error:" + e12.getMessage());
                                return null;
                            }
                        }
                    }
                    FileInputStream fileInputStream6 = fileInputStream4;
                    try {
                        String strExtractMetadata = mediaMetadataRetriever.extractMetadata(32);
                        Objects.requireNonNull(strExtractMetadata);
                        int i38 = Integer.parseInt(strExtractMetadata);
                        String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(9);
                        Objects.requireNonNull(strExtractMetadata2);
                        int i39 = Integer.parseInt(strExtractMetadata2);
                        String strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(19);
                        Objects.requireNonNull(strExtractMetadata3);
                        int i41 = Integer.parseInt(strExtractMetadata3);
                        String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(18);
                        Objects.requireNonNull(strExtractMetadata4);
                        int i42 = Integer.parseInt(strExtractMetadata4);
                        String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(24);
                        Objects.requireNonNull(strExtractMetadata5);
                        int i43 = Integer.parseInt(strExtractMetadata5);
                        MediaMetadataRetriever mediaMetadataRetriever3 = mediaMetadataRetriever;
                        final Size lowerResolution = Utils.getLowerResolution(i42, i41, i43, this.mDvsGifConfig.getMax_resolution());
                        try {
                            mediaMetadataRetriever3.release();
                            fileInputStream6.close();
                            double d11 = i38;
                            int i44 = (int) (d11 / (((double) i11) / 1000.0d));
                            int iRound2 = -1;
                            boolean z14 = (this.mDvsGifConfig.getFps() != -1 && i38 > this.mDvsGifConfig.getFps() * 3) ? z9 : false;
                            if (z14) {
                                iRound2 = Math.round(i38 / (i38 - (this.mDvsGifConfig.getFps() * 3)));
                            }
                            if (z14) {
                                i12 = (int) (((iRound2 - 1) / iRound2) * i38);
                            } else {
                                i12 = i38;
                            }
                            int indexFromTime = Utils.getIndexFromTime(this.mCurrentIndex, i38, i11);
                            this.mCurrentIndex = indexFromTime;
                            final boolean z15 = z12;
                            final MotionPhotoVideoUtils.VideoInfo videoInfo2 = videoInfo;
                            int i45 = (int) ((d11 / 5.0d) * 4.0d);
                            boolean z16 = indexFromTime >= i45 ? z9 : false;
                            Log.d(TAG, "DECODE-CONFIG : skip = " + z14);
                            Log.d(TAG, "DECODE-CONFIG : skip multiple = " + iRound2);
                            Log.d(TAG, "DECODE-CONFIG : frames to process = " + i12);
                            Log.d(TAG, "DECODE-CONFIG : selected index = " + this.mCurrentIndex);
                            Log.d(TAG, "DECODE-CONFIG : number of frames = " + i38);
                            Log.d(TAG, "DECODE-CONFIG : split index = " + i45);
                            Log.d(TAG, "DECODE-CONFIG : using second stack = " + z16);
                            Log.d(TAG, "DECODE-CONFIG : duration from retriever = " + i39);
                            Log.d(TAG, "DECODE-CONFIG : duration from extractor = " + i11);
                            Log.d(TAG, "DECODE-CONFIG : frame rate = " + i44);
                            Log.d(TAG, "DECODE-CONFIG : height = " + i41);
                            Log.d(TAG, "DECODE-CONFIG : width = " + i42);
                            Log.d(TAG, "DECODE-CONFIG : orientation = " + i43);
                            Log.d(TAG, "DECODE-CONFIG : smaller size = " + lowerResolution);
                            int i46 = 90;
                            if (i38 <= 90) {
                                i46 = i38;
                            } else {
                                int i47 = this.mCurrentIndex;
                                i13 = i47 - 45;
                                int i48 = i47 + 45;
                                if (i13 >= 0) {
                                    if (i48 > i38) {
                                        i13 = i47 - (90 - (i38 - i47));
                                        i46 = i38;
                                    } else {
                                        i46 = (i47 - i13) + i47;
                                    }
                                }
                                Log.d(TAG, "leftIndex - " + String.valueOf(i13) + ", rightIndex - " + String.valueOf(i46));
                                arrayList = new ArrayList();
                                arrayList2 = new ArrayList();
                                arrayList3 = new ArrayList();
                                i14 = this.mCurrentIndex;
                                while (i14 < i46) {
                                    int i49 = i46;
                                    if (z14 || ((i14 - this.mCurrentIndex) + 1) % iRound2 != 0) {
                                        arrayList.add(Integer.valueOf(Utils.getTimeFromIndex(i14, i38, i11, i44)));
                                    }
                                    i14++;
                                    i46 = i49;
                                }
                                while (true) {
                                    i15 = this.mCurrentIndex;
                                    if (i13 < i15) {
                                        break;
                                    }
                                    if (z14 || ((i13 - i15) + 1) % iRound2 != 0) {
                                        if (z16 || i13 >= i45) {
                                            arrayList2.add(Integer.valueOf(Utils.getTimeFromIndex(i13, i38, i11, i44)));
                                        } else {
                                            arrayList3.add(Integer.valueOf(Utils.getTimeFromIndex(i13, i38, i11, i44)));
                                        }
                                    }
                                    i13++;
                                }
                                Log.d(TAG, "DECODE-CONFIG : forward list size - " + String.valueOf(arrayList.size()));
                                Log.d(TAG, "DECODE-CONFIG : first backward list size - " + String.valueOf(arrayList2.size()));
                                Log.d(TAG, "DECODE-CONFIG : second backward list size - " + String.valueOf(arrayList3.size()));
                                if (isCancelled()) {
                                    stopDecoder(this.vfd, "Task is cancelled, not starting selected frame decoding.");
                                    return null;
                                }
                                final long jCurrentTimeMillis3 = System.currentTimeMillis();
                                this.vfd = new SemAsyncVideoFrameDecoder();
                                boolean z17 = z9;
                                CountDownLatch countDownLatch5 = new CountDownLatch(z17 ? 1 : 0);
                                CountDownLatch countDownLatch6 = new CountDownLatch(z17 ? 1 : 0);
                                final LinkedBlockingDeque linkedBlockingDeque3 = new LinkedBlockingDeque();
                                stack = new Stack();
                                int i51 = i12;
                                stack2 = new Stack();
                                this.vfd.setOnInitCompleteListener(new SemAsyncVideoFrameDecoder.OnInitCompleteListener() { // from class: srib.vizinsight.dvs.d
                                    public final void onInitCompleted(SemAsyncVideoFrameDecoder semAsyncVideoFrameDecoder) {
                                        this.f39131a.lambda$doInBackground$0(arrayList, lowerResolution, jCurrentTimeMillis3, semAsyncVideoFrameDecoder);
                                    }
                                });
                                this.vfd.setOnVideoFrameListener(new SemAsyncVideoFrameDecoder.OnVideoFrameListener() { // from class: srib.vizinsight.dvs.e
                                    public final void onVideoFrame(SemAsyncVideoFrameDecoder semAsyncVideoFrameDecoder, Bitmap bitmap4, int i52, int i53) {
                                        SegmentAsyncTask.lambda$doInBackground$1(linkedBlockingDeque3, jCurrentTimeMillis3, semAsyncVideoFrameDecoder, bitmap4, i52, i53);
                                    }
                                });
                                i16 = i11;
                                linkedBlockingDeque = linkedBlockingDeque3;
                                dvs = segmenter;
                                i17 = i51;
                                iArr = new int[]{-1};
                                countDownLatch = countDownLatch5;
                                countDownLatch2 = countDownLatch6;
                                this.vfd.setOnDecodingCompleteListener(new SemAsyncVideoFrameDecoder.OnDecodingCompleteListener() { // from class: srib.vizinsight.dvs.f
                                    public final void onDecodingCompleted(SemAsyncVideoFrameDecoder semAsyncVideoFrameDecoder, int i52) {
                                        this.f39137a.lambda$doInBackground$8(iArr, arrayList2, countDownLatch, countDownLatch2, lowerResolution, jCurrentTimeMillis3, stack, arrayList3, stack2, file, z15, videoInfo2, semAsyncVideoFrameDecoder, i52);
                                    }
                                });
                                try {
                                    fileInputStream = new FileInputStream(file);
                                    fd2 = fileInputStream.getFD();
                                    Log.d(TAG, "onInitStartingForward");
                                    Log.d(TAG, "FD 1" + fd2.toString() + ", is valid - " + fd2.valid());
                                    try {
                                        if (z15) {
                                            this.vfd.init(fd2);
                                        } else {
                                            this.vfd.init(fd2, videoInfo2.getVideoOffset(), videoInfo2.getVideoLength());
                                        }
                                    } catch (IllegalStateException unused) {
                                        Log.d(TAG, "VFD onInitStartingForward IllegalStateException");
                                    }
                                    Log.d(TAG, "onInitStartedForward");
                                    fileInputStream.close();
                                    if (isCancelled()) {
                                        stopDecoder(this.vfd, "Task is cancelled, not starting forward loop.");
                                        return null;
                                    }
                                    i18 = 0;
                                    i19 = 0;
                                    c11 = 0;
                                    while (true) {
                                        i21 = iArr[c11];
                                        if (i21 != -1 || i18 < i21) {
                                            if (i19 > 3) {
                                                Log.d(TAG, "Too many missing frames in a row. Stopping.");
                                            } else {
                                                Log.d(TAG, "Running forward loop for index - " + String.valueOf(i18));
                                                if (isCancelled()) {
                                                    stopDecoder(this.vfd, "Task is cancelled, breaking forward loop before decode.");
                                                    return null;
                                                }
                                                i22 = i17;
                                                publishProgress(Integer.valueOf((int) ((i18 * 100) / i22)));
                                                jCurrentTimeMillis = System.currentTimeMillis();
                                                try {
                                                    linkedBlockingDeque2 = linkedBlockingDeque;
                                                    bitmap = (Bitmap) linkedBlockingDeque2.poll(1L, TimeUnit.SECONDS);
                                                    if (bitmap == null) {
                                                        Log.d(TAG, "Video frame forward decoding timeout for index : " + String.valueOf(i18));
                                                        break;
                                                    }
                                                    fileInputStream2 = fileInputStream;
                                                    i23 = i18;
                                                    dvs2 = dvs;
                                                    i24 = i16;
                                                    StringBuilder sb3 = new StringBuilder("Frame to Bitmap forward decode time : ");
                                                    countDownLatch3 = countDownLatch;
                                                    countDownLatch4 = countDownLatch2;
                                                    sb3.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                                    Log.d(TAG, sb3.toString());
                                                    if (isCancelled()) {
                                                        stopDecoder(this.vfd, "Task is cancelled, breaking forward loop before segmentation.");
                                                        return null;
                                                    }
                                                    long jCurrentTimeMillis4 = System.currentTimeMillis();
                                                    int[] iArr2 = iArr;
                                                    if (dvs2.DVSGetSegment(bitmap, (int) (this.mTouchX * bitmap.getWidth()), (int) (this.mTouchY * bitmap.getHeight()), false)) {
                                                        i19 = 0;
                                                    } else {
                                                        i19++;
                                                    }
                                                    Log.d(TAG, "Frame forward Segment time : " + (System.currentTimeMillis() - jCurrentTimeMillis4));
                                                    i18 = i23 + 1;
                                                    c11 = (char) 0;
                                                    linkedBlockingDeque = linkedBlockingDeque2;
                                                    dvs = dvs2;
                                                    i16 = i24;
                                                    i17 = i22;
                                                    countDownLatch = countDownLatch3;
                                                    fileInputStream = fileInputStream2;
                                                    countDownLatch2 = countDownLatch4;
                                                    iArr = iArr2;
                                                } catch (InterruptedException e13) {
                                                    throw new RuntimeException(e13);
                                                }
                                            }
                                        }
                                        i22 = i17;
                                        break;
                                    }
                                    if (isCancelled()) {
                                        stopDecoder(this.vfd, "Task is cancelled, not waiting for stack to fill.");
                                        return null;
                                    }
                                    long jCurrentTimeMillis5 = System.currentTimeMillis();
                                    try {
                                        countDownLatch.await(2L, TimeUnit.SECONDS);
                                        dvs3 = dvs;
                                        dvs3.reset_frame_counter(false);
                                        StringBuilder sb4 = new StringBuilder("Backward stack wait time : ");
                                        i25 = i18;
                                        sb4.append(System.currentTimeMillis() - jCurrentTimeMillis5);
                                        Log.d(TAG, sb4.toString());
                                        if (isCancelled()) {
                                            stopDecoder(this.vfd, "Task is cancelled, not starting backward loop.");
                                            return null;
                                        }
                                        i26 = i25;
                                        i27 = 0;
                                        while (!stack.empty()) {
                                            if (i27 > 3) {
                                                Log.d(TAG, "Too many missing frames in a row. Stopping.");
                                                break;
                                            }
                                            Log.d(TAG, "Running backward loop for index - " + String.valueOf(i26));
                                            if (isCancelled()) {
                                                stopDecoder(this.vfd, "Task is cancelled, breaking backward loop before decode.");
                                                return null;
                                            }
                                            publishProgress(Integer.valueOf((int) ((i26 * 100) / i22)));
                                            long jCurrentTimeMillis6 = System.currentTimeMillis();
                                            bitmap3 = (Bitmap) stack.pop();
                                            StringBuilder sb5 = new StringBuilder("Frame to Bitmap backward decode time : ");
                                            i33 = i27;
                                            i34 = i26;
                                            sb5.append(System.currentTimeMillis() - jCurrentTimeMillis6);
                                            Log.d(TAG, sb5.toString());
                                            if (isCancelled()) {
                                                stopDecoder(this.vfd, "Task is cancelled, breaking backward loop before segmentation.");
                                                return null;
                                            }
                                            long jCurrentTimeMillis7 = System.currentTimeMillis();
                                            FileInputStream fileInputStream7 = fileInputStream;
                                            if (dvs3.DVSGetSegment(bitmap3, (int) (this.mTouchX * bitmap3.getWidth()), (int) (this.mTouchY * bitmap3.getHeight()), true)) {
                                                i35 = 0;
                                            } else {
                                                i35 = i33 + 1;
                                            }
                                            Log.d(TAG, "Frame backward Segment time : " + (System.currentTimeMillis() - jCurrentTimeMillis7));
                                            i26 = i34 + 1;
                                            i27 = i35;
                                            fileInputStream = fileInputStream7;
                                        }
                                        fileInputStream3 = fileInputStream;
                                        i28 = i27;
                                        i29 = i26;
                                        if (isCancelled()) {
                                            stopDecoder(this.vfd, "Task is cancelled, not waiting for stack 2 to fill.");
                                            return null;
                                        }
                                        long jCurrentTimeMillis8 = System.currentTimeMillis();
                                        try {
                                            str = "Too many missing frames in a row. Stopping.";
                                            countDownLatch2.await(1L, TimeUnit.SECONDS);
                                            Log.d(TAG, "Backward stack 2 wait time : " + (System.currentTimeMillis() - jCurrentTimeMillis8));
                                            if (isCancelled()) {
                                                stopDecoder(this.vfd, "Task is cancelled, not starting backward 2 loop.");
                                                return null;
                                            }
                                            i31 = i29;
                                            i32 = i28;
                                            while (!stack2.empty()) {
                                                if (i32 > 3) {
                                                    Log.d(TAG, str);
                                                    break;
                                                }
                                                str2 = str;
                                                Log.d(TAG, "Running backward 2 loop for index - " + String.valueOf(i31));
                                                if (isCancelled()) {
                                                    stopDecoder(this.vfd, "Task is cancelled, breaking backward 2 loop before decode.");
                                                    return null;
                                                }
                                                publishProgress(Integer.valueOf((int) ((i31 * 100) / i22)));
                                                long jCurrentTimeMillis9 = System.currentTimeMillis();
                                                bitmap2 = (Bitmap) stack2.pop();
                                                Log.d(TAG, "Frame to Bitmap backward 2 decode time : " + (System.currentTimeMillis() - jCurrentTimeMillis9));
                                                if (isCancelled()) {
                                                    stopDecoder(this.vfd, "Task is cancelled, breaking backward 2 loop before segmentation.");
                                                    return null;
                                                }
                                                long jCurrentTimeMillis10 = System.currentTimeMillis();
                                                if (dvs3.DVSGetSegment(bitmap2, (int) (this.mTouchX * bitmap2.getWidth()), (int) (this.mTouchY * bitmap2.getHeight()), true)) {
                                                    i32 = 0;
                                                } else {
                                                    i32++;
                                                }
                                                Log.d(TAG, "Frame backward 2 Segment time : " + (System.currentTimeMillis() - jCurrentTimeMillis10));
                                                i31++;
                                                str = str2;
                                            }
                                            Log.d(TAG, "Number of total frames processed - " + String.valueOf(i31));
                                            try {
                                                fileInputStream3.close();
                                                Log.d(TAG, " Segment processing time : " + (System.currentTimeMillis() - jCurrentTimeMillis2));
                                                Log.d(TAG, "doInBackground : mResultPath : " + this.mResultPath);
                                                long jCurrentTimeMillis11 = System.currentTimeMillis();
                                                if (i31 > 1) {
                                                    iRound = Math.round(i16 / ((i31 - 1) * 10.0f));
                                                } else {
                                                    iRound = 9;
                                                }
                                                AbstractC10177l0.m19454t(iRound, "CSPF : ", TAG);
                                                this.mResultSaved = Boolean.valueOf(dvs3.DVSQuramGenerateGIF(this.mResultPath, iRound));
                                                Log.d(TAG, " GIF Creation time : " + (System.currentTimeMillis() - jCurrentTimeMillis11));
                                                if (isCancelled()) {
                                                    stopDecoder(this.vfd, "Task is cancelled, but GIF is generated.");
                                                    return null;
                                                }
                                            } catch (IOException e14) {
                                                throw new RuntimeException(e14);
                                            }
                                        } catch (InterruptedException e15) {
                                            throw new RuntimeException(e15);
                                        }
                                    } catch (InterruptedException e16) {
                                        throw new RuntimeException(e16);
                                    }
                                } catch (IOException e17) {
                                    throw new RuntimeException(e17);
                                }
                            }
                            i13 = 0;
                            Log.d(TAG, "leftIndex - " + String.valueOf(i13) + ", rightIndex - " + String.valueOf(i46));
                            arrayList = new ArrayList();
                            arrayList2 = new ArrayList();
                            arrayList3 = new ArrayList();
                            i14 = this.mCurrentIndex;
                            while (i14 < i46) {
                                int i410 = i46;
                                if (z14) {
                                    arrayList.add(Integer.valueOf(Utils.getTimeFromIndex(i14, i38, i11, i44)));
                                } else {
                                    arrayList.add(Integer.valueOf(Utils.getTimeFromIndex(i14, i38, i11, i44)));
                                }
                                i14++;
                                i46 = i410;
                            }
                            while (true) {
                                i15 = this.mCurrentIndex;
                                if (i13 < i15) {
                                    break;
                                    break;
                                }
                                if (z14) {
                                    if (z16) {
                                        arrayList2.add(Integer.valueOf(Utils.getTimeFromIndex(i13, i38, i11, i44)));
                                    } else {
                                        arrayList2.add(Integer.valueOf(Utils.getTimeFromIndex(i13, i38, i11, i44)));
                                    }
                                } else if (z16) {
                                    arrayList2.add(Integer.valueOf(Utils.getTimeFromIndex(i13, i38, i11, i44)));
                                } else {
                                    arrayList2.add(Integer.valueOf(Utils.getTimeFromIndex(i13, i38, i11, i44)));
                                }
                                i13++;
                            }
                            Log.d(TAG, "DECODE-CONFIG : forward list size - " + String.valueOf(arrayList.size()));
                            Log.d(TAG, "DECODE-CONFIG : first backward list size - " + String.valueOf(arrayList2.size()));
                            Log.d(TAG, "DECODE-CONFIG : second backward list size - " + String.valueOf(arrayList3.size()));
                            if (isCancelled()) {
                                stopDecoder(this.vfd, "Task is cancelled, not starting selected frame decoding.");
                                return null;
                            }
                            final long jCurrentTimeMillis12 = System.currentTimeMillis();
                            this.vfd = new SemAsyncVideoFrameDecoder();
                            boolean z18 = z9;
                            CountDownLatch countDownLatch7 = new CountDownLatch(z18 ? 1 : 0);
                            CountDownLatch countDownLatch8 = new CountDownLatch(z18 ? 1 : 0);
                            final LinkedBlockingDeque linkedBlockingDeque4 = new LinkedBlockingDeque();
                            stack = new Stack();
                            int i52 = i12;
                            stack2 = new Stack();
                            this.vfd.setOnInitCompleteListener(new SemAsyncVideoFrameDecoder.OnInitCompleteListener() { // from class: srib.vizinsight.dvs.d
                                public final void onInitCompleted(SemAsyncVideoFrameDecoder semAsyncVideoFrameDecoder) {
                                    this.f39131a.lambda$doInBackground$0(arrayList, lowerResolution, jCurrentTimeMillis12, semAsyncVideoFrameDecoder);
                                }
                            });
                            this.vfd.setOnVideoFrameListener(new SemAsyncVideoFrameDecoder.OnVideoFrameListener() { // from class: srib.vizinsight.dvs.e
                                public final void onVideoFrame(SemAsyncVideoFrameDecoder semAsyncVideoFrameDecoder, Bitmap bitmap4, int i53, int i54) {
                                    SegmentAsyncTask.lambda$doInBackground$1(linkedBlockingDeque4, jCurrentTimeMillis12, semAsyncVideoFrameDecoder, bitmap4, i53, i54);
                                }
                            });
                            i16 = i11;
                            linkedBlockingDeque = linkedBlockingDeque4;
                            dvs = segmenter;
                            i17 = i52;
                            iArr = new int[]{-1};
                            countDownLatch = countDownLatch7;
                            countDownLatch2 = countDownLatch8;
                            this.vfd.setOnDecodingCompleteListener(new SemAsyncVideoFrameDecoder.OnDecodingCompleteListener() { // from class: srib.vizinsight.dvs.f
                                public final void onDecodingCompleted(SemAsyncVideoFrameDecoder semAsyncVideoFrameDecoder, int i53) {
                                    this.f39137a.lambda$doInBackground$8(iArr, arrayList2, countDownLatch, countDownLatch2, lowerResolution, jCurrentTimeMillis12, stack, arrayList3, stack2, file, z15, videoInfo2, semAsyncVideoFrameDecoder, i53);
                                }
                            });
                            fileInputStream = new FileInputStream(file);
                            fd2 = fileInputStream.getFD();
                            Log.d(TAG, "onInitStartingForward");
                            Log.d(TAG, "FD 1" + fd2.toString() + ", is valid - " + fd2.valid());
                            if (z15) {
                                this.vfd.init(fd2);
                            } else {
                                this.vfd.init(fd2, videoInfo2.getVideoOffset(), videoInfo2.getVideoLength());
                            }
                            Log.d(TAG, "onInitStartedForward");
                            fileInputStream.close();
                            if (isCancelled()) {
                                stopDecoder(this.vfd, "Task is cancelled, not starting forward loop.");
                                return null;
                            }
                            i18 = 0;
                            i19 = 0;
                            c11 = 0;
                            while (true) {
                                i21 = iArr[c11];
                                if (i21 != -1) {
                                    if (i19 > 3) {
                                        Log.d(TAG, "Too many missing frames in a row. Stopping.");
                                        i22 = i17;
                                        break;
                                    }
                                    Log.d(TAG, "Running forward loop for index - " + String.valueOf(i18));
                                    if (isCancelled()) {
                                        stopDecoder(this.vfd, "Task is cancelled, breaking forward loop before decode.");
                                        return null;
                                    }
                                    i22 = i17;
                                    publishProgress(Integer.valueOf((int) ((i18 * 100) / i22)));
                                    jCurrentTimeMillis = System.currentTimeMillis();
                                    linkedBlockingDeque2 = linkedBlockingDeque;
                                    bitmap = (Bitmap) linkedBlockingDeque2.poll(1L, TimeUnit.SECONDS);
                                    if (bitmap == null) {
                                        Log.d(TAG, "Video frame forward decoding timeout for index : " + String.valueOf(i18));
                                        break;
                                    }
                                    fileInputStream2 = fileInputStream;
                                    i23 = i18;
                                    dvs2 = dvs;
                                    i24 = i16;
                                    StringBuilder sb6 = new StringBuilder("Frame to Bitmap forward decode time : ");
                                    countDownLatch3 = countDownLatch;
                                    countDownLatch4 = countDownLatch2;
                                    sb6.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                    Log.d(TAG, sb6.toString());
                                    if (isCancelled()) {
                                        stopDecoder(this.vfd, "Task is cancelled, breaking forward loop before segmentation.");
                                        return null;
                                    }
                                    long jCurrentTimeMillis13 = System.currentTimeMillis();
                                    int[] iArr3 = iArr;
                                    if (dvs2.DVSGetSegment(bitmap, (int) (this.mTouchX * bitmap.getWidth()), (int) (this.mTouchY * bitmap.getHeight()), false)) {
                                        i19 = 0;
                                    } else {
                                        i19++;
                                    }
                                    Log.d(TAG, "Frame forward Segment time : " + (System.currentTimeMillis() - jCurrentTimeMillis13));
                                    i18 = i23 + 1;
                                    c11 = (char) 0;
                                    linkedBlockingDeque = linkedBlockingDeque2;
                                    dvs = dvs2;
                                    i16 = i24;
                                    i17 = i22;
                                    countDownLatch = countDownLatch3;
                                    fileInputStream = fileInputStream2;
                                    countDownLatch2 = countDownLatch4;
                                    iArr = iArr3;
                                } else {
                                    if (i19 > 3) {
                                        Log.d(TAG, "Too many missing frames in a row. Stopping.");
                                        i22 = i17;
                                        break;
                                    }
                                    Log.d(TAG, "Running forward loop for index - " + String.valueOf(i18));
                                    if (isCancelled()) {
                                        stopDecoder(this.vfd, "Task is cancelled, breaking forward loop before decode.");
                                        return null;
                                    }
                                    i22 = i17;
                                    publishProgress(Integer.valueOf((int) ((i18 * 100) / i22)));
                                    jCurrentTimeMillis = System.currentTimeMillis();
                                    linkedBlockingDeque2 = linkedBlockingDeque;
                                    bitmap = (Bitmap) linkedBlockingDeque2.poll(1L, TimeUnit.SECONDS);
                                    if (bitmap == null) {
                                        Log.d(TAG, "Video frame forward decoding timeout for index : " + String.valueOf(i18));
                                        break;
                                    }
                                    fileInputStream2 = fileInputStream;
                                    i23 = i18;
                                    dvs2 = dvs;
                                    i24 = i16;
                                    StringBuilder sb7 = new StringBuilder("Frame to Bitmap forward decode time : ");
                                    countDownLatch3 = countDownLatch;
                                    countDownLatch4 = countDownLatch2;
                                    sb7.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                    Log.d(TAG, sb7.toString());
                                    if (isCancelled()) {
                                        stopDecoder(this.vfd, "Task is cancelled, breaking forward loop before segmentation.");
                                        return null;
                                    }
                                    long jCurrentTimeMillis14 = System.currentTimeMillis();
                                    int[] iArr4 = iArr;
                                    if (dvs2.DVSGetSegment(bitmap, (int) (this.mTouchX * bitmap.getWidth()), (int) (this.mTouchY * bitmap.getHeight()), false)) {
                                        i19 = 0;
                                    } else {
                                        i19++;
                                    }
                                    Log.d(TAG, "Frame forward Segment time : " + (System.currentTimeMillis() - jCurrentTimeMillis14));
                                    i18 = i23 + 1;
                                    c11 = (char) 0;
                                    linkedBlockingDeque = linkedBlockingDeque2;
                                    dvs = dvs2;
                                    i16 = i24;
                                    i17 = i22;
                                    countDownLatch = countDownLatch3;
                                    fileInputStream = fileInputStream2;
                                    countDownLatch2 = countDownLatch4;
                                    iArr = iArr4;
                                }
                            }
                            if (isCancelled()) {
                                stopDecoder(this.vfd, "Task is cancelled, not waiting for stack to fill.");
                                return null;
                            }
                            long jCurrentTimeMillis15 = System.currentTimeMillis();
                            countDownLatch.await(2L, TimeUnit.SECONDS);
                            dvs3 = dvs;
                            dvs3.reset_frame_counter(false);
                            StringBuilder sb8 = new StringBuilder("Backward stack wait time : ");
                            i25 = i18;
                            sb8.append(System.currentTimeMillis() - jCurrentTimeMillis15);
                            Log.d(TAG, sb8.toString());
                            if (isCancelled()) {
                                stopDecoder(this.vfd, "Task is cancelled, not starting backward loop.");
                                return null;
                            }
                            i26 = i25;
                            i27 = 0;
                            while (!stack.empty()) {
                                if (i27 > 3) {
                                    Log.d(TAG, "Too many missing frames in a row. Stopping.");
                                    break;
                                }
                                Log.d(TAG, "Running backward loop for index - " + String.valueOf(i26));
                                if (isCancelled()) {
                                    stopDecoder(this.vfd, "Task is cancelled, breaking backward loop before decode.");
                                    return null;
                                }
                                publishProgress(Integer.valueOf((int) ((i26 * 100) / i22)));
                                long jCurrentTimeMillis16 = System.currentTimeMillis();
                                bitmap3 = (Bitmap) stack.pop();
                                StringBuilder sb9 = new StringBuilder("Frame to Bitmap backward decode time : ");
                                i33 = i27;
                                i34 = i26;
                                sb9.append(System.currentTimeMillis() - jCurrentTimeMillis16);
                                Log.d(TAG, sb9.toString());
                                if (isCancelled()) {
                                    stopDecoder(this.vfd, "Task is cancelled, breaking backward loop before segmentation.");
                                    return null;
                                }
                                long jCurrentTimeMillis17 = System.currentTimeMillis();
                                FileInputStream fileInputStream8 = fileInputStream;
                                if (dvs3.DVSGetSegment(bitmap3, (int) (this.mTouchX * bitmap3.getWidth()), (int) (this.mTouchY * bitmap3.getHeight()), true)) {
                                    i35 = 0;
                                } else {
                                    i35 = i33 + 1;
                                }
                                Log.d(TAG, "Frame backward Segment time : " + (System.currentTimeMillis() - jCurrentTimeMillis17));
                                i26 = i34 + 1;
                                i27 = i35;
                                fileInputStream = fileInputStream8;
                            }
                            fileInputStream3 = fileInputStream;
                            i28 = i27;
                            i29 = i26;
                            if (isCancelled()) {
                                stopDecoder(this.vfd, "Task is cancelled, not waiting for stack 2 to fill.");
                                return null;
                            }
                            long jCurrentTimeMillis18 = System.currentTimeMillis();
                            str = "Too many missing frames in a row. Stopping.";
                            countDownLatch2.await(1L, TimeUnit.SECONDS);
                            Log.d(TAG, "Backward stack 2 wait time : " + (System.currentTimeMillis() - jCurrentTimeMillis18));
                            if (isCancelled()) {
                                stopDecoder(this.vfd, "Task is cancelled, not starting backward 2 loop.");
                                return null;
                            }
                            i31 = i29;
                            i32 = i28;
                            while (!stack2.empty()) {
                                if (i32 > 3) {
                                    Log.d(TAG, str);
                                    break;
                                }
                                str2 = str;
                                Log.d(TAG, "Running backward 2 loop for index - " + String.valueOf(i31));
                                if (isCancelled()) {
                                    stopDecoder(this.vfd, "Task is cancelled, breaking backward 2 loop before decode.");
                                    return null;
                                }
                                publishProgress(Integer.valueOf((int) ((i31 * 100) / i22)));
                                long jCurrentTimeMillis19 = System.currentTimeMillis();
                                bitmap2 = (Bitmap) stack2.pop();
                                Log.d(TAG, "Frame to Bitmap backward 2 decode time : " + (System.currentTimeMillis() - jCurrentTimeMillis19));
                                if (isCancelled()) {
                                    stopDecoder(this.vfd, "Task is cancelled, breaking backward 2 loop before segmentation.");
                                    return null;
                                }
                                long jCurrentTimeMillis110 = System.currentTimeMillis();
                                if (dvs3.DVSGetSegment(bitmap2, (int) (this.mTouchX * bitmap2.getWidth()), (int) (this.mTouchY * bitmap2.getHeight()), true)) {
                                    i32 = 0;
                                } else {
                                    i32++;
                                }
                                Log.d(TAG, "Frame backward 2 Segment time : " + (System.currentTimeMillis() - jCurrentTimeMillis110));
                                i31++;
                                str = str2;
                            }
                            Log.d(TAG, "Number of total frames processed - " + String.valueOf(i31));
                            fileInputStream3.close();
                            Log.d(TAG, " Segment processing time : " + (System.currentTimeMillis() - jCurrentTimeMillis2));
                            Log.d(TAG, "doInBackground : mResultPath : " + this.mResultPath);
                            long jCurrentTimeMillis111 = System.currentTimeMillis();
                            if (i31 > 1) {
                                iRound = Math.round(i16 / ((i31 - 1) * 10.0f));
                            } else {
                                iRound = 9;
                            }
                            AbstractC10177l0.m19454t(iRound, "CSPF : ", TAG);
                            this.mResultSaved = Boolean.valueOf(dvs3.DVSQuramGenerateGIF(this.mResultPath, iRound));
                            Log.d(TAG, " GIF Creation time : " + (System.currentTimeMillis() - jCurrentTimeMillis111));
                            if (isCancelled()) {
                                stopDecoder(this.vfd, "Task is cancelled, but GIF is generated.");
                                return null;
                            }
                        } catch (IOException e18) {
                            throw new RuntimeException(e18);
                        }
                    } catch (NullPointerException e19) {
                        stopDecoder(this.vfd, "Error in getting video metadata from MediaMetadataRetriever: " + e19);
                        return null;
                    }
                } catch (IOException e21) {
                    throw new RuntimeException(e21);
                }
            }
            return null;
        } catch (URISyntaxException e22) {
            throw new RuntimeException(e22);
        }
    }

    @Override // android.os.AsyncTask
    public void onCancelled(Void r1) {
        super.onCancelled(r1);
        Log.d(TAG, "onCancelled");
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(Void r5) {
        Log.d(TAG, "onPostExecute");
        super.onPostExecute(r5);
        ResultInfo resultInfo = new ResultInfo();
        resultInfo.setGifPath(this.mResultPath);
        resultInfo.setResult(this.mResultSaved.booleanValue());
        this.mListener.onResultFileCreated(resultInfo);
    }

    @Override // android.os.AsyncTask
    public void onProgressUpdate(Integer... numArr) {
        this.mListener.onProgressUpdate(numArr[0]);
    }
}
