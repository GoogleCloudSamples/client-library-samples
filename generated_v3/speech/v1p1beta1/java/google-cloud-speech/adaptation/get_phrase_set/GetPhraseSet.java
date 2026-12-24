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

// [START speech_v1p1beta1_adaptation_phraseset_get]
import com.google.cloud.speech.v1p1beta1.AdaptationClient;
import com.google.cloud.speech.v1p1beta1.PhraseSet;
import com.google.cloud.speech.v1p1beta1.PhraseSetName;

public class GetPhraseSet {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String phraseSetId = "example-phrase_set_id";
    getPhraseSet(projectId, locationId, phraseSetId);
  }

  public static void getPhraseSet(String projectId, String locationId, String phraseSetId)
      throws Exception {
    try (AdaptationClient client = AdaptationClient.create()) {
      String name = PhraseSetName.of(projectId, locationId, phraseSetId).toString();
      PhraseSet phraseSet = client.getPhraseSet(name);
      System.out.printf("Retrieved phrase set: %s%n", phraseSet.getName());
    }
  }
}
// [END speech_v1p1beta1_adaptation_phraseset_get]