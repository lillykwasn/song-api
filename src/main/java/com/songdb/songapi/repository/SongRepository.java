package com.songdb.songapi.repository;

import com.songdb.songapi.model.Song;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SongRepository extends JpaRepository<Song, Long> {
    // Spring will auto-generate CRUD methods
}
