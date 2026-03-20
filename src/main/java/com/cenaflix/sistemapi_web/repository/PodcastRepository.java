package com.cenaflix.sistemapi_web.repository;

import com.cenaflix.sistemapi_web.model.Podcast;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PodcastRepository extends JpaRepository<Podcast, Long> {
}
