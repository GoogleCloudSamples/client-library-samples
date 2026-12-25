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

// [START speech_v1_adaptation_phraseset_delete]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.speech.v1.AdaptationClient;
import com.google.cloud.speech.v1.PhraseSetName;
import java.io.IOException;

public class DeletePhraseSet {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String phraseSetId = "example-phrase_set_id";
    deletePhraseSet(projectId, locationId, phraseSetId);
  }

  public static void deletePhraseSet(String projectId, String locationId, String phraseSetId)
      throws Exception {
    try (AdaptationClient client = AdaptationClient.create()) {
      String name = PhraseSetName.of(projectId, locationId, phraseSetId).toString();
      client.deletePhraseSet(name);
      System.out.println("Deleted phrase set: " + name);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: DeletePhraseSet request failed for phrase set %s in project %s at location %s: %s",
              phraseSetId, projectId, locationId, e.getMessage()));
    }
  }
}
// [END speech_v1_adaptation_phraseset_delete]