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

// [START dataplex_v1_businessglossaryservice_glossaryterms_list]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.dataplex.v1.BusinessGlossaryServiceClient;
import com.google.cloud.dataplex.v1.GlossaryTerm;

public class ListGlossaryTerms {

  public static void main(String[] args) throws Exception {
    String locationId = "example-location_id";
    String glossaryId = "example-glossary_id";
    String projectId = "example-project_id";
    listGlossaryTerms(locationId, glossaryId, projectId);
  }

  public static void listGlossaryTerms(String locationId, String glossaryId, String projectId)
      throws Exception {
    try (BusinessGlossaryServiceClient client = BusinessGlossaryServiceClient.create()) {
      String parent =
          String.format(
              "projects/%s/locations/%s/glossaries/%s", projectId, locationId, glossaryId);

      for (GlossaryTerm term : client.listGlossaryTerms(parent).iterateAll()) {
        System.out.println("Term: " + term.getName());
        System.out.println("Display name: " + term.getDisplayName());
      }
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the glossary exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: ListGlossaryTerms request failed for glossary "
              + glossaryId
              + " in location "
              + locationId
              + " for project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END dataplex_v1_businessglossaryservice_glossaryterms_list]