package com.socialmedio.SocialMedia.service;

import com.socialmedio.SocialMedia.entity.NoteShering;
import com.socialmedio.SocialMedia.payload.NoteSheringRequest;
import com.socialmedio.SocialMedia.payload.NoteSheringRespons;
import com.socialmedio.SocialMedia.repository.NoteSheringRepository;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

@AllArgsConstructor
@NoArgsConstructor
public class NoteSheringService {


    @Autowired
    private NoteSheringRepository noteSheringRepository;

    public NoteSheringRespons registerUser(NoteSheringRequest noteSheringRequest) {
        NoteShering note = new NoteShering();
        note.setTitle(noteSheringRequest.getTitle());
        note.setContent(noteSheringRequest.getContent());
        note.setAuthorEmail(noteSheringRequest.getAuthorEmail());

        NoteShering saveUser = noteSheringRepository.save(note);


        NoteSheringRespons noteResponse = new NoteSheringRespons();
        noteResponse.setTitle(saveUser.getTitle());
        noteResponse.setContent(saveUser.getContent());
        return noteResponse;
    }


//    public String create(NoteShering noteShering) {
//        noteSheringRepository.save(noteShering);
//        return "Note Create Successfully";
//    }

//    public NoteShering findbyId(Long id) {
//        return noteSheringRepository.findById(id).orElse(null);
//    }


    public NoteSheringRespons findById(Long id) {
        NoteShering noteShering = noteSheringRepository.findById(id).orElseThrow(() -> new RuntimeException("Note not found"));
        NoteSheringRespons respons = new NoteSheringRespons();
        respons.setTitle(noteShering.getTitle());
        respons.setContent(noteShering.getContent());
        return respons;
    }

//    public NoteShering findbyEmail(String authorEmail) {
//        return noteSheringRepository.findByAuthorEmail(authorEmail);
//
//    }

    public NoteSheringRespons findByEmail(String authorEmail){
        NoteShering noteShering = noteSheringRepository.findByAuthorEmail(authorEmail);
        NoteSheringRespons respons = new NoteSheringRespons();
        respons.setTitle(noteShering.getTitle());
        respons.setContent(noteShering.getContent());
        return respons;
    }

//    public NoteShering findbyemailOrId(String authorEmail, Long id) {
//        return noteSheringRepository.findByAuthorEmailOrId(authorEmail, id);
//    }

    public NoteSheringRespons findByEmailOrID(String authorEmail, Long id){
        NoteShering note = noteSheringRepository.findByAuthorEmailOrId(authorEmail,id);
        NoteSheringRespons respons = new NoteSheringRespons();
        respons.setTitle(note.getTitle());
        respons.setContent(note.getContent());
        return respons;
    }

//    public List<NoteShering> findAll() {
//
//        return noteSheringRepository.findAll();
//    }


    public List<NoteSheringRespons> findAll (){
        List<NoteShering> note = noteSheringRepository.findAll();
        return note.stream().map(notee ->{
            NoteSheringRespons res = new NoteSheringRespons();
            res.setTitle(notee.getTitle());
            res.setContent(notee.getContent());
            return res;
        }).toList();
    }

//    public NoteShering update(Long id, NoteShering newData) {
//        NoteShering oldData = noteSheringRepository.findById(id).orElse(null);
//        if (oldData != null) {
//            oldData.setTitle(newData.getTitle());
//            oldData.setContent(newData.getContent());
//            return noteSheringRepository.save(oldData);
//        }
//        return null;
//    }

    public NoteSheringRespons update (Long id,NoteSheringRequest newData){
    NoteShering oldData = noteSheringRepository.findById(id).orElse(null);
    if (oldData != null){
        oldData.setTitle(newData.getTitle());
        oldData.setContent(newData.getContent());
        oldData.setAuthorEmail(newData.getAuthorEmail());

        NoteShering updateNote = noteSheringRepository.save(oldData);
        NoteSheringRespons newNote = new NoteSheringRespons();
        newNote.setTitle(updateNote.getTitle());
        newNote.setContent(updateNote.getContent());
        return newNote;
    }
    return null;
    }


    public String delete(Long id) {
        noteSheringRepository.deleteById(id);
        return "Delete Successfully";
    }
}
