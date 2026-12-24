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

// [START servicemanagement_v1_servicemanager_servicerollout_create]
import com.google.api.servicemanagement.v1.Rollout;
import com.google.cloud.api.servicemanagement.v1.ServiceManagerClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class CreateServiceRollout {

  public static void main(String[] args)
      throws IOException, ExecutionException, InterruptedException, TimeoutException {
    String serviceName = "example-service-name";
    createServiceRollout(serviceName);
  }

  public static void createServiceRollout(String serviceName)
      throws IOException, ExecutionException, InterruptedException, TimeoutException {
    try (ServiceManagerClient client = ServiceManagerClient.create()) {
      // Allocate 100% traffic to the target service configuration
      Rollout rollout =
          Rollout.newBuilder()
              .setServiceName(serviceName)
              .setTrafficPercentStrategy(
                  Rollout.TrafficPercentStrategy.newBuilder()
                      .putPercentages("example-service-config-id", 100.0)
                      .build())
              .build();

      // CreateServiceRollout is a long-running operation; wait for it to complete
      Rollout response =
          client.createServiceRolloutAsync(serviceName, rollout).get(5, TimeUnit.MINUTES);

      System.out.printf("Rollout ID: %s%n", response.getRolloutId());
      System.out.printf("Rollout Status: %s%n", response.getStatus());
    }
  }
}
// [END servicemanagement_v1_servicemanager_servicerollout_create]