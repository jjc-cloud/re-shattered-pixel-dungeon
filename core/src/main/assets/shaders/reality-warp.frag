#ifdef GL_ES
#ifdef GL_FRAGMENT_PRECISION_HIGH
precision highp float;
#else
precision mediump float;
#endif
#endif

varying vec2 vUV;
uniform sampler2D uTex;
uniform vec2 uAspect;
uniform float uProgress;
uniform float uPhase;
uniform float uColorOverlay;
uniform vec4 uHero;

const float INNER_COLOR_STRENGTH = 0.07;
const float OUTER_COLOR_STRENGTH = 0.15;

void main() {
    float strength = smoothstep(0.0, 0.16, uProgress)
            * (1.0 - smoothstep(0.76, 1.0, uProgress));
    float phase = uPhase;
    if (uColorOverlay > 0.5) {
        vec2 fromHero = (vUV - uHero.xy) * uHero.zw;
        float distanceInTiles = length(fromHero);
        vec2 screenPosition = fromHero / min(uHero.z, uHero.w);
        float screenRadius = length(screenPosition);
        float direction = abs(fromHero.x) > 0.0001
                ? atan(fromHero.y, fromHero.x) : sign(fromHero.y) * 1.5707963;
        vec2 drift = vec2(
            sin(dot(screenPosition, vec2(7.1, 5.3)) + 0.48 * phase),
            cos(dot(screenPosition, vec2(-4.8, 8.2)) - 0.31 * phase)
        );
        vec2 colorPosition = screenPosition + 0.19 * drift;
        float angle = direction + 5.0 * screenRadius - 0.21 * phase
                + 1.7 * sin(dot(colorPosition, vec2(13.0, 5.0)) - 0.32 * phase)
                + 1.5 * sin(dot(colorPosition, vec2(-7.0, 14.0)) + 0.27 * phase)
                + 0.6 * cos(dot(colorPosition, vec2(18.0, -12.0)) + 0.38 * phase);
        vec3 iridescence = 0.5 + 0.5 * cos(angle + vec3(0.0, 2.0944, 4.1888));
        iridescence = mix(vec3(0.5), iridescence, smoothstep(0.0, 1.0, distanceInTiles));
        float cloud = sin(dot(colorPosition, vec2(9.0, -7.0)) + 0.33 * phase)
                + 0.45 * cos(dot(colorPosition, vec2(6.0, 11.0)) - 0.25 * phase);
        float softness = mix(0.76, 1.0, smoothstep(-0.8, 0.65, cloud));
        float outerColor = smoothstep(1.5, 3.0, distanceInTiles);
        float colorStrength = mix(INNER_COLOR_STRENGTH, OUTER_COLOR_STRENGTH, outerColor);
        gl_FragColor = vec4(iridescence, colorStrength * strength * softness);
        return;
    }

    vec2 edge = smoothstep(vec2(0.0), vec2(0.07), min(vUV, 1.0 - vUV));
    vec2 wave = vec2(
        sin(24.0 * vUV.y + phase) + 0.32 * sin(17.0 * (vUV.x + vUV.y) - phase),
        0.6 * sin(19.0 * vUV.x - phase)
    );
    vec2 uv = vUV + 0.0075 * strength * edge.x * edge.y * uAspect * wave;
    gl_FragColor = vec4(texture2D(uTex, uv).rgb, 1.0);
}
