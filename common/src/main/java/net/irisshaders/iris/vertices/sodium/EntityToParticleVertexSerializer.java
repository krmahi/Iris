package net.irisshaders.iris.vertices.sodium;

import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import net.caffeinemc.mods.sodium.api.vertex.serializer.VertexSerializer;
import net.irisshaders.iris.uniforms.CapturedRenderingState;
import net.irisshaders.iris.vertices.IrisVertexFormats;
import org.lwjgl.system.MemoryUtil;

/**
 * Used when a mod renders an entity model with a particle render type, such as the water splashes from Subtle Effects.
 */
public class EntityToParticleVertexSerializer implements VertexSerializer {
	private static final int SRC_COLOR = IrisVertexFormats.getOffset(DefaultVertexFormat.ENTITY, DefaultVertexFormat.COLOR_SEMANTIC_NAME);
	private static final int SRC_UV0 = IrisVertexFormats.getOffset(DefaultVertexFormat.ENTITY, DefaultVertexFormat.UV0_SEMANTIC_NAME);
	private static final int SRC_UV2 = IrisVertexFormats.getOffset(DefaultVertexFormat.ENTITY, DefaultVertexFormat.UV2_SEMANTIC_NAME);
	private static final int SRC_STRIDE = DefaultVertexFormat.ENTITY.getVertexSize();

	private static final int DST_COLOR = IrisVertexFormats.getOffset(IrisVertexFormats.PARTICLE, DefaultVertexFormat.COLOR_SEMANTIC_NAME);
	private static final int DST_UV0 = IrisVertexFormats.getOffset(IrisVertexFormats.PARTICLE, DefaultVertexFormat.UV0_SEMANTIC_NAME);
	private static final int DST_UV2 = IrisVertexFormats.getOffset(IrisVertexFormats.PARTICLE, DefaultVertexFormat.UV2_SEMANTIC_NAME);
	private static final int DST_ENTITY = IrisVertexFormats.getOffset(IrisVertexFormats.PARTICLE, IrisVertexFormats.ENTITY_ATTRIBUTE);
	private static final int DST_STRIDE = IrisVertexFormats.PARTICLE.getVertexSize();

	@Override
	public void serialize(long src, long dst, int vertexCount) {
		int particle = CapturedRenderingState.INSTANCE.getCurrentRenderedParticle();

		for (int i = 0; i < vertexCount; i++) {
			// Position is the first attribute in both formats.
			MemoryUtil.memPutLong(dst, MemoryUtil.memGetLong(src));
			MemoryUtil.memPutInt(dst + 8, MemoryUtil.memGetInt(src + 8));
			MemoryUtil.memPutLong(dst + DST_UV0, MemoryUtil.memGetLong(src + SRC_UV0));
			MemoryUtil.memPutInt(dst + DST_COLOR, MemoryUtil.memGetInt(src + SRC_COLOR));
			MemoryUtil.memPutInt(dst + DST_UV2, MemoryUtil.memGetInt(src + SRC_UV2));
			MemoryUtil.memPutInt(dst + DST_ENTITY, particle);

			src += SRC_STRIDE;
			dst += DST_STRIDE;
		}
	}
}
