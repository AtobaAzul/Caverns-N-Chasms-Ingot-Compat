package net.atoba_azul.cc_compat.datagen.asset_gen;

import net.mehvahdjukaar.moonlight.api.resources.textures.Palette;
import net.mehvahdjukaar.moonlight.api.resources.textures.TextureImage;

public class CCCompatPaletteEditor {
    // Here Palette class use is shown
    public static Palette modifyPalette(TextureImage image) {
        //keeping this here in case we do need to modify palletes, but rn I'm keeping this empty.
        Palette originalPalette = Palette.fromImage(image);

        return originalPalette;
    }

}
