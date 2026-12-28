package com.samsung.android.lvmmanager.p065ai.direct;

import android.content.Context;
import android.graphics.Bitmap;
import com.samsung.android.app.bixby2.Constants;
import com.samsung.android.app.sdk.deepsky.contract.search.Contract;
import com.samsung.android.lvmmanager.p065ai.AIDelegate;
import com.samsung.android.lvmmanager.p065ai.connector.ConnectorSourceBase;
import com.samsung.android.lvmmanager.p065ai.direct.scs.ImageTypeBase64;
import com.samsung.android.lvmmanager.p065ai.response.ByteArrayJpegEncodedSender;
import com.samsung.android.lvmmanager.p065ai.response.ImageResponse;
import com.samsung.android.lvmmanager.p065ai.type.AIDrawingRequestContent;
import com.samsung.android.lvmmanager.p065ai.type.EditImageRequestContent;
import com.samsung.android.lvmmanager.p065ai.type.ImageToPromptRequestContent;
import com.samsung.android.lvmmanager.p065ai.type.SketchGuidedEditingRequestContent;
import com.samsung.android.lvmmanager.utils.GetKey;
import com.samsung.android.lvmmanager.utils.LogFilter;
import com.samsung.android.lvmmanager.utils.Utils;
import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import com.samsung.android.visual.p074ai.sdkcommon.image.ImageConst;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import kotlin.jvm.internal.AbstractC6405j;
import okhttp3.Call;
import okhttp3.Response;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p010a9.C0179d;
import p504vm.C10762a;
import p513vy.AbstractC10855c;
import p513vy.AbstractC10866h0;
import p513vy.C10852a0;
import p513vy.C10858d0;
import p513vy.C10884w;
import p513vy.C10887z;
import p513vy.InterfaceC10861f;

/* JADX INFO: loaded from: classes.dex */
public class GcloudHttp extends ConnectorSourceBase {
    public static final String FAIL_DESC = "FAIL";
    private static final String LOCATION = "us-central1";
    public static final String PROJECT_ID = "gen-lang-test1";
    private static final String TAG = "GcloudHttp";
    private volatile boolean mIsCanceled = false;
    private ImagenType mImagenType = ImagenType.TYPE_003;
    private boolean mForceAiDrawingEnabled = false;

    public enum ImagenType {
        TYPE_003("imagegeneration@003"),
        TYPE_006("imagegeneration@006");

        private String mImagenType;

        ImagenType(String type) {
            this.mImagenType = type;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.mImagenType;
        }
    }

    private void runAiDrawing(Context context, AIDrawingRequestContent mutableContent, AIDelegate.Callback callback) {
        LogFilter.m8460i(TAG, "@runAiDrawing");
        String strRunDescribeImage = runDescribeImage(context, mutableContent.getImageToPromptRequestContent(), callback);
        if (!strRunDescribeImage.equals(FAIL_DESC)) {
            System.currentTimeMillis();
            runEditImage006(context, mutableContent, callback, "Realistic photography. actual photography. high quality. high dpi.\n".concat(strRunDescribeImage));
        } else {
            AIDelegate.ResponseResult responseResult = new AIDelegate.ResponseResult();
            responseResult.isError = true;
            responseResult.errorMessage = "SAFETY_ERROR";
            Utils.sendErrorCallback(TAG, callback, AIDelegate.ERROR_TYPE.ERROR_SAFETY_FILTER, "SAFETY_FILTER", "5350");
        }
    }

    private void runEditImage006(Context context, EditImageRequestContent mutableContent, AIDelegate.Callback callback) {
        runEditImage006(context, mutableContent, callback, "background, empty, landscape, Scenery, Nothing, empty shadow, Desolate, inhabited, personfree, uninhabited, Unpopulated, Deserted, smooth, assimilate");
    }

    @Override // com.samsung.android.lvmmanager.p065ai.connector.ConnectorSource
    public void cancel() {
        LogFilter.m8460i(TAG, "@cancel");
        this.mIsCanceled = true;
    }

