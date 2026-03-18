package com.socialmedio.SocialMedia.payload;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class NoteSheringRequest {
    private String title;

    private String content;


    private String authorEmail;
}
