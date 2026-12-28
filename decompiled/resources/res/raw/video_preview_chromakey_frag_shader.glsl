#extension GL_OES_EGL_image_external : require
precision mediump float;

uniform vec3 uKeyColorHSVRangeMin;
uniform vec3 uKeyColorHSVRangeMax;
uniform float uSmoothness;

uniform samplerExternalOES sTexture;
varying vec2 texCoord;

vec3 rgb2hsv(vec3 rgb) {
    float maxComponent = max(rgb.r, max(rgb.g, rgb.b));
    float minComponent = min(rgb.r, min(rgb.g, rgb.b));
    float diff = maxComponent - minComponent;
    float hue = 0.0;
    if (maxComponent == rgb.r) {
        hue = 0.0 + (rgb.g - rgb.b) / diff;
    } else if (maxComponent == rgb.g) {
        hue = 2.0 + (rgb.b - rgb.r) / diff;
    } else if (maxComponent == rgb.b) {
        hue = 4.0 + (rgb.r - rgb.g) / diff;
    }
    hue = fract(hue / 6.0);
    float saturation = diff / maxComponent;
    float value = maxComponent;
    return vec3(hue, saturation, value);
}


void main() {
    vec4 textureColor = texture2D(sTexture, texCoord);
    vec3 hsvColor = rgb2hsv(textureColor.rgb);
    int isChromaKey = 0;

    // Check Hue.
    if (uKeyColorHSVRangeMin[0] > uKeyColorHSVRangeMax[0]) {
        if (hsvColor[0] <= uKeyColorHSVRangeMax[0] || uKeyColorHSVRangeMin[0] <= hsvColor[0]) {
            isChromaKey = 1;
        }
    } else {
        if (uKeyColorHSVRangeMin[0] <= hsvColor[0] && hsvColor[0] <= uKeyColorHSVRangeMax[0]) {
            isChromaKey = 1;
        }
    }

    // Check Saturation.
    if (isChromaKey == 1) {
        if (uKeyColorHSVRangeMin[1] <= hsvColor[1] && hsvColor[1] <= uKeyColorHSVRangeMax[1]) {
            isChromaKey = 1;
        } else {
            isChromaKey = 0;
        }
    }

    // Check Value.
    if (isChromaKey == 1) {
        if (uKeyColorHSVRangeMin[2] <= hsvColor[2] && hsvColor[2] <= uKeyColorHSVRangeMax[2]) {
            isChromaKey = 1;
        } else {
            isChromaKey = 0;
        }
    }

    if (isChromaKey == 1) {
        discard;
    }

    gl_FragColor = textureColor;
}