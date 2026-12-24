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

package com.google.cloud.dataform.v1beta1;

// [START dataform_v1beta1_dataform_config_update]
import com.google.api.gax.rpc.ApiException;
import com.google.protobuf.FieldMask;
import java.io.IOException;

public class UpdateConfig {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String keyRingId = "example-key_ring_id";
    String cryptoKeyId = "example-crypto_key_id";
    updateConfig(projectId, locationId, keyRingId, cryptoKeyId);
  }

  public static void updateConfig(
      String projectId, String locationId, String keyRingId, String cryptoKeyId) throws Exception {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (DataformClient client = DataformClient.create()) {
      String configName = String.format("projects/%s/locations/%s/config", projectId, locationId);
      String kmsKeyName =
          String.format(
              "projects/%s/locations/%s/keyRings/%s/cryptoKeys/%s",
              projectId, locationId, keyRingId, cryptoKeyId);

      Config config =
          Config.newBuilder()
              .setName(configName)
              .setDefaultKmsKeyName(kmsKeyName)
              .build();

      FieldMask updateMask = FieldMask.newBuilder().addPaths("default_kms_key_name").build();

      Config response = client.updateConfig(config, updateMask);
      System.out.println("Updated config: " + response.getName());
      System.out.println("Default KMS key: " + response.getDefaultKmsKeyName());
    } catch (ApiException e) {
      System.err.println(
          "Error: UpdateConfig request failed for location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println("Error: Failed to create DataformClient: " + e.getMessage());
    }
  }
}
// [END dataform_v1beta1_dataform_config_update]