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

package com.google.cloud.certificatemanager.v1;

// [START certificatemanager_v1_certificatemanager_trustconfigs_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.certificatemanager.v1.CertificateManagerClient;
import com.google.cloud.certificatemanager.v1.TrustConfig;
import java.io.IOException;

public class ListTrustConfigs {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "global";
    listTrustConfigs(projectId, locationId);
  }

  public static void listTrustConfigs(String projectId, String locationId) throws Exception {
    try (CertificateManagerClient client = CertificateManagerClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      for (TrustConfig trustConfig : client.listTrustConfigs(parent).iterateAll()) {
        System.out.println("Trust config name: " + trustConfig.getName());
        System.out.println("Description: " + trustConfig.getDescription());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListTrustConfigs request failed for location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END certificatemanager_v1_certificatemanager_trustconfigs_list]