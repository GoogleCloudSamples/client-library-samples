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

package com.google.cloud.memorystore.v1;

// [START memorystore_v1_memorystore_certificateauthority_get]
import com.google.cloud.memorystore.v1.CertificateAuthority;
import com.google.cloud.memorystore.v1.MemorystoreClient;
import com.google.cloud.memorystore.v1.MemorystoreSettings;
import java.io.IOException;

public class GetCertificateAuthority {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String instanceId = "example-instance_id";
    getCertificateAuthority(projectId, locationId, instanceId);
  }

  public static void getCertificateAuthority(
      String projectId, String locationId, String instanceId) throws Exception {
    MemorystoreSettings settings = MemorystoreSettings.newHttpJsonBuilder().build();
    try (MemorystoreClient client = MemorystoreClient.create(settings)) {
      String name =
          String.format(
              "projects/%s/locations/%s/instances/%s",
              projectId, locationId, instanceId);

      CertificateAuthority certificateAuthority = client.getCertificateAuthority(name);
      System.out.println("Retrieved certificate authority: " + certificateAuthority.getName());
    }
  }
}
// [END memorystore_v1_memorystore_certificateauthority_get]