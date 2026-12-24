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

// [START networkconnectivity_v1_datatransferservice_multiclouddatatransfersupportedservices_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.networkconnectivity.v1.DataTransferServiceClient;
import com.google.cloud.networkconnectivity.v1.ListMulticloudDataTransferSupportedServicesRequest;
import com.google.cloud.networkconnectivity.v1.LocationName;
import com.google.cloud.networkconnectivity.v1.MulticloudDataTransferSupportedService;
import java.io.IOException;

public class ListMulticloudDataTransferSupportedServices {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "us-central1";
    listMulticloudDataTransferSupportedServices(projectId, locationId);
  }

  public static void listMulticloudDataTransferSupportedServices(
      String projectId, String locationId) throws Exception {
    try (DataTransferServiceClient client = DataTransferServiceClient.create()) {
      String parent = LocationName.of(projectId, locationId).toString();
      ListMulticloudDataTransferSupportedServicesRequest request =
          ListMulticloudDataTransferSupportedServicesRequest.newBuilder()
              .setParent(parent)
              .build();

      for (MulticloudDataTransferSupportedService service :
          client.listMulticloudDataTransferSupportedServices(request).iterateAll()) {
        System.out.println("Supported service: " + service.getName());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListMulticloudDataTransferSupportedServices request failed for location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END networkconnectivity_v1_datatransferservice_multiclouddatatransfersupportedservices_list]