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

package com.google.cloud.netapp.v1;

// [START netapp_v1_netapp_kmsconfig_delete]
import com.google.cloud.netapp.v1.KmsConfigName;
import com.google.cloud.netapp.v1.NetAppClient;

public class DeleteKmsConfig {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String kmsConfigId = "example-kms_config_id";
    deleteKmsConfig(projectId, locationId, kmsConfigId);
  }

  public static void deleteKmsConfig(String projectId, String locationId, String kmsConfigId)
      throws Exception {
    try (NetAppClient client = NetAppClient.create()) {
      String name = KmsConfigName.format(projectId, locationId, kmsConfigId);
      // DeleteKmsConfig is a long-running operation; wait for it to complete.
      client.deleteKmsConfigAsync(name).get();
      System.out.println("Deleted KMS config: " + name);
    }
  }
}
// [END netapp_v1_netapp_kmsconfig_delete]