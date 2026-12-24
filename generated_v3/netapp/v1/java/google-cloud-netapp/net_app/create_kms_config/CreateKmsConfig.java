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

// [START netapp_v1_netapp_kmsconfig_create]
import com.google.api.gax.longrunning.OperationTimedPollAlgorithm;
import com.google.api.gax.retrying.RetrySettings;
import com.google.api.gax.retrying.TimedRetryAlgorithm;
import com.google.cloud.netapp.v1.CreateKmsConfigRequest;
import com.google.cloud.netapp.v1.KmsConfig;
import com.google.cloud.netapp.v1.NetAppClient;
import com.google.cloud.netapp.v1.NetAppSettings;
import java.io.IOException;
import java.time.Duration;
import java.util.concurrent.ExecutionException;

public class CreateKmsConfig {

  public static void main(String[] args)
      throws IOException, ExecutionException, InterruptedException {
    String kmsConfigId = "example-kms-config";
    String projectId = "example-project";
    String locationId = "us-central1";
    String cryptoKeyId =
        "projects/example-project/locations/us-central1/keyRings/example-keyring/cryptoKeys/example-key";
    createKmsConfig(kmsConfigId, projectId, locationId, cryptoKeyId);
  }

  /** Creates a Cloud NetApp Volumes KMS config in the specified project and location. */
  public static void createKmsConfig(
      String kmsConfigId, String projectId, String locationId, String cryptoKeyId)
      throws IOException, ExecutionException, InterruptedException {
    NetAppSettings.Builder settingsBuilder = NetAppSettings.newBuilder();
    TimedRetryAlgorithm pollingAlgorithm =
        OperationTimedPollAlgorithm.create(
            RetrySettings.newBuilder()
                .setInitialRetryDelayDuration(Duration.ofSeconds(5))
                .setRetryDelayMultiplier(1.5)
                .setMaxRetryDelayDuration(Duration.ofSeconds(45))
                .setInitialRpcTimeoutDuration(Duration.ZERO)
                .setRpcTimeoutMultiplier(1.0)
                .setMaxRpcTimeoutDuration(Duration.ZERO)
                .setTotalTimeoutDuration(Duration.ofMinutes(15))
                .build());
    settingsBuilder.createKmsConfigOperationSettings().setPollingAlgorithm(pollingAlgorithm);

    try (NetAppClient client = NetAppClient.create(settingsBuilder.build())) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      KmsConfig kmsConfig =
          KmsConfig.newBuilder()
              .setCryptoKeyName(cryptoKeyId)
              .build();

      CreateKmsConfigRequest request =
          CreateKmsConfigRequest.newBuilder()
              .setParent(parent)
              .setKmsConfigId(kmsConfigId)
              .setKmsConfig(kmsConfig)
              .build();

      try {
        // Wait for the long-running operation to complete.
        KmsConfig response = client.createKmsConfigAsync(request).get();
        System.out.println("Created KMS config: " + response.getName());
      } catch (ExecutionException e) {
        System.err.println(
            "error: createKmsConfig failed for project="
                + projectId
                + " location="
                + locationId
                + " kms_config_id="
                + kmsConfigId
                + ": "
                + e.getMessage());
        throw e;
      }
    }
  }
}
// [END netapp_v1_netapp_kmsconfig_create]