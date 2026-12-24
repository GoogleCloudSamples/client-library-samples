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

// [START cloudsupport_v2beta_caseservice_cases_search]
import com.google.api.gax.rpc.ApiException;
import java.io.IOException;

public class SearchCases {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    searchCases(projectId);
  }

  public static void searchCases(String projectId) throws Exception {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (CaseServiceClient client = CaseServiceClient.create()) {
      String query = "project=\"projects/" + projectId + "\"";

      SearchCasesRequest request =
          SearchCasesRequest.newBuilder()
              .setQuery(query)
              .build();

      for (Case caseItem : client.searchCases(request).iterateAll()) {
        System.out.println("Case name: " + caseItem.getName());
        System.out.println("Display name: " + caseItem.getDisplayName());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: SearchCases request failed for project " + projectId + ": " + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to create CaseServiceClient: " + e.getMessage());
    }
  }
}
// [END cloudsupport_v2beta_caseservice_cases_search]