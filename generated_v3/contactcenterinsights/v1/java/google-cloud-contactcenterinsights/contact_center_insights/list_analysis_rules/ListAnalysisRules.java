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

package com.google.cloud.contactcenterinsights.v1;

// [START contactcenterinsights_v1_contactcenterinsights_analysisrules_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.contactcenterinsights.v1.AnalysisRule;
import com.google.cloud.contactcenterinsights.v1.ContactCenterInsightsClient;
import com.google.cloud.contactcenterinsights.v1.LocationName;

public class ListAnalysisRules {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    listAnalysisRules(projectId, locationId);
  }

  public static void listAnalysisRules(String projectId, String locationId) throws Exception {
    // Initialize client that will be closed at the end of the try block using Application Default Credentials
    try (ContactCenterInsightsClient client = ContactCenterInsightsClient.create()) {
      String parent = LocationName.of(projectId, locationId).toString();

      for (AnalysisRule rule : client.listAnalysisRules(parent).iterateAll()) {
        System.out.println("Analysis Rule Name: " + rule.getName());
        System.out.println("Display Name: " + rule.getDisplayName());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListAnalysisRules request failed for project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END contactcenterinsights_v1_contactcenterinsights_analysisrules_list]