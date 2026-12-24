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

package com.google.cloud.discoveryengine.v1alpha;

// [START discoveryengine_v1alpha_projectservice_report_consent_change]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.discoveryengine.v1alpha.Project;
import com.google.cloud.discoveryengine.v1alpha.ProjectServiceClient;
import com.google.cloud.discoveryengine.v1alpha.ReportConsentChangeRequest.ConsentChangeAction;
import java.io.IOException;

public class ReportConsentChange {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    reportConsentChange(projectId);
  }

  public static void reportConsentChange(String projectId) throws Exception {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (ProjectServiceClient client = ProjectServiceClient.create()) {
      String serviceTermId = "GA_DATA_USE_TERMS";
      String serviceTermVersion = "2022-11-23";
      ConsentChangeAction consentChangeAction = ConsentChangeAction.ACCEPT;
      String project = String.format("projects/%s", projectId);

      Project response =
          client.reportConsentChange(
              consentChangeAction, project, serviceTermId, serviceTermVersion);

      System.out.println("Reported consent change for project: " + response.getName());
    } catch (ApiException e) {
      System.err.println(
          "Error: ReportConsentChange request failed for project " + projectId + ": "
              + e.getMessage());
    }
  }
}
// [END discoveryengine_v1alpha_projectservice_report_consent_change]