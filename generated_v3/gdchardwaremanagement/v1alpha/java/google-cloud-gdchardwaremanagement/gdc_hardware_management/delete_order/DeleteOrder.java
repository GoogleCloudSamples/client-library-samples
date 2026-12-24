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

package com.google.cloud.gdchardwaremanagement.v1alpha;

// [START gdchardwaremanagement_v1alpha_gdchardwaremanagement_order_delete]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.gdchardwaremanagement.v1alpha.GDCHardwareManagementClient;
import com.google.cloud.gdchardwaremanagement.v1alpha.OrderName;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class DeleteOrder {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String orderId = "example-order_id";
    deleteOrder(projectId, locationId, orderId);
  }

  public static void deleteOrder(String projectId, String locationId, String orderId)
      throws Exception {
    try (GDCHardwareManagementClient client = GDCHardwareManagementClient.create()) {
      String name = OrderName.of(projectId, locationId, orderId).toString();

      // DeleteOrder is a long-running operation; wait for it to complete.
      client.deleteOrderAsync(name).get();
      System.out.println("Deleted order: " + name);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the order exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: DeleteOrder request failed for order "
              + orderId
              + " in location "
              + locationId
              + " and project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (ExecutionException e) {
      if (e.getCause() instanceof NotFoundException) {
        System.err.println(
            "Error: Check that the order exists and the ID is correct: "
                + e.getCause().getMessage());
      } else if (e.getCause() instanceof ApiException) {
        System.err.println(
            "Error: DeleteOrder request failed for order "
                + orderId
                + " in location "
                + locationId
                + " and project "
                + projectId
                + ": "
                + e.getCause().getMessage());
      } else {
        System.err.println(
            "Error: DeleteOrder operation failed for order "
                + orderId
                + " in location "
                + locationId
                + " and project "
                + projectId
                + ": "
                + e.getMessage());
      }
    } catch (InterruptedException e) {
      System.err.println(
          "Error: DeleteOrder operation interrupted for order "
              + orderId
              + " in location "
              + locationId
              + " and project "
              + projectId
              + ": "
              + e.getMessage());
      Thread.currentThread().interrupt();
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to create GDCHardwareManagementClient for project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END gdchardwaremanagement_v1alpha_gdchardwaremanagement_order_delete]