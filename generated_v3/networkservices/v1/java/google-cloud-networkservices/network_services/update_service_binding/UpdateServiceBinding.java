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

// [START networkservices_v1_networkservices_servicebinding_update]
import com.google.cloud.networkservices.v1.NetworkServicesClient;
import com.google.cloud.networkservices.v1.ServiceBinding;
import com.google.cloud.networkservices.v1.ServiceBindingName;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class UpdateServiceBinding {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String serviceBindingId = "example-service_binding_id";
    updateServiceBinding(projectId, locationId, serviceBindingId);
  }

  public static void updateServiceBinding(
      String projectId, String locationId, String serviceBindingId) throws Exception {
    try (NetworkServicesClient client = NetworkServicesClient.create()) {
      ServiceBinding serviceBinding =
          ServiceBinding.newBuilder()
              .setName(ServiceBindingName.of(projectId, locationId, serviceBindingId).toString())
              .setDescription("Updated service binding description")
              .build();

      FieldMask updateMask = FieldMask.newBuilder().addPaths("description").build();

      // Initiate the long-running operation and wait for its completion.
      ServiceBinding updatedBinding =
          client.updateServiceBindingAsync(serviceBinding, updateMask).get(5, TimeUnit.MINUTES);

      System.out.println("Updated service binding: " + updatedBinding.getName());
      System.out.println("Description: " + updatedBinding.getDescription());
    }
  }
}
// [END networkservices_v1_networkservices_servicebinding_update]