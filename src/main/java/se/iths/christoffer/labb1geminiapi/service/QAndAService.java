package se.iths.christoffer.labb1geminiapi.service;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import org.springframework.stereotype.Service;
import se.iths.christoffer.labb1geminiapi.model.QAndA;
import se.iths.christoffer.labb1geminiapi.repository.QAndARepository;

import java.util.List;

@Service
public class QAndAService {
    private final QAndARepository qAndARepository;

    public QAndAService(QAndARepository qAndARepository) {
        this.qAndARepository = qAndARepository;
    }

    public QAndA createQuestion(String prompt) {
        Client client = new Client();
        GenerateContentResponse respone = client.models.generateContent("gemini-3-flash-preview", prompt, null);
        QAndA qAndA = new QAndA(prompt, respone.text());
        return qAndARepository.save(qAndA);
    }

    public List<QAndA> getAllQandAs() {
        return qAndARepository.findAll();
    }
}
