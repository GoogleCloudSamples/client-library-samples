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

package com.google.cloud.storage.v2;

// [START storage_v2_storagecontrol_view_object_full_context]
import com.google.storage.control.v2.ObjectFullContext;
import com.google.storage.control.v2.StorageControlClient;
import com.google.storage.control.v2.ViewObjectFullContextRequest;
import java.io.IOException;

public class ViewObjectFullContext {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String bucketId = "example-bucket-id";
    String objectId = "example-object-id";
    String contextKey = "example-context-key";
    viewObjectFullContext(projectId, bucketId, objectId, contextKey);
  }

  /** Retrieves the full context of a Cloud Storage object for a given context key. */
  public static void viewObjectFullContext(
      String projectId, String bucketId, String objectId, String contextKey) throws IOException {
    try (StorageControlClient client = StorageControlClient.create()) {
      String name =
          String.format("projects/_/buckets/%s/objects/%s", bucketId, objectId);

      ViewObjectFullContextRequest request =
          ViewObjectFullContextRequest.newBuilder()
              .setName(name)
              .setContextKey(contextKey)
              .build();

      ObjectFullContext response = client.viewObjectFullContext(request);
      System.out.println("Context key: " + response.getKey());
      System.out.println("Context type: " + response.getType());
      System.out.println("Context value: " + response.getValue());
      if (response.hasCreateTime()) {
        System.out.println("Creation date: " + response.getCreateTime());
      }
    }
  }
}
// [END storage_v2_storagecontrol_view_object_full_context]