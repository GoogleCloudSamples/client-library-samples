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

package com.google.cloud.translate.v3;

// [START translate_v3_translationservice_glossary_update]
import com.google.cloud.translate.v3.Glossary;
import com.google.cloud.translate.v3.GlossaryName;
import com.google.cloud.translate.v3.TranslationServiceClient;
import com.google.cloud.translate.v3.UpdateGlossaryRequest;
import com.google.longrunning.Operation;
import com.google.protobuf.FieldMask;

public class UpdateGlossary {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String glossaryId = "example-glossary_id";
    updateGlossary(projectId, locationId, glossaryId);
  }

  /** Updates the display name of an existing glossary. */
  public static void updateGlossary(String projectId, String locationId, String glossaryId)
      throws Exception {
    try (TranslationServiceClient client = TranslationServiceClient.create()) {
      Glossary glossary =
          Glossary.newBuilder()
              .setName(GlossaryName.of(projectId, locationId, glossaryId).toString())
              .setDisplayName("Updated Display Name")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("display_name").build();

      UpdateGlossaryRequest request =
          UpdateGlossaryRequest.newBuilder()
              .setGlossary(glossary)
              .setUpdateMask(updateMask)
              .build();
      Operation operation = client.updateGlossaryCallable().call(request);
      Glossary response =
          operation.getDone()
              ? operation.getResponse().unpack(Glossary.class)
              : client.getGlossary(GlossaryName.of(projectId, locationId, glossaryId));
      System.out.println("Updated glossary: " + response.getName());
      System.out.println("Updated display name: " + response.getDisplayName());
    }
  }
}
// [END translate_v3_translationservice_glossary_update]