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

package com.google.cloud.servicemanagement.v1;

// [START servicemanagement_v1_servicemanager_servicerollouts_list]
import com.google.api.servicemanagement.v1.ListServiceRolloutsRequest;
import com.google.api.servicemanagement.v1.Rollout;
import com.google.cloud.api.servicemanagement.v1.ServiceManagerClient;

public class ListServiceRollouts {

  public static void main(String[] args) throws Exception {
    String serviceName = "example-service_name";
    listServiceRollouts(serviceName);
  }

  public static void listServiceRollouts(String serviceName) throws Exception {
    try (ServiceManagerClient client = ServiceManagerClient.create()) {
      String filter = "status=SUCCESS";
      ListServiceRolloutsRequest request =
          ListServiceRolloutsRequest.newBuilder()
              .setServiceName(serviceName)
              .setFilter(filter)
              .build();

      for (Rollout rollout : client.listServiceRollouts(request).iterateAll()) {
        System.out.printf("Rollout ID: %s, Status: %s%n", rollout.getRolloutId(), rollout.getStatus());
      }
    }
  }
}
// [END servicemanagement_v1_servicemanager_servicerollouts_list]