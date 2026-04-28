package se.iths.christoffer.labb1geminiapi.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class QAndA {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "questions", nullable = false)
    private String question;
    @Column(name = "answers", columnDefinition = "TEXT")
    private String answer;

    public QAndA() {
    }

    public QAndA(String question, String answer) {
        this.question = question;
        this.answer = answer;
    }
}
