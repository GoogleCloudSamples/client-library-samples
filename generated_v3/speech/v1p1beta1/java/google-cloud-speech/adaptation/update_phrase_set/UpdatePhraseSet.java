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

// [START speech_v1p1beta1_adaptation_phraseset_update]
import com.google.cloud.speech.v1p1beta1.AdaptationClient;
import com.google.cloud.speech.v1p1beta1.PhraseSet;
import com.google.cloud.speech.v1p1beta1.PhraseSetName;
import com.google.protobuf.FieldMask;
import java.io.IOException;

public class UpdatePhraseSet {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "global";
    String phraseSetId = "example-phrase-set-id";
    updatePhraseSet(projectId, locationId, phraseSetId);
  }

  public static void updatePhraseSet(String projectId, String locationId, String phraseSetId)
      throws IOException {
    try (AdaptationClient client = AdaptationClient.create()) {
      PhraseSetName phraseSetName = PhraseSetName.of(projectId, locationId, phraseSetId);
      PhraseSet phraseSet =
          PhraseSet.newBuilder()
              .setName(phraseSetName.toString())
              .setBoost(15.0f)
              .build();

      FieldMask updateMask = FieldMask.newBuilder().addPaths("boost").build();

      PhraseSet response = client.updatePhraseSet(phraseSet, updateMask);
      System.out.println("Updated phrase set: " + response.getName());
      System.out.println("Updated boost value: " + response.getBoost());
    }
  }
}
// [END speech_v1p1beta1_adaptation_phraseset_update]