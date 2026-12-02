#version 330

uniform sampler2D InSampler;
uniform sampler2D PrevSampler;

layout(std140) uniform GhostConfig {
    float BlurAmount;
    float DoubleAmount;
    float DoubleOffset;
};

in vec2 texCoord;
out vec4 fragColor;

void main() {
    vec4 current = texture(InSampler, texCoord);
    vec4 shifted = texture(InSampler, texCoord + vec2(DoubleOffset, 0.0));
    vec3 base = mix(current.rgb, shifted.rgb, DoubleAmount);
    vec3 prev = texture(PrevSampler, texCoord).rgb;
    fragColor = vec4(mix(base, prev, BlurAmount), 1.0);
}
