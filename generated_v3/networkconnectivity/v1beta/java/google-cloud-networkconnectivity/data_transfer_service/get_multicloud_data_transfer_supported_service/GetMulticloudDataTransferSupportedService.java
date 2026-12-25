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

package com.google.cloud.networkconnectivity.v1beta;

// [START networkconnectivity_v1beta_datatransferservice_multiclouddatatransfersupportedservice_get]
import com.google.cloud.networkconnectivity.v1beta.DataTransferServiceClient;
import com.google.cloud.networkconnectivity.v1beta.GetMulticloudDataTransferSupportedServiceRequest;
import com.google.cloud.networkconnectivity.v1beta.MulticloudDataTransferSupportedService;
import java.io.IOException;

public class GetMulticloudDataTransferSupportedService {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String multicloudDataTransferSupportedServiceId =
        "example-multicloud-data-transfer-supported-service-id";

    getMulticloudDataTransferSupportedService(
        projectId, locationId, multicloudDataTransferSupportedServiceId);
  }

  public static void getMulticloudDataTransferSupportedService(
      String projectId, String locationId, String multicloudDataTransferSupportedServiceId)
      throws IOException {
    try (DataTransferServiceClient client = DataTransferServiceClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/multicloudDataTransferSupportedServices/%s",
              projectId, locationId, multicloudDataTransferSupportedServiceId);

      GetMulticloudDataTransferSupportedServiceRequest request =
          GetMulticloudDataTransferSupportedServiceRequest.newBuilder()
              .setName(name)
              .build();

      MulticloudDataTransferSupportedService response =
          client.getMulticloudDataTransferSupportedService(request);
      System.out.println("Retrieved supported service: " + response.getName());
    }
  }
}
// [END networkconnectivity_v1beta_datatransferservice_multiclouddatatransfersupportedservice_get]