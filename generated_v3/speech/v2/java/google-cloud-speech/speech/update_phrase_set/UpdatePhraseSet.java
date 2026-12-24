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

// [START speech_v2_speech_phraseset_update]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.speech.v2.PhraseSet;
import com.google.cloud.speech.v2.PhraseSetName;
import com.google.cloud.speech.v2.SpeechClient;
import com.google.cloud.speech.v2.SpeechSettings;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class UpdatePhraseSet {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String phraseSetId = "example-phrase_set_id";
    if (args.length >= 3) {
      projectId = args[0];
      locationId = args[1];
      phraseSetId = args[2];
    }
    updatePhraseSet(projectId, locationId, phraseSetId);
  }

  public static void updatePhraseSet(String projectId, String locationId, String phraseSetId)
      throws Exception {
    SpeechSettings.Builder settingsBuilder = SpeechSettings.newBuilder();
    if (!"global".equals(locationId)) {
      settingsBuilder.setEndpoint(String.format("%s-speech.googleapis.com:443", locationId));
    }

    try (SpeechClient client = SpeechClient.create(settingsBuilder.build())) {
      PhraseSetName phraseSetName = PhraseSetName.of(projectId, locationId, phraseSetId);

      // The Speech v2 API validates that PhraseSet contains at least one phrase.
      PhraseSet phraseSet =
          PhraseSet.newBuilder()
              .setName(phraseSetName.toString())
              .setDisplayName("Updated Phrase Set")
              .addPhrases(PhraseSet.Phrase.newBuilder().setValue("example-phrase").build())
              .build();

      FieldMask updateMask = FieldMask.newBuilder().addPaths("display_name").build();

      // UpdatePhraseSet is a long-running operation; wait for it to complete.
      PhraseSet response =
          client.updatePhraseSetAsync(phraseSet, updateMask).get(3, TimeUnit.MINUTES);

      System.out.println("Updated PhraseSet: " + response.getName());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: UpdatePhraseSet request failed for phrase set %s in location %s and project %s: %s",
              phraseSetId, locationId, projectId, e.getMessage()));
    } catch (ExecutionException e) {
      if (e.getCause() instanceof NotFoundException) {
        System.err.println(
            "Error: Check that the resource exists and the ID is correct: "
                + e.getCause().getMessage());
      } else if (e.getCause() instanceof ApiException) {
        System.err.println(
            String.format(
                "Error: UpdatePhraseSet request failed for phrase set %s in location %s and project %s: %s",
                phraseSetId, locationId, projectId, e.getCause().getMessage()));
      } else {
        System.err.println(
            String.format(
                "Error: UpdatePhraseSet operation failed for phrase set %s in location %s and project %s: %s",
                phraseSetId, locationId, projectId, e.getMessage()));
      }
    } catch (InterruptedException e) {
      System.err.println(
          String.format(
              "Error: UpdatePhraseSet operation was interrupted for phrase set %s in location %s and project %s: %s",
              phraseSetId, locationId, projectId, e.getMessage()));
      Thread.currentThread().interrupt();
    } catch (TimeoutException e) {
      System.err.println(
          String.format(
              "Error: UpdatePhraseSet operation timed out for phrase set %s in location %s and project %s: %s",
              phraseSetId, locationId, projectId, e.getMessage()));
    } catch (IOException e) {
      System.err.println(
          String.format(
              "Error: SpeechClient creation failed for phrase set %s in location %s and project %s: %s",
              phraseSetId, locationId, projectId, e.getMessage()));
    }
  }
}
// [END speech_v2_speech_phraseset_update]