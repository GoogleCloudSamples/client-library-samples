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

// [START gdchardwaremanagement_v1alpha_gdchardwaremanagement_order_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.gdchardwaremanagement.v1alpha.GDCHardwareManagementClient;
import com.google.cloud.gdchardwaremanagement.v1alpha.Order;
import com.google.cloud.gdchardwaremanagement.v1alpha.OrderName;

public class GetOrder {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String orderId = "example-order-id";
    getOrder(projectId, locationId, orderId);
  }

  public static void getOrder(String projectId, String locationId, String orderId)
      throws Exception {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (GDCHardwareManagementClient client = GDCHardwareManagementClient.create()) {
      String name = OrderName.of(projectId, locationId, orderId).toString();

      Order response = client.getOrder(name);
      System.out.println("Retrieved order: " + response.getName());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Verify that the resource exists and the order ID is correct: "
              + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: getOrder request failed for order %s in location %s and project %s: %s",
              orderId, locationId, projectId, e.getMessage()));
    }
  }
}
// [END gdchardwaremanagement_v1alpha_gdchardwaremanagement_order_get]