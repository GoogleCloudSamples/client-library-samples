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

// [START websecurityscanner_v1_websecurityscanner_scanconfigs_list]
import com.google.cloud.websecurityscanner.v1.ListScanConfigsRequest;
import com.google.cloud.websecurityscanner.v1.ScanConfig;
import com.google.cloud.websecurityscanner.v1.WebSecurityScannerClient;
import java.io.IOException;

public class ListScanConfigs {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    listScanConfigs(projectId);
  }

  public static void listScanConfigs(String projectId) throws IOException {
    try (WebSecurityScannerClient client = WebSecurityScannerClient.create()) {
      String parent = "projects/" + projectId;
      ListScanConfigsRequest request =
          ListScanConfigsRequest.newBuilder().setParent(parent).build();

      for (ScanConfig scanConfig : client.listScanConfigs(request).iterateAll()) {
        System.out.println("Scan config name: " + scanConfig.getName());
        System.out.println("Display name: " + scanConfig.getDisplayName());
      }
    }
  }
}
// [END websecurityscanner_v1_websecurityscanner_scanconfigs_list]