    @Override // com.samsung.android.lvmmanager.p065ai.connector.ConnectorSource
    public void request(Context context, AIDelegate.REQ_TYPE reqType, AIDelegate.RequestContent mutableContent, AIDelegate.Callback callback) {
        LogFilter.m8460i(TAG, "@request");
        if (this.mForceAiDrawingEnabled) {
            LogFilter.m8460i(TAG, "@request, mForceAiDrawingEnabled");
            runAiDrawing(context, (AIDrawingRequestContent) mutableContent, callback);
            return;
        }
        if (reqType == AIDelegate.REQ_TYPE.REQ_TYPE_EDIT_IMG) {
            if (this.mImagenType == ImagenType.TYPE_003) {
                runEditImage(context, (EditImageRequestContent) mutableContent, callback);
                return;
            } else {
                runEditImage006(context, (EditImageRequestContent) mutableContent, callback);
                return;
            }
        }
        if (reqType == AIDelegate.REQ_TYPE.REQ_TYPE_AI_DRAWING) {
            runAiDrawing(context, (AIDrawingRequestContent) mutableContent, callback);
            return;
        }
        LogFilter.m8460i(TAG, "@request, not supported request type " + reqType);
    }

    public String runDescribeImage(Context context, ImageToPromptRequestContent mutableContent, AIDelegate.Callback callback) {
        AbstractC10866h0 abstractC10866h0;
        LogFilter.m8460i(TAG, "@runDescribeImage");
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObject3 = new JSONObject();
            jSONObject.put("role", "user");
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("text", "Please describe about this. what is that, and pose of this, and how the shape is, as possibel as you can, and don't comment about style of this drawing.");
            jSONArray.put(jSONObject4);
            JSONObject jSONObject5 = new JSONObject();
            JSONObject jSONObject6 = new JSONObject();
            jSONObject5.put("inlineData", jSONObject6);
            jSONObject6.put("mimeType", "image/png");
            ArrayList<Bitmap> arrayList = mutableContent.inputImages;
            if (arrayList == null || arrayList.size() == 0) {
                LogFilter.m8460i(TAG, "@runDescribeImage, inputImages are null or empty");
                return FAIL_DESC;
            }
            jSONObject6.put("data", Utils.convertBitmapToBase64(mutableContent.inputImages.get(0)));
            jSONArray.put(jSONObject5);
            jSONObject.put("parts", jSONArray);
            jSONObject2.put("category", "HARM_CATEGORY_SEXUALLY_EXPLICIT");
            jSONObject2.put("threshold", "BLOCK_LOW_AND_ABOVE");
            jSONObject3.put("temperature", 0.4d);
            jSONObject3.put("topP", 1.0d);
            jSONObject3.put(TextConst.KEY_PARAM_TOP_K, 32);
            jSONObject3.put("maxOutputTokens", SpenSettingSelectionInfo.FIND_TYPE_TABLE);
            JSONObject jSONObject7 = new JSONObject();
            jSONObject7.put(Constants.BixbyResponse.CONTENTS, jSONObject);
            jSONObject7.put("safety_settings", jSONObject2);
            jSONObject7.put("generation_config", jSONObject3);
            C10887z c10887z = new C10887z();
            TimeUnit timeUnit = TimeUnit.SECONDS;
            c10887z.m20280a(200L, timeUnit);
            c10887z.m20281b(200L, timeUnit);
            c10887z.m20282c(200L, timeUnit);
            C10852a0 c10852a0 = new C10852a0(c10887z);
            Pattern pattern = C10884w.f43341d;
            C10884w c10884wM20242h = AbstractC10855c.m20242h("application/json");
            String content = jSONObject7.toString();
            AbstractC6405j.m14278f(content, "content");
            C10858d0 c10858d0M20237c = AbstractC10855c.m20237c(content, c10884wM20242h);
            String token = GetKey.getToken(context);
            C0179d c0179d = new C0179d(14);
            c0179d.m425P("https://us-central1-aiplatform.googleapis.com/v1/projects/gen-lang-test1/locations/us-central1/publishers/google/models/gemini-pro-vision:streamGenerateContent");
            c0179d.m414E(c10858d0M20237c);
            c0179d.m433f("Authorization", "Bearer " + token);
            c0179d.m433f("Content-Type", "application/json");
            try {
                Response responseM22686f = c10852a0.m20227b(c0179d.m434g()).m22686f();
                try {
                    String str = "";
                    if (!responseM22686f.m16616d() || (abstractC10866h0 = responseM22686f.f32781s) == null) {
                        LogFilter.m8459e(TAG, "@runDescribeImage, response error");
                    } else {
                        JSONArray jSONArray2 = new JSONArray(abstractC10866h0.m20248j());
                        for (int i11 = 0; i11 < jSONArray2.length(); i11++) {
                            JSONObject jSONObject8 = (JSONObject) ((JSONArray) ((JSONObject) jSONArray2.get(i11)).get("candidates")).get(0);
                            if (jSONObject8.has("finishReason") && jSONObject8.getString("finishReason").equals("SAFETY")) {
                                responseM22686f.close();
                                return FAIL_DESC;
                            }
                            str = str + ((JSONObject) ((JSONArray) ((JSONObject) jSONObject8.get("content")).get("parts")).get(0)).getString("text").toString();
                            LogFilter.m8460i(TAG, "@runDescribeImage, desc. " + str);
                        }
                    }
                    responseM22686f.close();
                    LogFilter.m8460i(TAG, "@runDescribeImage, response time : " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
                    return str;
                } catch (Throwable th2) {
                    try {
                        responseM22686f.close();
                        throw th2;
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                        throw th2;
                    }
                }
            } catch (IOException e2) {
                LogFilter.m8459e(TAG, "@runDescribeImage, response json ex. " + e2.getMessage());
                throw new RuntimeException(e2);
            }
        } catch (JSONException e11) {
            throw new RuntimeException(e11);
        }
    }

