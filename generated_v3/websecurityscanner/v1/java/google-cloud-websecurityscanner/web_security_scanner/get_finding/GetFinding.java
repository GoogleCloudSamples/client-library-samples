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

package com.google.cloud.websecurityscanner.v1;

// [START websecurityscanner_v1_websecurityscanner_finding_get]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.websecurityscanner.v1.Finding;
import com.google.cloud.websecurityscanner.v1.GetFindingRequest;
import com.google.cloud.websecurityscanner.v1.WebSecurityScannerClient;
import java.io.IOException;

public class GetFinding {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String scanConfigId = "example-scan-config-id";
    String scanRunId = "example-scan-run-id";
    String findingId = "123456";
    getFinding(projectId, scanConfigId, scanRunId, findingId);
  }

  /** Retrieves a Web Security Scanner finding for a scan run. */
  public static void getFinding(
      String projectId, String scanConfigId, String scanRunId, String findingId)
      throws IOException {
    String name =
        String.format(
            "projects/%s/scanConfigs/%s/scanRuns/%s/findings/%s",
            projectId, scanConfigId, scanRunId, findingId);

    // Initialize the client. Reusable for multiple requests.
    try (WebSecurityScannerClient client = WebSecurityScannerClient.create()) {
      GetFindingRequest request = GetFindingRequest.newBuilder().setName(name).build();
      Finding finding = client.getFinding(request);

      System.out.println("Final URL: " + finding.getFinalUrl());
      System.out.println("Finding type: " + finding.getFindingType());
      System.out.println("HTTP method: " + finding.getHttpMethod());
      System.out.println("Name: " + finding.getName());
      System.out.println("Severity: " + finding.getSeverity());
    } catch (ApiException e) {
      System.err.printf(
          "error: failed to get finding %s in project %s: %s%n", name, projectId, e.getMessage());
      throw e;
    }
  }
}
// [END websecurityscanner_v1_websecurityscanner_finding_get]