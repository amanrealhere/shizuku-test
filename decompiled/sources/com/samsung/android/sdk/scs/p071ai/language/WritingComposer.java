package com.samsung.android.sdk.scs.p071ai.language;

import android.content.Context;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.scs.base.feature.Feature;
import com.samsung.android.sdk.scs.base.tasks.Task;
import com.samsung.android.sdk.scs.base.utils.Log;
import com.samsung.android.sdk.scs.p071ai.language.service.AuthHeader;
import com.samsung.android.sdk.scs.p071ai.language.service.LanguageServiceExecutor;
import com.samsung.android.sdk.scs.p071ai.language.service.LanguageServiceExecutors;
import com.samsung.android.sdk.scs.p071ai.language.service.LlmServiceObserver2;
import com.samsung.android.sdk.scs.p071ai.language.service.LlmServiceRunnable;
import com.samsung.android.sivs.p073ai.sdkcommon.language.IWritingComposerService;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class WritingComposer {
    private static final String TAG = "WritingComposer";
    protected boolean isExternalServiceExecutor;
    protected LanguageServiceExecutor<IWritingComposerService> mServiceExecutor;

    public WritingComposer(Context context) {
        Log.m9289d(TAG, TAG);
        createExecutor(context);
    }

    private File createFolder(String str) {
        File file = new File(this.mServiceExecutor.context.getFilesDir().getAbsolutePath(), str);
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        Log.m9289d(TAG, "writing_composer folder creation failed");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$compose$0(WritingComposerInputParams writingComposerInputParams, AppInfo appInfo, Map map, LlmServiceObserver2 llmServiceObserver2) throws Throwable {
        Throwable th2;
        File fileCreateFolder;
        ParcelFileDescriptor parcelFileDescriptorOpen = null;
        try {
            try {
                if (writingComposerInputParams.getData() != null && (fileCreateFolder = createFolder("writing_composer")) != null) {
                    File file = new File(fileCreateFolder, "writing_composer_file");
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                        try {
                            fileOutputStream.write(writingComposerInputParams.getData());
                            parcelFileDescriptorOpen = ParcelFileDescriptor.open(file, 268435456);
                            fileOutputStream.close();
                        } catch (Throwable th3) {
                            try {
                                fileOutputStream.close();
                                throw th3;
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                                throw th3;
                            }
                        }
                    } catch (IOException e2) {
                        Log.m9291e(TAG, "datafile failure: " + e2.getMessage());
                    }
                }
                ParcelFileDescriptor parcelFileDescriptor = parcelFileDescriptorOpen;
                try {
                    if (writingComposerInputParams.getDynamicFormat().isEmpty() || writingComposerInputParams.getDynamicTone().isEmpty()) {
                        ((IWritingComposerService) this.mServiceExecutor.getService()).compose(new AuthHeader(appInfo).generateHeaderMap(this.mServiceExecutor.context), writingComposerInputParams.getInputText(), writingComposerInputParams.getDataMimeType(), parcelFileDescriptor, writingComposerInputParams.getFormat().name(), writingComposerInputParams.getTone().name(), writingComposerInputParams.getOutputSentenceCount(), llmServiceObserver2, map);
                    } else {
                        ((IWritingComposerService) this.mServiceExecutor.getService()).composeDynamicStyle(new AuthHeader(appInfo).generateHeaderMap(this.mServiceExecutor.context), writingComposerInputParams.getInputText(), writingComposerInputParams.getDataMimeType(), parcelFileDescriptor, writingComposerInputParams.getDynamicFormat(), writingComposerInputParams.getDynamicTone(), writingComposerInputParams.getOutputSentenceCount(), llmServiceObserver2, map);
                    }
                    if (parcelFileDescriptor != null) {
                        try {
                            parcelFileDescriptor.close();
                        } catch (IOException e11) {
                            Log.m9291e(TAG, "pfd close error: " + e11.getMessage());
                        }
                    }
                } catch (RemoteException e12) {
                    e = e12;
                    throw new RuntimeException(e);
                } catch (Throwable th5) {
                    th2 = th5;
                    parcelFileDescriptorOpen = parcelFileDescriptor;
                    if (parcelFileDescriptorOpen == null) {
                        throw th2;
                    }
                    try {
                        parcelFileDescriptorOpen.close();
                        throw th2;
                    } catch (IOException e13) {
                        Log.m9291e(TAG, "pfd close error: " + e13.getMessage());
                        throw th2;
                    }
                }
            } catch (Throwable th6) {
                th2 = th6;
            }
        } catch (RemoteException e14) {
            e = e14;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$compose$1(WritingComposerMultiInputParams writingComposerMultiInputParams, AppInfo appInfo, Map map, LlmServiceObserver2 llmServiceObserver2) {
        ArrayList<ParcelFileDescriptor> arrayList = new ArrayList();
        try {
            try {
                List<byte[]> dataList = writingComposerMultiInputParams.getDataList();
                File fileCreateFolder = createFolder("writing_composer");
                if (fileCreateFolder != null) {
                    for (int i11 = 0; i11 < dataList.size(); i11++) {
                        File file = new File(fileCreateFolder, "writing_composer_file_" + i11);
                        try {
                            FileOutputStream fileOutputStream = new FileOutputStream(file);
                            try {
                                fileOutputStream.write(dataList.get(i11));
                                arrayList.add(ParcelFileDescriptor.open(file, 268435456));
                                fileOutputStream.close();
                            } catch (Throwable th2) {
                                try {
                                    fileOutputStream.close();
                                } catch (Throwable th3) {
                                    th2.addSuppressed(th3);
                                }
                                throw th2;
                            }
                        } catch (IOException e2) {
                            Log.m9291e(TAG, "datafile failure: " + e2.getMessage());
                        }
                    }
                }
                ((IWritingComposerService) this.mServiceExecutor.getService()).compose2(new AuthHeader(appInfo).generateHeaderMap(this.mServiceExecutor.context), writingComposerMultiInputParams.getInputText(), writingComposerMultiInputParams.getDataMimeTypeList(), arrayList, writingComposerMultiInputParams.getFormat().name(), writingComposerMultiInputParams.getTone().name(), writingComposerMultiInputParams.getOutputSentenceCount(), llmServiceObserver2, map);
                for (ParcelFileDescriptor parcelFileDescriptor : arrayList) {
                    if (parcelFileDescriptor != null) {
                        try {
                            parcelFileDescriptor.close();
                        } catch (IOException e11) {
                            Log.m9291e(TAG, "pfd close error: " + e11.getMessage());
                        }
                    }
                }
            } catch (RemoteException e12) {
                throw new RuntimeException(e12);
            }
        } catch (Throwable th4) {
            for (ParcelFileDescriptor parcelFileDescriptor2 : arrayList) {
                if (parcelFileDescriptor2 != null) {
                    try {
                        parcelFileDescriptor2.close();
                    } catch (IOException e13) {
                        Log.m9291e(TAG, "pfd close error: " + e13.getMessage());
                    }
                }
            }
            throw th4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$release$2(LlmServiceObserver2 llmServiceObserver2) {
        try {
            ((IWritingComposerService) this.mServiceExecutor.getService()).unLoadModel();
            llmServiceObserver2.onNext(new ArrayList());
        } catch (RemoteException e2) {
            throw new RuntimeException(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$release$3(Task task) {
        AbstractC2834b.m8508y(this.mServiceExecutor, new StringBuilder("connected: "), TAG);
        this.mServiceExecutor.deInit();
    }

    public Task<Result> compose(AppInfo appInfo, WritingComposerInputParams writingComposerInputParams) {
        return compose(appInfo, writingComposerInputParams, new HashMap());
    }

    public void createExecutor(Context context) {
        this.mServiceExecutor = LanguageServiceExecutors.writingComposer(context);
        this.isExternalServiceExecutor = false;
    }

    public void release() {
        AbstractC2834b.m8508y(this.mServiceExecutor, new StringBuilder("release: "), TAG);
        if (Feature.checkFeature(this.mServiceExecutor.context, "FEATURE_SIVS_WRITING_COMPOSER_ONDEVICE") != 0) {
            this.mServiceExecutor.deInit();
            return;
        }
        LlmServiceRunnable llmServiceRunnable = new LlmServiceRunnable("FEATURE_SIVS_WRITING_COMPOSER", false, new C3011r(14, this), new C2994a(0));
        this.mServiceExecutor.execute(llmServiceRunnable);
        llmServiceRunnable.getTask().addOnCompleteListener(new C3005l(11, this));
    }

    public Task<Result> compose(AppInfo appInfo, WritingComposerInputParams writingComposerInputParams, Map<String, String> map) {
        String str = appInfo.getRequestType() == AppInfo.RequestType.CLOUD ? "FEATURE_SIVS_WRITING_COMPOSER" : "FEATURE_SIVS_WRITING_COMPOSER_ONDEVICE";
        if (this.isExternalServiceExecutor) {
            str = "FEATURE_SIVS_WRITING_COMPOSER_FOR_EXTERNAL";
        }
        LlmServiceRunnable llmServiceRunnable = new LlmServiceRunnable(str, appInfo.isStreamingMode(), new C2997d(this, writingComposerInputParams, appInfo, map, 9), new C2994a(0));
        this.mServiceExecutor.execute(llmServiceRunnable);
        return llmServiceRunnable.getTask();
    }

    public Task<Result> compose(AppInfo appInfo, WritingComposerMultiInputParams writingComposerMultiInputParams, Map<String, String> map) {
        String str = appInfo.getRequestType() == AppInfo.RequestType.CLOUD ? "FEATURE_SIVS_WRITING_COMPOSER" : "FEATURE_SIVS_WRITING_COMPOSER_ONDEVICE";
        if (this.isExternalServiceExecutor) {
            str = "FEATURE_SIVS_WRITING_COMPOSER_FOR_EXTERNAL";
        }
        LlmServiceRunnable llmServiceRunnable = new LlmServiceRunnable(str, appInfo.isStreamingMode(), new C2997d(this, writingComposerMultiInputParams, appInfo, map, 10), new C2994a(0));
        this.mServiceExecutor.execute(llmServiceRunnable);
        return llmServiceRunnable.getTask();
    }
}
