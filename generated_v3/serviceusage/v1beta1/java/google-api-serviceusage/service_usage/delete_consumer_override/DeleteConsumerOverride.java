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

package com.google.api.serviceusage.v1beta1;

// [START serviceusage_v1beta1_serviceusage_consumeroverride_delete]
import com.google.api.gax.rpc.ApiException;
import com.google.api.serviceusage.v1beta1.DeleteConsumerOverrideRequest;
import com.google.api.serviceusage.v1beta1.ServiceUsageClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class DeleteConsumerOverride {

  public static void main(String[] args) throws Exception {
    // The server-generated name of an existing consumer override to delete.
    String name =
        "projects/example-project-id/services/compute.googleapis.com/consumerQuotaMetrics/compute.googleapis.com%2Fcpus/limits/%2Fproject%2Fregion/consumerOverrides/example-override-id";
    deleteConsumerOverride(name);
  }

  public static void deleteConsumerOverride(String name) throws Exception {
    try (ServiceUsageClient client = ServiceUsageClient.create()) {
      DeleteConsumerOverrideRequest request =
          DeleteConsumerOverrideRequest.newBuilder().setName(name).build();

      // DeleteConsumerOverride is a long-running operation; wait for it to complete.
      client.deleteConsumerOverrideAsync(request).get(3, TimeUnit.MINUTES);
      System.out.println("Deleted consumer override: " + name);
    } catch (ApiException e) {
      System.err.println(
          "Error: DeleteConsumerOverride request failed for " + name + ": " + e.getMessage());
    } catch (ExecutionException e) {
      System.err.println(
          "Error: DeleteConsumerOverride operation failed for " + name + ": " + e.getMessage());
    } catch (InterruptedException e) {
      System.err.println(
          "Error: DeleteConsumerOverride operation interrupted for " + name + ": " + e.getMessage());
      Thread.currentThread().interrupt();
    } catch (TimeoutException e) {
      System.err.println(
          "Error: DeleteConsumerOverride timed out for " + name + ": " + e.getMessage());
    }
  }
}
// [END serviceusage_v1beta1_serviceusage_consumeroverride_delete]