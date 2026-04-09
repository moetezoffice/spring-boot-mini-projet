package com.devoir1.moetezbenyemna.devoir1.projection;

import org.springframework.data.rest.core.config.Projection;
import com.devoir1.moetezbenyemna.devoir1.entities.Song;

@Projection(name = "nomSong", types = {Song.class})
public interface SongProjection {
    String getNomSong();
}
