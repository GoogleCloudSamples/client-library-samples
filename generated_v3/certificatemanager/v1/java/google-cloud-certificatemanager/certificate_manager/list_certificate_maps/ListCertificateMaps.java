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

// [START certificatemanager_v1_certificatemanager_certificatemaps_list]
import com.google.cloud.certificatemanager.v1.CertificateManagerClient;
import com.google.cloud.certificatemanager.v1.CertificateMap;
import java.io.IOException;

public class ListCertificateMaps {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    listCertificateMaps(projectId, locationId);
  }

  public static void listCertificateMaps(String projectId, String locationId) throws IOException {
    try (CertificateManagerClient client = CertificateManagerClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      for (CertificateMap certificateMap : client.listCertificateMaps(parent).iterateAll()) {
        System.out.println("Certificate Map name: " + certificateMap.getName());
        System.out.println("Description: " + certificateMap.getDescription());
      }
    }
  }
}
// [END certificatemanager_v1_certificatemanager_certificatemaps_list]