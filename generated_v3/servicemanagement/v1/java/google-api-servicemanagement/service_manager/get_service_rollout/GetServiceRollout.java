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

package com.google.cloud.api.servicemanagement.v1;

// [START servicemanagement_v1_servicemanager_servicerollout_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.api.servicemanagement.v1.GetServiceRolloutRequest;
import com.google.api.servicemanagement.v1.Rollout;
import com.google.cloud.api.servicemanagement.v1.ServiceManagerClient;

public class GetServiceRollout {

  public static void main(String[] args) throws Exception {
    String rolloutId = "example-rollout_id";
    String serviceName = "example-service_name";
    getServiceRollout(rolloutId, serviceName);
  }

  public static void getServiceRollout(String rolloutId, String serviceName) throws Exception {
    try (ServiceManagerClient client = ServiceManagerClient.create()) {
      GetServiceRolloutRequest request =
          GetServiceRolloutRequest.newBuilder()
              .setServiceName(serviceName)
              .setRolloutId(rolloutId)
              .build();

      Rollout rollout = client.getServiceRollout(request);

      System.out.println("Rollout ID: " + rollout.getRolloutId());
      System.out.println("Service Name: " + rollout.getServiceName());
      System.out.println("Status: " + rollout.getStatus());
      System.out.println("Created by: " + rollout.getCreatedBy());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: GetServiceRollout request failed for rollout "
              + rolloutId
              + " on service "
              + serviceName
              + ": "
              + e.getMessage());
    }
  }
}
// [END servicemanagement_v1_servicemanager_servicerollout_get]