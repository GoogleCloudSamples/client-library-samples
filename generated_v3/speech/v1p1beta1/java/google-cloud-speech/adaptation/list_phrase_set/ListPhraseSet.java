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

package com.google.cloud.speech.v1p1beta1;

// [START speech_v1p1beta1_adaptation_phraseset_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.speech.v1p1beta1.AdaptationClient;
import com.google.cloud.speech.v1p1beta1.PhraseSet;

public class ListPhraseSet {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    listPhraseSet(projectId, locationId);
  }

  public static void listPhraseSet(String projectId, String locationId) throws Exception {
    try (AdaptationClient client = AdaptationClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      for (PhraseSet phraseSet : client.listPhraseSet(parent).iterateAll()) {
        System.out.println("Phrase set: " + phraseSet.getName());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListPhraseSet request failed for location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END speech_v1p1beta1_adaptation_phraseset_list]