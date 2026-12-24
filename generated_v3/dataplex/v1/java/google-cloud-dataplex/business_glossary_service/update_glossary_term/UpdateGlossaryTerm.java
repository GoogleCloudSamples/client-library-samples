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

package com.google.cloud.dataplex.v1;

// [START dataplex_v1_businessglossaryservice_glossaryterm_update]
import com.google.cloud.dataplex.v1.BusinessGlossaryServiceClient;
import com.google.cloud.dataplex.v1.BusinessGlossaryServiceSettings;
import com.google.cloud.dataplex.v1.GlossaryTerm;
import com.google.protobuf.FieldMask;

public class UpdateGlossaryTerm {

  public static void main(String[] args) throws Exception {
    String locationId = "example-location_id";
    String glossaryId = "example-glossary_id";
    String termId = "example-term_id";
    String projectId = "example-project_id";
    updateGlossaryTerm(locationId, glossaryId, termId, projectId);
  }

  public static void updateGlossaryTerm(
      String locationId, String glossaryId, String termId, String projectId) throws Exception {
    try (BusinessGlossaryServiceClient client =
        BusinessGlossaryServiceClient.create(
            BusinessGlossaryServiceSettings.newHttpJsonBuilder().build())) {
      FieldMask updateMask = FieldMask.newBuilder().addPaths("description").build();
      GlossaryTerm term =
          GlossaryTerm.newBuilder()
              .setName(
                  String.format(
                      "projects/%s/locations/%s/glossaries/%s/terms/%s",
                      projectId, locationId, glossaryId, termId))
              .setDescription("Updated description")
              .build();

      GlossaryTerm response = client.updateGlossaryTerm(term, updateMask);
      System.out.println("Updated glossary term: " + response.getName());
      System.out.println("Description: " + response.getDescription());
    }
  }
}
// [END dataplex_v1_businessglossaryservice_glossaryterm_update]