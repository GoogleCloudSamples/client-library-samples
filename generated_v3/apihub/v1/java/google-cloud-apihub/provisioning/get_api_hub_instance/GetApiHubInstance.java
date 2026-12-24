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

package com.google.cloud.apihub.v1;

// [START apihub_v1_provisioning_apihubinstance_get]
import com.google.cloud.apihub.v1.ApiHubInstance;
import com.google.cloud.apihub.v1.ApiHubInstanceName;
import com.google.cloud.apihub.v1.ProvisioningClient;

public class GetApiHubInstance {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String apiHubInstanceId = "example-api_hub_instance_id";
    getApiHubInstance(projectId, locationId, apiHubInstanceId);
  }

  public static void getApiHubInstance(
      String projectId, String locationId, String apiHubInstanceId) throws Exception {
    try (ProvisioningClient client = ProvisioningClient.create()) {
      String name = ApiHubInstanceName.of(projectId, locationId, apiHubInstanceId).toString();

      ApiHubInstance response = client.getApiHubInstance(name);

      System.out.println("API Hub instance name: " + response.getName());
      System.out.println("State: " + response.getState());
    }
  }
}
// [END apihub_v1_provisioning_apihubinstance_get]