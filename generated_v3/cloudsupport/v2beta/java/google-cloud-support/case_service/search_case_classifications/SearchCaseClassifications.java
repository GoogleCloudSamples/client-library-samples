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

package com.google.cloud.support.v2beta;

// [START cloudsupport_v2beta_caseservice_caseclassifications_search]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.support.v2beta.CaseClassification;
import com.google.cloud.support.v2beta.CaseServiceClient;
import com.google.cloud.support.v2beta.SearchCaseClassificationsRequest;
import java.io.IOException;

public class SearchCaseClassifications {

  public static void main(String[] args) throws IOException {
    searchCaseClassifications();
  }

  public static void searchCaseClassifications() throws IOException {
    try (CaseServiceClient client = CaseServiceClient.create()) {
      // Filter classifications by display name.
      String query = "display_name:\"Compute Engine\"";

      SearchCaseClassificationsRequest request =
          SearchCaseClassificationsRequest.newBuilder()
              .setQuery(query)
              .build();

      for (CaseClassification classification :
          client.searchCaseClassifications(request).iterateAll()) {
        System.out.println(
            "Classification: "
                + classification.getDisplayName()
                + " (ID: "
                + classification.getId()
                + ")");
      }
    } catch (ApiException e) {
      System.err.println("Error: SearchCaseClassifications request failed: " + e.getMessage());
    }
  }
}
// [END cloudsupport_v2beta_caseservice_caseclassifications_search]