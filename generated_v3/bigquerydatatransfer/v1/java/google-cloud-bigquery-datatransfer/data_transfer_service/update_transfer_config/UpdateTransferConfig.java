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

package com.google.cloud.bigquerydatatransfer.v1;

// [START bigquerydatatransfer_v1_datatransferservice_transferconfig_update]
import com.google.cloud.bigquery.datatransfer.v1.DataTransferServiceClient;
import com.google.cloud.bigquery.datatransfer.v1.TransferConfig;
import com.google.protobuf.FieldMask;
import java.io.IOException;

public class UpdateTransferConfig {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "us-central1";
    String transferConfigId = "example-transfer-config-id";
    updateTransferConfig(projectId, locationId, transferConfigId);
  }

  /**
   * Updates the display name of an existing BigQuery Data Transfer configuration.
   */
  public static void updateTransferConfig(
      String projectId, String locationId, String transferConfigId) throws IOException {
    // Initialize client for sending requests.
    try (DataTransferServiceClient client = DataTransferServiceClient.create()) {
      String resourceName =
          String.format(
              "projects/%s/locations/%s/transferConfigs/%s",
              projectId, locationId, transferConfigId);

      // Construct the configuration containing updated properties.
      TransferConfig transferConfig =
          TransferConfig.newBuilder()
              .setName(resourceName)
              .setDisplayName("Updated Transfer Config")
              .build();

      // Restrict the update operation to the display_name field.
      FieldMask updateMask = FieldMask.newBuilder().addPaths("display_name").build();

      TransferConfig response = client.updateTransferConfig(transferConfig, updateMask);
      System.out.println("Updated transfer config: " + response.getName());
      System.out.println("Display Name: " + response.getDisplayName());
      System.out.println("Data Source ID: " + response.getDataSourceId());
      System.out.println("State: " + response.getState());
    }
  }
}
// [END bigquerydatatransfer_v1_datatransferservice_transferconfig_update]