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

// [START gdchardwaremanagement_v1alpha_gdchardwaremanagement_comment_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.gdchardwaremanagement.v1alpha.Comment;
import com.google.cloud.gdchardwaremanagement.v1alpha.CommentName;
import com.google.cloud.gdchardwaremanagement.v1alpha.GDCHardwareManagementClient;

public class GetComment {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String orderId = "example-order-id";
    String commentId = "example-comment-id";
    getComment(projectId, locationId, orderId, commentId);
  }

  public static void getComment(
      String projectId, String locationId, String orderId, String commentId) throws Exception {
    // Initialize the client that manages hardware orders and comments.
    try (GDCHardwareManagementClient client = GDCHardwareManagementClient.create()) {
      String name = CommentName.of(projectId, locationId, orderId, commentId).toString();

      Comment comment = client.getComment(name);

      System.out.println("Retrieved comment: " + comment.getName());
      System.out.println("Author: " + comment.getAuthor());
      System.out.println("Text: " + comment.getText());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: GetComment request failed for comment %s on order %s in project %s and location %s: %s",
              commentId, orderId, projectId, locationId, e.getMessage()));
    }
  }
}
// [END gdchardwaremanagement_v1alpha_gdchardwaremanagement_comment_get]