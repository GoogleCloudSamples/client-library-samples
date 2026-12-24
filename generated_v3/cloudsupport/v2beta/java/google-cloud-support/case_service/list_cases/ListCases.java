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

// [START cloudsupport_v2beta_caseservice_cases_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.support.v2beta.Case;
import com.google.cloud.support.v2beta.CaseServiceClient;
import java.io.IOException;

public class ListCases {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    listCases(projectId);
  }

  public static void listCases(String projectId) throws Exception {
    try (CaseServiceClient client = CaseServiceClient.create()) {
      String parent = String.format("projects/%s", projectId);

      for (Case caseItem : client.listCases(parent).iterateAll()) {
        System.out.println("Case name: " + caseItem.getName());
        System.out.println("Display name: " + caseItem.getDisplayName());
        System.out.println("State: " + caseItem.getState());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListCases request failed for project " + projectId + ": " + e.getMessage());
    }
  }
}
// [END cloudsupport_v2beta_caseservice_cases_list]