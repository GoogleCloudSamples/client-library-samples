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

package com.google.cloud.networksecurity.v1;

// [START networksecurity_v1_sserealmservice_sacattachments_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.networksecurity.v1.SACAttachment;
import com.google.cloud.networksecurity.v1.SSERealmServiceClient;

public class ListSacAttachments {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    listSacAttachments(projectId, locationId);
  }

  public static void listSacAttachments(String projectId, String locationId) throws Exception {
    try (SSERealmServiceClient client = SSERealmServiceClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      for (SACAttachment sacAttachment : client.listSACAttachments(parent).iterateAll()) {
        System.out.println("SAC Attachment: " + sacAttachment.getName());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListSACAttachments request failed for project "
              + projectId
              + " in location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END networksecurity_v1_sserealmservice_sacattachments_list]