    @Override // com.samsung.android.lvmmanager.p065ai.connector.ConnectorSourceBase
    public void runEditImage(Context context, EditImageRequestContent mutableContent, final AIDelegate.Callback callback) {
        LogFilter.m8460i(TAG, "@runEditImage");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("prompt", "background, empty, landscape, Scenery, Nothing, empty shadow, Desolate, inhabited, personfree, uninhabited, Unpopulated, Deserted, smooth, assimilate");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("bytesBase64Encoded", Utils.convertBitmapToBase64(mutableContent.baseImage));
            jSONObject.put("image", jSONObject2);
            if (mutableContent.maskImage != null) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("bytesBase64Encoded", Utils.convertBitmapToBase64(mutableContent.maskImage));
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("image", jSONObject3);
                jSONObject.put(ImageConst.PARAM_MODE_WALLPAPER_MASK, jSONObject4);
            } else {
                LogFilter.m8460i(TAG, "no mask is detected");
            }
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(jSONObject);
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put("instances", jSONArray);
            JSONObject jSONObject6 = new JSONObject();
            jSONObject6.put("sampleCount", mutableContent.sampleCount);
            LogFilter.m8460i(TAG, "@runEditImage, sampleCount " + mutableContent.sampleCount);
            jSONObject6.put("negativePrompt", "person, girl, boy, woman, man, kids, animal, cat, dog, body, hands, legs, human, people, sitting, foot, feet, shoes, hair, shadow, face, eyes, nose, skin, jacket, pants, shirt, shorts, clothes, kind, iPhone, apple, notch screen");
            JSONObject jSONObject7 = new JSONObject();
            jSONObject7.put("mimeType", "image/jpeg");
            jSONObject7.put("compressionQuality", 94);
            jSONObject6.put("outputOptions", jSONObject7);
            JSONObject jSONObject8 = new JSONObject();
            jSONObject8.put("enableClamping", true);
            jSONObject8.put("baseSteps", 75);
            JSONArray jSONArray2 = new JSONArray();
            JSONObject jSONObject9 = new JSONObject();
            jSONObject9.put("pixels", 10);
            jSONObject9.put("diffusionT", 0.6d);
            JSONObject jSONObject10 = new JSONObject();
            jSONObject10.put("pixels", 15);
            jSONObject10.put("diffusionT", 0.3d);
            jSONArray2.put(jSONObject9);
            jSONArray2.put(jSONObject10);
            jSONObject8.put("bufferZones", jSONArray2);
            jSONObject6.put("editConfig", jSONObject8);
            jSONObject5.put("parameters", jSONObject6);
            C10887z c10887z = new C10887z();
            TimeUnit timeUnit = TimeUnit.SECONDS;
            c10887z.m20280a(200L, timeUnit);
            c10887z.m20281b(200L, timeUnit);
            c10887z.m20282c(200L, timeUnit);
            C10852a0 c10852a0 = new C10852a0(c10887z);
            Pattern pattern = C10884w.f43341d;
            C10884w c10884wM20242h = AbstractC10855c.m20242h("application/json");
            String content = jSONObject5.toString();
            AbstractC6405j.m14278f(content, "content");
            C10858d0 c10858d0M20237c = AbstractC10855c.m20237c(content, c10884wM20242h);
            String token = GetKey.getToken(context);
            C0179d c0179d = new C0179d(14);
            c0179d.m425P("https://us-central1-preprod-aiplatform.googleapis.com/v1/projects/gen-lang-test1/locations/us-central1/publishers/google/models/imagegeneration@003:predict");
            c0179d.m414E(c10858d0M20237c);
            c0179d.m433f("Authorization", "Bearer " + token);
            c0179d.m433f("Content-Type", "application/json");
            C10762a c10762aM434g = c0179d.m434g();
            final long jCurrentTimeMillis = System.currentTimeMillis();
            c10852a0.m20227b(c10762aM434g).m22685e(new InterfaceC10861f() { // from class: com.samsung.android.lvmmanager.ai.direct.GcloudHttp.1
                @Override // p513vy.InterfaceC10861f
                public void onFailure(Call call, IOException e2) {
                    e2.printStackTrace();
                    LogFilter.m8459e(GcloudHttp.TAG, e2.getMessage());
                    AIDelegate.ResponseResult responseResult = new AIDelegate.ResponseResult();
                    responseResult.isError = true;
                    responseResult.errorMessage = e2.getMessage();
                    callback.onResponse(AIDelegate.Callback.RESULT_CODE.ERROR, responseResult);
                }

                @Override // p513vy.InterfaceC10861f
                public void onResponse(Call call, Response response) throws IOException {
                    AIDelegate.ResponseResult responseResult;
                    StringBuilder sb2;
                    String strM20248j = response.f32781s.m20248j();
                    try {
                        JSONArray jSONArray3 = new JSONObject(strM20248j).getJSONArray("predictions");
                        ArrayList<String> arrayList = new ArrayList();
                        for (int i11 = 0; i11 < jSONArray3.length(); i11++) {
                            arrayList.add(jSONArray3.getJSONObject(i11).optString("bytesBase64Encoded"));
                        }
                        ArrayList<ImageResponse> arrayList2 = new ArrayList<>();
                        for (String str : arrayList) {
                            ImageResponse imageResponse = new ImageResponse();
                            imageResponse.setBase(new ImageTypeBase64(str));
                            arrayList2.add(imageResponse);
                        }
                        new ByteArrayJpegEncodedSender().sendBase64(arrayList2, callback, jCurrentTimeMillis);
                        sb2 = new StringBuilder("inference time = ");
                    } catch (JSONException e2) {
                        e2.printStackTrace();
                        AIDelegate.ResponseResult responseResult2 = null;
                        try {
                            String string = new JSONObject(strM20248j).getJSONObject("error").getString(Contract.MESSAGE);
                            responseResult = new AIDelegate.ResponseResult();
                            try {
                                responseResult.isError = true;
                                responseResult.errorMessage = e2.getMessage();
                                if (string.contains("policies")) {
                                    responseResult.errorMessage = "Policy Violation";
                                } else if (string.contains("response is blocked")) {
                                    responseResult.errorMessage = "Response is blocked. please feedback to google";
                                }
                                LogFilter.m8459e(GcloudHttp.TAG, "error msg = " + responseResult.errorMessage);
                            } catch (JSONException e11) {
                                e = e11;
                                responseResult2 = responseResult;
                                e.printStackTrace();
                                responseResult = responseResult2;
                                callback.onResponse(AIDelegate.Callback.RESULT_CODE.ERROR, responseResult);
                                sb2 = new StringBuilder("inference time = ");
                                sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                String string2 = sb2.toString();
                            }
                        } catch (JSONException e12) {
                            e = e12;
                        }
                        callback.onResponse(AIDelegate.Callback.RESULT_CODE.ERROR, responseResult);
                        sb2 = new StringBuilder("inference time = ");
                    } finally {
                        LogFilter.m8460i(GcloudHttp.TAG, "inference time = " + (System.currentTimeMillis() - jCurrentTimeMillis));
                    }
                    sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    String string3 = sb2.toString();
                }
            });
        } catch (JSONException e2) {
            throw new RuntimeException(e2);
        }
    }

    @Override // com.samsung.android.lvmmanager.p065ai.connector.ConnectorSourceBase
    public void runSketchGuidedEditing(Context context, SketchGuidedEditingRequestContent mutableContent, String description, AIDelegate.Callback callback) {
        runEditImage006(context, mutableContent, callback, description);
    }

    public void setForceAiDrawingEnable(boolean enable) {
        this.mForceAiDrawingEnabled = enable;
    }

    public void setImagenType(ImagenType type) {
        LogFilter.m8460i(TAG, "@setImagenType, " + type);
        this.mImagenType = type;
    }

    @Override // com.samsung.android.lvmmanager.p065ai.connector.ConnectorSource
    public void setTimeoutTime(int ms2) {
        LogFilter.m8460i(TAG, "@setTimeoutTime, not supported method");
    }

    private void runEditImage006(Context context, EditImageRequestContent mutableContent, final AIDelegate.Callback callback, String prompt) {
        LogFilter.m8460i(TAG, "@runEditImage006");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("prompt", prompt);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("bytesBase64Encoded", Utils.convertBitmapToBase64(mutableContent.baseImage));
            jSONObject.put("image", jSONObject2);
            if (mutableContent.maskImage != null) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("bytesBase64Encoded", Utils.convertBitmapToBase64(mutableContent.maskImage));
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("image", jSONObject3);
                jSONObject.put(ImageConst.PARAM_MODE_WALLPAPER_MASK, jSONObject4);
            } else {
                LogFilter.m8460i(TAG, "@runEditImage006, no mask is detected");
            }
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(jSONObject);
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put("instances", jSONArray);
            JSONObject jSONObject6 = new JSONObject();
            jSONObject6.put("sampleCount", mutableContent.sampleCount);
            LogFilter.m8460i(TAG, "@runEditImage006, sampleCount " + mutableContent.sampleCount);
            jSONObject6.put("negativePrompt", "cartoon. comic. frame. illustration.");
            JSONObject jSONObject7 = new JSONObject();
            jSONObject7.put("mimeType", "image/jpeg");
            jSONObject7.put("compressionQuality", 80);
            jSONObject6.put("outputOptions", jSONObject7);
            JSONObject jSONObject8 = new JSONObject();
            jSONObject8.put("editMode", "inpainting-insert");
            jSONObject8.put("guidanceScale", 500);
            jSONObject8.put("maskDilation", 0.01d);
            jSONObject6.put("editConfig", jSONObject8);
            jSONObject5.put("parameters", jSONObject6);
            C10887z c10887z = new C10887z();
            TimeUnit timeUnit = TimeUnit.SECONDS;
            c10887z.m20280a(200L, timeUnit);
            c10887z.m20281b(200L, timeUnit);
            c10887z.m20282c(200L, timeUnit);
            C10852a0 c10852a0 = new C10852a0(c10887z);
            Pattern pattern = C10884w.f43341d;
            C10884w c10884wM20242h = AbstractC10855c.m20242h("application/json");
            String content = jSONObject5.toString();
            AbstractC6405j.m14278f(content, "content");
            C10858d0 c10858d0M20237c = AbstractC10855c.m20237c(content, c10884wM20242h);
            String token = GetKey.getToken(context);
            C0179d c0179d = new C0179d(14);
            c0179d.m425P("https://us-central1-preprod-aiplatform.googleapis.com/v1/projects/gen-lang-test1/locations/us-central1/publishers/google/models/imagegeneration@006:predict");
            c0179d.m414E(c10858d0M20237c);
            c0179d.m433f("Authorization", "Bearer " + token);
            c0179d.m433f("Content-Type", "application/json");
            C10762a c10762aM434g = c0179d.m434g();
            final long jCurrentTimeMillis = System.currentTimeMillis();
            c10852a0.m20227b(c10762aM434g).m22685e(new InterfaceC10861f() { // from class: com.samsung.android.lvmmanager.ai.direct.GcloudHttp.2
                @Override // p513vy.InterfaceC10861f
                public void onFailure(Call call, IOException e2) {
                    LogFilter.m8460i(GcloudHttp.TAG, "@runEditImage006.onFailure, response time : " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
                    e2.printStackTrace();
                    LogFilter.m8459e(GcloudHttp.TAG, e2.getMessage());
                    AIDelegate.ResponseResult responseResult = new AIDelegate.ResponseResult();
                    responseResult.isError = true;
                    responseResult.errorMessage = e2.getMessage();
                    callback.onResponse(AIDelegate.Callback.RESULT_CODE.ERROR, responseResult);
                }

                @Override // p513vy.InterfaceC10861f
                public void onResponse(Call call, Response response) throws IOException {
                    AIDelegate.ResponseResult responseResult;
                    StringBuilder sb2;
                    LogFilter.m8460i(GcloudHttp.TAG, "@runEditImage006.onResponse, response time : " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
                    String strM20248j = response.f32781s.m20248j();
                    try {
                        JSONArray jSONArray2 = new JSONObject(strM20248j).getJSONArray("predictions");
                        ArrayList<String> arrayList = new ArrayList();
                        System.currentTimeMillis();
                        for (int i11 = 0; i11 < jSONArray2.length(); i11++) {
                            JSONObject jSONObject9 = jSONArray2.getJSONObject(i11);
                            jSONObject9.optString("mimeType");
                            arrayList.add(jSONObject9.optString("bytesBase64Encoded"));
                        }
                        ArrayList<ImageResponse> arrayList2 = new ArrayList<>();
                        for (String str : arrayList) {
                            ImageResponse imageResponse = new ImageResponse();
                            imageResponse.setBase(new ImageTypeBase64(str));
                            arrayList2.add(imageResponse);
                        }
                        new ByteArrayJpegEncodedSender().sendBase64(arrayList2, callback, jCurrentTimeMillis);
                        sb2 = new StringBuilder("@runEditImage006, inference time = ");
                    } catch (JSONException e2) {
                        e2.printStackTrace();
                        AIDelegate.ResponseResult responseResult2 = null;
                        try {
                            String string = new JSONObject(strM20248j).getJSONObject("error").getString(Contract.MESSAGE);
                            responseResult = new AIDelegate.ResponseResult();
                            try {
                                responseResult.isError = true;
                                responseResult.errorMessage = e2.getMessage();
                                if (string.contains("policies")) {
                                    responseResult.errorMessage = "Policy Violation";
                                } else if (string.contains("response is blocked")) {
                                    responseResult.errorMessage = "Response is blocked. please feedback to google";
                                }
                                LogFilter.m8459e(GcloudHttp.TAG, "@runEditImage006, error msg = " + responseResult.errorMessage);
                            } catch (JSONException e11) {
                                e = e11;
                                responseResult2 = responseResult;
                                e.printStackTrace();
                                responseResult = responseResult2;
                                callback.onResponse(AIDelegate.Callback.RESULT_CODE.ERROR, responseResult);
                                sb2 = new StringBuilder("@runEditImage006, inference time = ");
                                sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                String string2 = sb2.toString();
                            }
                        } catch (JSONException e12) {
                            e = e12;
                        }
                        callback.onResponse(AIDelegate.Callback.RESULT_CODE.ERROR, responseResult);
                        sb2 = new StringBuilder("@runEditImage006, inference time = ");
                    } finally {
                        LogFilter.m8460i(GcloudHttp.TAG, "@runEditImage006, inference time = " + (System.currentTimeMillis() - jCurrentTimeMillis));
                    }
                    sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    String string3 = sb2.toString();
                }
            });
        } catch (JSONException e2) {
            throw new RuntimeException(e2);
        }
    }
}
