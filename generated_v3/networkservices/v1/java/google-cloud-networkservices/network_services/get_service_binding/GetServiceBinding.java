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

package com.google.cloud.networkservices.v1;

// [START networkservices_v1_networkservices_servicebinding_get]
import com.google.cloud.networkservices.v1.GetServiceBindingRequest;
import com.google.cloud.networkservices.v1.NetworkServicesClient;
import com.google.cloud.networkservices.v1.ServiceBinding;

public class GetServiceBinding {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String serviceBindingId = "example-service_binding_id";
    getServiceBinding(projectId, locationId, serviceBindingId);
  }

  public static void getServiceBinding(
      String projectId, String locationId, String serviceBindingId) throws Exception {
    try (NetworkServicesClient client = NetworkServicesClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/serviceBindings/%s",
              projectId, locationId, serviceBindingId);
      GetServiceBindingRequest request =
          GetServiceBindingRequest.newBuilder().setName(name).build();

      ServiceBinding response = client.getServiceBinding(request);
      System.out.println("Service binding name: " + response.getName());
      System.out.println("Service: " + response.getService());
    }
  }
}
// [END networkservices_v1_networkservices_servicebinding_get]