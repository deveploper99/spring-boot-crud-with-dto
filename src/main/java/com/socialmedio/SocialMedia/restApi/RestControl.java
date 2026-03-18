package com.socialmedio.SocialMedia.restApi;


import com.socialmedio.SocialMedia.entity.NoteShering;
import com.socialmedio.SocialMedia.payload.NoteSheringRequest;
import com.socialmedio.SocialMedia.payload.NoteSheringRespons;
import com.socialmedio.SocialMedia.service.NoteSheringService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class RestControl {

    @Autowired
    private NoteSheringService noteSheringService;

//    public NoteSheringService getNoteSheringService() {
//        return noteSheringService;
//    }

//    public void setNoteSheringService(NoteSheringService noteSheringService) {
//        this.noteSheringService = noteSheringService;
//    }

    @PostMapping
    public NoteSheringRespons create(@RequestBody NoteSheringRequest noteShering) {
        return noteSheringService.registerUser(noteShering);
    }

    @GetMapping("/id/{id}")
    public NoteSheringRespons findById(@PathVariable Long id) {
        return noteSheringService.findById(id);
    }
//
//    @GetMapping("/email/{authorEmail}")
//    public NoteShering authorEmail(@PathVariable String authorEmail) {
//        return noteSheringService.findbyEmail(authorEmail);
//    }

    @GetMapping
    public List<NoteSheringRespons> findAll() {
        return noteSheringService.findAll();
    }

//    @GetMapping("/search")
//    public NoteShering getByAuthorEmailOrId(@RequestParam(required = true) String authorEmail, @RequestParam(required = true) Long id) {
//        return noteSheringService.findbyemailOrId(authorEmail, id);
//    }
//
//    @PutMapping("/{id}")
//    public NoteShering updateData(@PathVariable Long id, @RequestBody NoteShering note) {
//        return noteSheringService.update(id, note);
//    }
//
//    @DeleteMapping("/{id}")
//    public String delete(@PathVariable Long id) {
//        return noteSheringService.delete(id);
//    }
}
