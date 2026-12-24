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

package com.google.cloud.speech.v2;

// [START speech_v2_speech_phraseset_create]
import com.google.api.gax.rpc.AlreadyExistsException;
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.speech.v2.PhraseSet;
import com.google.cloud.speech.v2.SpeechClient;
import com.google.cloud.speech.v2.SpeechSettings;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class CreatePhraseSet {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String phraseSetId = "example-phrase_set_id";
    createPhraseSet(projectId, locationId, phraseSetId);
  }

  public static void createPhraseSet(String projectId, String locationId, String phraseSetId)
      throws Exception {
    SpeechSettings.Builder settingsBuilder = SpeechSettings.newBuilder();
    if (!"global".equals(locationId)) {
      settingsBuilder.setEndpoint(String.format("%s-speech.googleapis.com:443", locationId));
    }
    SpeechSettings settings = settingsBuilder.build();

    try (SpeechClient client = SpeechClient.create(settings)) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      PhraseSet phraseSet =
          PhraseSet.newBuilder()
              .setDisplayName("Example Phrase Set")
              .addPhrases(
                  PhraseSet.Phrase.newBuilder()
                      .setValue("example phrase")
                      .setBoost(10.0f)
                      .build())
              .build();

      PhraseSet response =
          client.createPhraseSetAsync(parent, phraseSet, phraseSetId).get(3, TimeUnit.MINUTES);
      System.out.println("Created phrase set: " + response.getName());
    } catch (AlreadyExistsException e) {
      System.err.println("Error: Specify a unique phrase set ID: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: CreatePhraseSet request failed for phrase set %s in location %s for project"
                  + " %s: %s",
              phraseSetId, locationId, projectId, e.getMessage()));
    } catch (ExecutionException e) {
      System.err.println(
          String.format(
              "Error: CreatePhraseSet operation failed for phrase set %s in location %s for project"
                  + " %s: %s",
              phraseSetId, locationId, projectId, e.getMessage()));
    } catch (InterruptedException e) {
      System.err.println(
          String.format(
              "Error: CreatePhraseSet operation was interrupted for phrase set %s in location %s"
                  + " for project %s: %s",
              phraseSetId, locationId, projectId, e.getMessage()));
      Thread.currentThread().interrupt();
    } catch (TimeoutException e) {
      System.err.println(
          String.format(
              "Error: CreatePhraseSet operation timed out for phrase set %s in location %s for"
                  + " project %s: %s",
              phraseSetId, locationId, projectId, e.getMessage()));
    } catch (IOException e) {
      System.err.println(
          String.format(
              "Error: Failed to create SpeechClient for project %s in location %s: %s",
              projectId, locationId, e.getMessage()));
    }
  }
}
// [END speech_v2_speech_phraseset_create]