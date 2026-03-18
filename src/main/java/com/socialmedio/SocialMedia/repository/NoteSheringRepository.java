package com.socialmedio.SocialMedia.repository;

import com.socialmedio.SocialMedia.entity.NoteShering;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NoteSheringRepository extends JpaRepository<NoteShering, Long> {

    NoteShering findByAuthorEmail (String authorEmail);
    NoteShering findByAuthorEmailOrId(String authorEmail,Long id);
}
