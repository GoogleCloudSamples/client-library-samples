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

// [START gdchardwaremanagement_v1alpha_gdchardwaremanagement_order_update]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.gdchardwaremanagement.v1alpha.GDCHardwareManagementClient;
import com.google.cloud.gdchardwaremanagement.v1alpha.Order;
import com.google.cloud.gdchardwaremanagement.v1alpha.OrderName;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class UpdateOrder {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String orderId = "example-order_id";
    updateOrder(projectId, locationId, orderId);
  }

  public static void updateOrder(String projectId, String locationId, String orderId)
      throws Exception {
    try (GDCHardwareManagementClient client = GDCHardwareManagementClient.create()) {
      Order order =
          Order.newBuilder()
              .setName(OrderName.of(projectId, locationId, orderId).toString())
              .setDisplayName("Updated Order")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("display_name").build();

      // Initiate the asynchronous update operation and wait for completion.
      Order updatedOrder = client.updateOrderAsync(order, updateMask).get();

      System.out.println("Updated order: " + updatedOrder.getName());
      System.out.println("Display name: " + updatedOrder.getDisplayName());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: UpdateOrder request failed for order "
              + orderId
              + " in location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
      System.err.println(
          "Error: UpdateOrder operation was interrupted for order "
              + orderId
              + " in location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (ExecutionException e) {
      System.err.println(
          "Error: UpdateOrder operation failed for order "
              + orderId
              + " in location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to create GDCHardwareManagementClient: " + e.getMessage());
    }
  }
}
// [END gdchardwaremanagement_v1alpha_gdchardwaremanagement_order_update]