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

package com.google.cloud.serviceusage.v1beta1;

// [START serviceusage_v1beta1_serviceusage_consumeroverride_create]
import com.google.api.serviceusage.v1beta1.CreateConsumerOverrideRequest;
import com.google.api.serviceusage.v1beta1.QuotaOverride;
import com.google.api.serviceusage.v1beta1.ServiceUsageClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class CreateConsumerOverride {

  public static void main(String[] args)
      throws IOException, ExecutionException, InterruptedException, TimeoutException {
    String parent =
        "projects/123456789012/services/compute.googleapis.com/consumerQuotaMetrics/compute.googleapis.com%2Fcpus/limits/%2Fproject%2Fregion";
    createConsumerOverride(parent);
  }

  public static void createConsumerOverride(String parent)
      throws IOException, ExecutionException, InterruptedException, TimeoutException {
    try (ServiceUsageClient client = ServiceUsageClient.create()) {
      QuotaOverride override =
          QuotaOverride.newBuilder()
              .setOverrideValue(30L)
              .build();

      CreateConsumerOverrideRequest request =
          CreateConsumerOverrideRequest.newBuilder()
              .setParent(parent)
              .setOverride(override)
              .setForce(true)
              .build();

      // Wait for the long-running operation to complete.
      QuotaOverride response =
          client.createConsumerOverrideAsync(request).get(3, TimeUnit.MINUTES);

      System.out.println("Created consumer override: " + response.getName());
      System.out.println("Override value: " + response.getOverrideValue());
    }
  }
}
// [END serviceusage_v1beta1_serviceusage_consumeroverride_create]