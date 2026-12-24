// Copyright 2026 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package com.google.cloud.speech.v1;

// [START speech_v1_speech_recognize]
import com.google.api.gax.rpc.ApiException;
import com.google.protobuf.ByteString;

public class Recognize {

  public static void main(String[] args) throws Exception {
    recognize();
  }

  public static void recognize() throws Exception {
    try (SpeechClient client = SpeechClient.create()) {
      RecognitionConfig config =
          RecognitionConfig.newBuilder()
              .setEncoding(RecognitionConfig.AudioEncoding.LINEAR16)
              .setSampleRateHertz(16000)
              .setLanguageCode("en-US")
              .build();

      // Audio bytes matching the linear 16-bit 16000 Hz configuration
      RecognitionAudio audio =
          RecognitionAudio.newBuilder()
              .setContent(ByteString.copyFrom(new byte[32000]))
              .build();

      try {
        RecognizeResponse response = client.recognize(config, audio);
        for (SpeechRecognitionResult result : response.getResultsList()) {
          for (SpeechRecognitionAlternative alternative : result.getAlternativesList()) {
            System.out.printf("Transcript: %s%n", alternative.getTranscript());
            System.out.printf("Confidence: %.2f%n", alternative.getConfidence());
          }
        }
      } catch (ApiException e) {
        System.err.println("Error: Recognize request failed: " + e.getMessage());
      }
    }
  }
}
// [END speech_v1_speech_recognize]