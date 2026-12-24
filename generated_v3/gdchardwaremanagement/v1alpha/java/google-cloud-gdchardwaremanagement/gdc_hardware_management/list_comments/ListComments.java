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

// [START gdchardwaremanagement_v1alpha_gdchardwaremanagement_comments_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.gdchardwaremanagement.v1alpha.Comment;
import com.google.cloud.gdchardwaremanagement.v1alpha.GDCHardwareManagementClient;
import com.google.cloud.gdchardwaremanagement.v1alpha.ListCommentsRequest;

public class ListComments {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String orderId = "example-order-id";
    listComments(projectId, locationId, orderId);
  }

  public static void listComments(String projectId, String locationId, String orderId)
      throws Exception {
    // Initialize client within a try-with-resources block for automatic cleanup.
    try (GDCHardwareManagementClient client = GDCHardwareManagementClient.create()) {
      String parent =
          String.format("projects/%s/locations/%s/orders/%s", projectId, locationId, orderId);

      ListCommentsRequest request =
          ListCommentsRequest.newBuilder()
              .setParent(parent)
              .build();

      for (Comment comment : client.listComments(request).iterateAll()) {
        System.out.println("Comment: " + comment.getName());
        System.out.println("Author: " + comment.getAuthor());
        System.out.println("Text: " + comment.getText());
      }
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: ListComments request failed for order %s in location %s and project %s: %s",
              orderId, locationId, projectId, e.getMessage()));
    }
  }
}
// [END gdchardwaremanagement_v1alpha_gdchardwaremanagement_comments_list]