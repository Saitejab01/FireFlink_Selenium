package practice;

import com.google.cloud.speech.v1.RecognitionAudio;
import com.google.cloud.speech.v1.RecognitionConfig;
import com.google.cloud.speech.v1.RecognizeResponse;
import com.google.cloud.speech.v1.SpeechClient;
import com.google.cloud.speech.v1.SpeechRecognitionResult;
import com.google.protobuf.ByteString;

import java.io.FileInputStream;
import java.io.IOException;

public class FetchTextFromAudio {
    public static void main(String[] args) {
        // ✅ Update this path to point to your local WAV file
        String audioFilePath = "C:\\Users\\User\\Downloads\\output.wav";

        // ✅ Set this environment variable BEFORE running the program
        // set GOOGLE_APPLICATION_CREDENTIALS=C:\path\to\your\speech-key.json

        try (SpeechClient speechClient = SpeechClient.create()) {
            // Load the audio into memory
            ByteString audioBytes = ByteString.readFrom(new FileInputStream(audioFilePath));

            // Configure request with raw PCM audio (WAV) settings
            RecognitionConfig config = RecognitionConfig.newBuilder()
                    .setEncoding(RecognitionConfig.AudioEncoding.LINEAR16)
                    .setSampleRateHertz(16000) // Must match your WAV file
                    .setLanguageCode("en-US")
                    .build();

            RecognitionAudio audio = RecognitionAudio.newBuilder()
                    .setContent(audioBytes)
                    .build();

            // Perform the speech recognition request
            RecognizeResponse response = speechClient.recognize(config, audio);

            // Print the transcription result
            for (SpeechRecognitionResult result : response.getResultsList()) {
                System.out.println("Transcript: " + result.getAlternatives(0).getTranscript());
            }

        } catch (IOException e) {
            System.out.println("Error during speech recognition: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
