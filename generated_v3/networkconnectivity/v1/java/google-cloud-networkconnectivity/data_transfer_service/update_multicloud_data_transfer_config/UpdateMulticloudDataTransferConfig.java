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

package com.google.cloud.networkconnectivity.v1;

// [START networkconnectivity_v1_datatransferservice_multiclouddatatransferconfig_update]
import com.google.cloud.networkconnectivity.v1.DataTransferServiceClient;
import com.google.cloud.networkconnectivity.v1.DataTransferServiceSettings;
import com.google.cloud.networkconnectivity.v1.MulticloudDataTransferConfig;
import com.google.cloud.networkconnectivity.v1.MulticloudDataTransferConfigName;
import com.google.protobuf.FieldMask;

public class UpdateMulticloudDataTransferConfig {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String multicloudDataTransferConfigId = "example-multicloud-data-transfer-config-id";
    if (args.length >= 3) {
      projectId = args[0];
      locationId = args[1];
      multicloudDataTransferConfigId = args[2];
    }
    updateMulticloudDataTransferConfig(projectId, locationId, multicloudDataTransferConfigId);
  }

  public static void updateMulticloudDataTransferConfig(
      String projectId, String locationId, String multicloudDataTransferConfigId) throws Exception {
    try (DataTransferServiceClient client = DataTransferServiceClient.create()) {
      MulticloudDataTransferConfig multicloudDataTransferConfig =
          MulticloudDataTransferConfig.newBuilder()
              .setName(
                  MulticloudDataTransferConfigName.of(
                          projectId, locationId, multicloudDataTransferConfigId)
                      .toString())
              .setDescription("Updated multicloud data transfer config description")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("description").build();

      MulticloudDataTransferConfig response =
          client
              .updateMulticloudDataTransferConfigAsync(multicloudDataTransferConfig, updateMask)
              .get();

      System.out.println("Updated multicloud data transfer config: " + response.getName());
    }
  }
}
// [END networkconnectivity_v1_datatransferservice_multiclouddatatransferconfig_update]