package com.samsung.android.app.sdk.deepsky.objectcapture.utils;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Build;
import android.webkit.MimeTypeMap;
import com.samsung.android.app.sdk.deepsky.objectcapture.common.Rune;
import com.samsung.android.app.sdk.deepsky.objectcapture.logger.LibLogger;
import com.samsung.android.feature.SemFloatingFeature;
import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import com.samsung.android.sdk.scs.base.tasks.Task;
import com.samsung.android.sdk.scs.base.tasks.Tasks;
import com.samsung.android.sdk.scs.p071ai.AiServices;
import com.samsung.android.sdk.scs.p071ai.visual.c2pa.Action;
import com.samsung.android.sdk.scs.p071ai.visual.c2pa.C2paAction;
import com.samsung.android.sdk.scs.p071ai.visual.c2pa.C2paAssertion;
import com.samsung.android.sdk.scs.p071ai.visual.c2pa.C2paClient;
import com.samsung.android.sdk.scs.p071ai.visual.c2pa.C2paManifest;
import com.samsung.android.sdk.scs.p071ai.visual.c2pa.C2paResult;
import com.samsung.android.sdk.scs.p071ai.visual.c2pa.DigitalSourceType;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6864m;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p522w9.AbstractC11267qe;
import p563xu.AbstractC12102j;
import p566xx.AbstractC12165o;
import p578y9.AbstractC12399fd;
import p578y9.AbstractC12417gd;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bJ \u0010\t\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/objectcapture/utils/C2paEmbedder;", "", "<init>", "()V", "TAG", "", "softwareAgent", "context", "Landroid/content/Context;", "embed", "", "targetPath", "sourceUri", "Landroid/net/Uri;", "deepsky-sdk-objectcapture-9.5.9_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class C2paEmbedder {
    public static final C2paEmbedder INSTANCE = new C2paEmbedder();
    private static final String TAG = "C2paEmbedder";

    private C2paEmbedder() {
    }

    /* JADX WARN: Code duplicated, block: B:125:0x022c A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:148:0x0221 A[DONT_GENERATE, EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:150:0x01e3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:171:0x0217 A[DONT_GENERATE, EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:179:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x00e7 A[Catch: all -> 0x00e5, TryCatch #1 {all -> 0x00e5, blocks: (B:32:0x00c6, B:34:0x00d0, B:36:0x00da, B:49:0x00fe, B:43:0x00e7), top: B:146:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:48:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:80:0x0184 A[Catch: all -> 0x018d, TRY_ENTER, TryCatch #7 {all -> 0x018d, blocks: (B:80:0x0184, B:84:0x0197, B:86:0x01a7, B:91:0x01b2, B:92:0x01c2, B:94:0x01c8, B:95:0x01ce, B:83:0x018f), top: B:157:0x0182 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x018f A[Catch: all -> 0x018d, TryCatch #7 {all -> 0x018d, blocks: (B:80:0x0184, B:84:0x0197, B:86:0x01a7, B:91:0x01b2, B:92:0x01c2, B:94:0x01c8, B:95:0x01ce, B:83:0x018f), top: B:157:0x0182 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x01a7 A[Catch: all -> 0x018d, TryCatch #7 {all -> 0x018d, blocks: (B:80:0x0184, B:84:0x0197, B:86:0x01a7, B:91:0x01b2, B:92:0x01c2, B:94:0x01c8, B:95:0x01ce, B:83:0x018f), top: B:157:0x0182 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x01c2 A[Catch: all -> 0x018d, TryCatch #7 {all -> 0x018d, blocks: (B:80:0x0184, B:84:0x0197, B:86:0x01a7, B:91:0x01b2, B:92:0x01c2, B:94:0x01c8, B:95:0x01ce, B:83:0x018f), top: B:157:0x0182 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x01c8 A[Catch: all -> 0x018d, TryCatch #7 {all -> 0x018d, blocks: (B:80:0x0184, B:84:0x0197, B:86:0x01a7, B:91:0x01b2, B:92:0x01c2, B:94:0x01c8, B:95:0x01ce, B:83:0x018f), top: B:157:0x0182 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x01ce A[Catch: all -> 0x018d, TRY_LEAVE, TryCatch #7 {all -> 0x018d, blocks: (B:80:0x0184, B:84:0x0197, B:86:0x01a7, B:91:0x01b2, B:92:0x01c2, B:94:0x01c8, B:95:0x01ce, B:83:0x018f), top: B:157:0x0182 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:95:0x01ce, please report this as an issue */
    public final void embed(Context context, String targetPath, Uri sourceUri) {
        C2paClient c2PAClient;
        File fileCreateTempFile;
        String path;
        File fileCreateTempFile2;
        File file;
        Task<C2paResult> taskEmbedManifestToFile;
        C2paResult c2paResult;
        String lowerCase;
        String fileExtensionFromUrl;
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(targetPath, "targetPath");
        if (!Rune.INSTANCE.getSUPPORT_C2PA()) {
            LibLogger.m5252i(TAG, "embed skipped: not supported");
            return;
        }
        File file2 = null;
        try {
            C2paAssertion c2paAssertionBuild = new C2paAssertion.Builder().actions(AbstractC7333p.m15779i(new Action.Builder().action(C2paAction.C2PA_EDITED).softwareAgent(softwareAgent(context)).digitalSourceType(DigitalSourceType.HUMAN_EDITS).build())).build();
            String string = SemFloatingFeature.getInstance().getString("SEC_FLOATING_FEATURE_SETTINGS_CONFIG_BRAND_NAME");
            if (string == null) {
                string = "";
            }
            if (string.length() == 0) {
                string = Build.MODEL;
            }
            C2paManifest.Builder builder = new C2paManifest.Builder();
            AbstractC6405j.m14275c(string);
            String strBuild = builder.claimGenerator(string).addAssertion(c2paAssertionBuild).build();
            if (sourceUri == null) {
                path = null;
                fileCreateTempFile2 = null;
                file = new File(targetPath);
                fileCreateTempFile = File.createTempFile("c2pa", ".".concat(AbstractC12102j.m21533c(file)), file.getParentFile());
                try {
                    AbstractC6405j.m14275c(fileCreateTempFile);
                    AbstractC12102j.m21531a(file, fileCreateTempFile);
                    c2PAClient = AiServices.getC2PAClient(context);
                    try {
                        if (path != null) {
                            taskEmbedManifestToFile = c2PAClient.saveToCacheEmbedToFile(strBuild, fileCreateTempFile.getPath(), path, null);
                        } else {
                            taskEmbedManifestToFile = c2PAClient.embedManifestToFile(strBuild, fileCreateTempFile.getPath(), null, null);
                        }
                        c2paResult = (C2paResult) Tasks.await(taskEmbedManifestToFile, 5L, TimeUnit.SECONDS);
                        if (!c2paResult.isSuccess() && fileCreateTempFile.renameTo(file)) {
                            LibLogger.m5252i(TAG, "embed success: parent = " + (path != null));
                        } else if (c2paResult.isSuccess()) {
                            LibLogger.m5253w(TAG, "embed failed: replace");
                        } else {
                            LibLogger.m5253w(TAG, "embed failed: " + c2paResult.getError());
                        }
                        if (fileCreateTempFile2 != null) {
                            try {
                                fileCreateTempFile2.delete();
                            } catch (Throwable th2) {
                                AbstractC11267qe.m20541a(th2);
                            }
                        }
                        try {
                            fileCreateTempFile.delete();
                        } catch (Throwable th3) {
                            AbstractC11267qe.m20541a(th3);
                        }
                        if (c2PAClient == null) {
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        file2 = fileCreateTempFile2;
                        try {
                            LibLogger.m5250e(TAG, "embed error: " + th.getMessage());
                        } finally {
                            if (file2 != null) {
                                try {
                                    file2.delete();
                                } catch (Throwable th5) {
                                    AbstractC11267qe.m20541a(th5);
                                }
                            }
                            if (fileCreateTempFile != null) {
                                try {
                                    fileCreateTempFile.delete();
                                } catch (Throwable th6) {
                                    AbstractC11267qe.m20541a(th6);
                                }
                            }
                            if (c2PAClient != null) {
                                try {
                                    c2PAClient.release();
                                } catch (Throwable th7) {
                                    AbstractC11267qe.m20541a(th7);
                                }
                            }
                        }
                    }
                } catch (Throwable th8) {
                    th = th8;
                    c2PAClient = null;
                }
            } else {
                String scheme = sourceUri.getScheme();
                if (scheme != null) {
                    Locale ROOT = Locale.ROOT;
                    AbstractC6405j.m14277e(ROOT, "ROOT");
                    lowerCase = scheme.toLowerCase(ROOT);
                    AbstractC6405j.m14277e(lowerCase, "toLowerCase(...)");
                } else {
                    lowerCase = null;
                }
                if (AbstractC6405j.m14274b(lowerCase, "file")) {
                    path = sourceUri.getPath();
                    if (path == null || !new File(path).exists()) {
                        LibLogger.m5253w(TAG, "embed: source file missing");
                        path = null;
                        fileCreateTempFile2 = null;
                    } else {
                        fileCreateTempFile2 = null;
                    }
                    file = new File(targetPath);
                    fileCreateTempFile = File.createTempFile("c2pa", ".".concat(AbstractC12102j.m21533c(file)), file.getParentFile());
                    AbstractC6405j.m14275c(fileCreateTempFile);
                    AbstractC12102j.m21531a(file, fileCreateTempFile);
                    c2PAClient = AiServices.getC2PAClient(context);
                    if (path != null) {
                        taskEmbedManifestToFile = c2PAClient.saveToCacheEmbedToFile(strBuild, fileCreateTempFile.getPath(), path, null);
                    } else {
                        taskEmbedManifestToFile = c2PAClient.embedManifestToFile(strBuild, fileCreateTempFile.getPath(), null, null);
                    }
                    c2paResult = (C2paResult) Tasks.await(taskEmbedManifestToFile, 5L, TimeUnit.SECONDS);
                    if (!c2paResult.isSuccess()) {
                        if (c2paResult.isSuccess()) {
                            LibLogger.m5253w(TAG, "embed failed: replace");
                        } else {
                            LibLogger.m5253w(TAG, "embed failed: " + c2paResult.getError());
                        }
                    } else if (c2paResult.isSuccess()) {
                        LibLogger.m5253w(TAG, "embed failed: replace");
                    } else {
                        LibLogger.m5253w(TAG, "embed failed: " + c2paResult.getError());
                    }
                    if (fileCreateTempFile2 != null) {
                        fileCreateTempFile2.delete();
                    }
                    fileCreateTempFile.delete();
                    if (c2PAClient == null) {
                    }
                } else {
                    if (AbstractC6405j.m14274b(lowerCase, "content")) {
                        try {
                            String type = context.getContentResolver().getType(sourceUri);
                            if (type == null || (fileExtensionFromUrl = MimeTypeMap.getSingleton().getExtensionFromMimeType(type)) == null) {
                                fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(sourceUri.toString());
                                AbstractC6405j.m14275c(fileExtensionFromUrl);
                                if (fileExtensionFromUrl.length() > 0) {
                                    fileExtensionFromUrl = null;
                                }
                                if (fileExtensionFromUrl == null) {
                                    fileExtensionFromUrl = "jpg";
                                }
                            } else {
                                if (fileExtensionFromUrl.length() <= 0) {
                                    fileExtensionFromUrl = null;
                                }
                                if (fileExtensionFromUrl == null) {
                                    fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(sourceUri.toString());
                                    AbstractC6405j.m14275c(fileExtensionFromUrl);
                                    if (fileExtensionFromUrl.length() > 0) {
                                        fileExtensionFromUrl = null;
                                    }
                                    if (fileExtensionFromUrl == null) {
                                        fileExtensionFromUrl = "jpg";
                                    }
                                }
                            }
                            File file3 = new File(context.getCacheDir(), "c2pa_source");
                            file3.mkdirs();
                            fileCreateTempFile2 = File.createTempFile(TextConst.KEY_PARAM_SOURCE, ".".concat(fileExtensionFromUrl), file3);
                            try {
                                InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(sourceUri);
                                if (inputStreamOpenInputStream == null) {
                                    throw new IOException("null stream");
                                }
                                try {
                                    AbstractC6405j.m14275c(fileCreateTempFile2);
                                    FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile2);
                                    try {
                                        AbstractC12399fd.m21914a(inputStreamOpenInputStream, fileOutputStream);
                                        fileOutputStream.close();
                                        inputStreamOpenInputStream.close();
                                        path = fileCreateTempFile2.getPath();
                                    } catch (Throwable th9) {
                                        try {
                                            throw th9;
                                        } catch (Throwable th10) {
                                            AbstractC12417gd.m21935a(fileOutputStream, th9);
                                            throw th10;
                                        }
                                    }
                                } catch (Throwable th11) {
                                    try {
                                        throw th11;
                                    } catch (Throwable th12) {
                                        AbstractC12417gd.m21935a(inputStreamOpenInputStream, th11);
                                        throw th12;
                                    }
                                }
                            } catch (Throwable unused) {
                                try {
                                    LibLogger.m5253w(TAG, "embed: source copy failed");
                                    path = null;
                                    file = new File(targetPath);
                                    fileCreateTempFile = File.createTempFile("c2pa", ".".concat(AbstractC12102j.m21533c(file)), file.getParentFile());
                                    AbstractC6405j.m14275c(fileCreateTempFile);
                                    AbstractC12102j.m21531a(file, fileCreateTempFile);
                                    c2PAClient = AiServices.getC2PAClient(context);
                                    if (path != null) {
                                        taskEmbedManifestToFile = c2PAClient.saveToCacheEmbedToFile(strBuild, fileCreateTempFile.getPath(), path, null);
                                    } else {
                                        taskEmbedManifestToFile = c2PAClient.embedManifestToFile(strBuild, fileCreateTempFile.getPath(), null, null);
                                    }
                                    c2paResult = (C2paResult) Tasks.await(taskEmbedManifestToFile, 5L, TimeUnit.SECONDS);
                                    if (!c2paResult.isSuccess()) {
                                        if (c2paResult.isSuccess()) {
                                            LibLogger.m5253w(TAG, "embed failed: replace");
                                        } else {
                                            LibLogger.m5253w(TAG, "embed failed: " + c2paResult.getError());
                                        }
                                    } else if (c2paResult.isSuccess()) {
                                        LibLogger.m5253w(TAG, "embed failed: replace");
                                    } else {
                                        LibLogger.m5253w(TAG, "embed failed: " + c2paResult.getError());
                                    }
                                    if (fileCreateTempFile2 != null) {
                                        fileCreateTempFile2.delete();
                                    }
                                    fileCreateTempFile.delete();
                                    if (c2PAClient == null) {
                                    }
                                } catch (Throwable th13) {
                                    th = th13;
                                    c2PAClient = null;
                                    fileCreateTempFile = null;
                                    file2 = fileCreateTempFile2;
                                    LibLogger.m5250e(TAG, "embed error: " + th.getMessage());
                                }
                            }
                        } catch (Throwable unused2) {
                            fileCreateTempFile2 = null;
                        }
                    } else {
                        LibLogger.m5253w(TAG, "embed: unsupported source scheme");
                        path = null;
                        fileCreateTempFile2 = null;
                    }
                    file = new File(targetPath);
                    fileCreateTempFile = File.createTempFile("c2pa", ".".concat(AbstractC12102j.m21533c(file)), file.getParentFile());
                    AbstractC6405j.m14275c(fileCreateTempFile);
                    AbstractC12102j.m21531a(file, fileCreateTempFile);
                    c2PAClient = AiServices.getC2PAClient(context);
                    if (path != null) {
                        taskEmbedManifestToFile = c2PAClient.saveToCacheEmbedToFile(strBuild, fileCreateTempFile.getPath(), path, null);
                    } else {
                        taskEmbedManifestToFile = c2PAClient.embedManifestToFile(strBuild, fileCreateTempFile.getPath(), null, null);
                    }
                    c2paResult = (C2paResult) Tasks.await(taskEmbedManifestToFile, 5L, TimeUnit.SECONDS);
                    if (!c2paResult.isSuccess()) {
                        if (c2paResult.isSuccess()) {
                            LibLogger.m5253w(TAG, "embed failed: replace");
                        } else {
                            LibLogger.m5253w(TAG, "embed failed: " + c2paResult.getError());
                        }
                    } else if (c2paResult.isSuccess()) {
                        LibLogger.m5253w(TAG, "embed failed: replace");
                    } else {
                        LibLogger.m5253w(TAG, "embed failed: " + c2paResult.getError());
                    }
                    if (fileCreateTempFile2 != null) {
                        fileCreateTempFile2.delete();
                    }
                    fileCreateTempFile.delete();
                    if (c2PAClient == null) {
                    }
                }
            }
        } catch (Throwable th14) {
            th = th14;
            c2PAClient = null;
            fileCreateTempFile = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0045  */
    /* JADX WARN: Code duplicated, block: B:33:0x006f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0075  */
    /* JADX WARN: Code duplicated, block: B:68:0x0058 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final String softwareAgent(Context context) {
        Object objM20541a;
        String input;
        CharSequence charSequence;
        Object objM20541a2;
        String string;
        List listM15779i;
        AbstractC6405j.m14278f(context, "context");
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        String str = null;
        if (applicationInfo.labelRes != 0) {
            try {
                Configuration configuration = new Configuration(context.getResources().getConfiguration());
                configuration.setLocale(Locale.ENGLISH);
                objM20541a = context.createConfigurationContext(configuration).getString(applicationInfo.labelRes);
            } catch (Throwable th2) {
                objM20541a = AbstractC11267qe.m20541a(th2);
            }
            if (objM20541a instanceof C6864m) {
                objM20541a = null;
            }
            input = (String) objM20541a;
        } else {
            input = null;
        }
        if (input == null) {
            charSequence = applicationInfo.nonLocalizedLabel;
            if (charSequence != null && (string = charSequence.toString()) != null && !AbstractC12165o.m21648C(string)) {
                str = string;
            }
            if (str == null) {
                try {
                    objM20541a2 = context.getPackageManager().getApplicationLabel(applicationInfo).toString();
                } catch (Throwable th3) {
                    objM20541a2 = AbstractC11267qe.m20541a(th3);
                }
                if (objM20541a2 instanceof C6864m) {
                    objM20541a2 = "";
                }
                input = (String) objM20541a2;
            } else {
                input = str;
            }
        } else {
            if (AbstractC12165o.m21648C(input)) {
                input = null;
            }
            if (input == null) {
                charSequence = applicationInfo.nonLocalizedLabel;
                if (charSequence != null) {
                    str = string;
                }
                if (str == null) {
                    objM20541a2 = context.getPackageManager().getApplicationLabel(applicationInfo).toString();
                    if (objM20541a2 instanceof C6864m) {
                        objM20541a2 = "";
                    }
                    input = (String) objM20541a2;
                } else {
                    input = str;
                }
            }
        }
        Pattern patternCompile = Pattern.compile("\\s+");
        AbstractC6405j.m14277e(patternCompile, "compile(...)");
        AbstractC6405j.m14278f(input, "input");
        AbstractC12165o.m21658M(0);
        Matcher matcher = patternCompile.matcher(input);
        if (matcher.find()) {
            ArrayList arrayList = new ArrayList(10);
            int iEnd = 0;
            do {
                arrayList.add(input.subSequence(iEnd, matcher.start()).toString());
                iEnd = matcher.end();
            } while (matcher.find());
            arrayList.add(input.subSequence(iEnd, input.length()).toString());
            listM15779i = arrayList;
        } else {
            listM15779i = AbstractC7333p.m15779i(input.toString());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listM15779i) {
            String str2 = (String) obj;
            if (!AbstractC12165o.m21648C(str2) && !str2.equalsIgnoreCase("Samsung")) {
                arrayList2.add(obj);
            }
        }
        String strM15727O = AbstractC7332o.m15727O(arrayList2, " ", null, null, null, 62);
        if (AbstractC12165o.m21648C(strM15727O)) {
            return input;
        }
        Locale ROOT = Locale.ROOT;
        AbstractC6405j.m14277e(ROOT, "ROOT");
        String lowerCase = strM15727O.toLowerCase(ROOT);
        AbstractC6405j.m14277e(lowerCase, "toLowerCase(...)");
        if (lowerCase.length() <= 0) {
            return lowerCase;
        }
        StringBuilder sb2 = new StringBuilder();
        char cCharAt = lowerCase.charAt(0);
        String strValueOf = String.valueOf(cCharAt);
        AbstractC6405j.m14276d(strValueOf, "null cannot be cast to non-null type java.lang.String");
        String upperCase = strValueOf.toUpperCase(ROOT);
        AbstractC6405j.m14277e(upperCase, "toUpperCase(...)");
        if (upperCase.length() <= 1) {
            String strValueOf2 = String.valueOf(cCharAt);
            AbstractC6405j.m14276d(strValueOf2, "null cannot be cast to non-null type java.lang.String");
            String upperCase2 = strValueOf2.toUpperCase(ROOT);
            AbstractC6405j.m14277e(upperCase2, "toUpperCase(...)");
            if (upperCase.equals(upperCase2)) {
                upperCase = String.valueOf(Character.toTitleCase(cCharAt));
            }
        } else if (cCharAt != 329) {
            char cCharAt2 = upperCase.charAt(0);
            String strSubstring = upperCase.substring(1);
            AbstractC6405j.m14277e(strSubstring, "substring(...)");
            String lowerCase2 = strSubstring.toLowerCase(ROOT);
            AbstractC6405j.m14277e(lowerCase2, "toLowerCase(...)");
            upperCase = cCharAt2 + lowerCase2;
        }
        sb2.append((Object) upperCase);
        String strSubstring2 = lowerCase.substring(1);
        AbstractC6405j.m14277e(strSubstring2, "substring(...)");
        sb2.append(strSubstring2);
        return sb2.toString();
    }
}
