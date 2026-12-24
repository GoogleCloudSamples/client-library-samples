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

// [START speech_v1_adaptation_phraseset_update]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.speech.v1.AdaptationClient;
import com.google.cloud.speech.v1.PhraseSet;
import com.google.cloud.speech.v1.PhraseSetName;
import com.google.protobuf.FieldMask;
import java.io.IOException;

public class UpdatePhraseSet {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String phraseSetId = "example-phrase-set-id";
    updatePhraseSet(projectId, locationId, phraseSetId);
  }

  public static void updatePhraseSet(String projectId, String locationId, String phraseSetId)
      throws Exception {
    try (AdaptationClient client = AdaptationClient.create()) {
      PhraseSet phraseSet =
          PhraseSet.newBuilder()
              .setName(PhraseSetName.of(projectId, locationId, phraseSetId).toString())
              .setBoost(5.0f)
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("boost").build();

      PhraseSet response = client.updatePhraseSet(phraseSet, updateMask);
      System.out.println("Updated phrase set: " + response.getName());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: UpdatePhraseSet request failed for phrase set "
              + phraseSetId
              + " in location "
              + locationId
              + " and project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END speech_v1_adaptation_phraseset_update]