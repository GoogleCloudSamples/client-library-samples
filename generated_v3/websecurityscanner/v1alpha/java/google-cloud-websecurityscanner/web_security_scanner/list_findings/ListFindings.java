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

package com.google.cloud.websecurityscanner.v1alpha;

// [START websecurityscanner_v1alpha_websecurityscanner_findings_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.websecurityscanner.v1alpha.WebSecurityScannerClient;
import java.io.IOException;

public class ListFindings {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String scanConfigId = "example-scan_config_id";
    String scanRunId = "example-scan_run_id";
    listFindings(projectId, scanConfigId, scanRunId);
  }

  public static void listFindings(String projectId, String scanConfigId, String scanRunId)
      throws Exception {
    try (WebSecurityScannerClient client = WebSecurityScannerClient.create()) {
      String filter = "finding_type=MIXED_CONTENT";
      String parent =
          String.format(
              "projects/%s/scanConfigs/%s/scanRuns/%s", projectId, scanConfigId, scanRunId);

      for (Finding finding : client.listFindings(parent, filter).iterateAll()) {
        System.out.println("Finding: " + finding.getName());
        System.out.println("Finding type: " + finding.getFindingType());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListFindings request failed for scan run "
              + scanRunId
              + " in scan config "
              + scanConfigId
              + " of project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END websecurityscanner_v1alpha_websecurityscanner_findings_list]