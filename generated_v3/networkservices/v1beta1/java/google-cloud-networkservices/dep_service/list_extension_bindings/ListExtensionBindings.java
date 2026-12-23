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

package com.google.cloud.networkservices.v1beta1;

// [START networkservices_v1beta1_depservice_extensionbindings_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.networkservices.v1beta1.DepServiceClient;
import com.google.cloud.networkservices.v1beta1.ExtensionBinding;
import java.io.IOException;

public class ListExtensionBindings {

  public static void main(String[] args) throws Exception {
    // Specify the Google Cloud project ID and region or "global".
    String projectId = "example-project-id";
    String locationId = "global";
    listExtensionBindings(projectId, locationId);
  }

  public static void listExtensionBindings(String projectId, String locationId) throws Exception {
    try (DepServiceClient client = DepServiceClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      for (ExtensionBinding extensionBinding : client.listExtensionBindings(parent).iterateAll()) {
        System.out.println("Extension binding name: " + extensionBinding.getName());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListExtensionBindings request failed for location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END networkservices_v1beta1_depservice_extensionbindings_list]