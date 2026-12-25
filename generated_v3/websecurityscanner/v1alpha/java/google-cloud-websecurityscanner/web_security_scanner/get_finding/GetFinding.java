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

// [START websecurityscanner_v1alpha_websecurityscanner_finding_get]
import com.google.cloud.websecurityscanner.v1alpha.Finding;
import com.google.cloud.websecurityscanner.v1alpha.WebSecurityScannerClient;
import java.io.IOException;

public class GetFinding {

  public static void main(String[] args) throws IOException {
    String projectId = args.length > 0 ? args[0] : "example-project-id";
    String scanConfigId = args.length > 1 ? args[1] : "example-scan-config-id";
    String scanRunId = args.length > 2 ? args[2] : "example-scan-run-id";
    String findingId = args.length > 3 ? args[3] : "example-finding-id";

    getFinding(projectId, scanConfigId, scanRunId, findingId);
  }

  /**
   * Retrieves a Web Security Scanner finding by project, scan config, scan run, and finding ID.
   */
  public static void getFinding(
      String projectId, String scanConfigId, String scanRunId, String findingId)
      throws IOException {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (WebSecurityScannerClient client = WebSecurityScannerClient.create()) {
      String name =
          String.format(
              "projects/%s/scanConfigs/%s/scanRuns/%s/findings/%s",
              projectId, scanConfigId, scanRunId, findingId);

      Finding finding = client.getFinding(name);

      System.out.println("Finding name: " + finding.getName());
      System.out.println("Finding type: " + finding.getFindingType());
      System.out.println("Fuzzed URL: " + finding.getFuzzedUrl());
    }
  }
}
// [END websecurityscanner_v1alpha_websecurityscanner_finding_get]