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

// [START networkservices_v1beta1_depservice_extensionbinding_create]
import com.google.cloud.networkservices.v1beta1.DepServiceClient;
import com.google.cloud.networkservices.v1beta1.DepServiceSettings;
import com.google.cloud.networkservices.v1beta1.ExtensionBinding;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class CreateExtensionBinding {

  public static void main(String[] args)
      throws IOException, ExecutionException, InterruptedException, TimeoutException {
    String projectId = "example-project-id";
    String locationId = "global";
    String extensionBindingId = "example-extension-binding-id";
    String projectNumber = "000000000000";
    createExtensionBinding(projectId, locationId, extensionBindingId, projectNumber);
  }

  /** Creates an ExtensionBinding resource in the specified project and location. */
  public static void createExtensionBinding(
      String projectId, String locationId, String extensionBindingId, String projectNumber)
      throws IOException, ExecutionException, InterruptedException, TimeoutException {
    try (DepServiceClient client =
        DepServiceClient.create(DepServiceSettings.newHttpJsonBuilder().build())) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      String producerExtension =
          "global".equals(locationId)
              ? "modelarmor.googleapis.com"
              : String.format("modelarmor.%s.rep.googleapis.com", locationId);
      ExtensionBinding extensionBinding =
          ExtensionBinding.newBuilder()
              .setProducerExtension(producerExtension)
              .setTarget(
                  ExtensionBinding.Target.newBuilder()
                      .setScope(
                          ExtensionBinding.Target.Scope.newBuilder()
                              .setParent(String.format("projects/%s", projectNumber))
                              .addResourceTypes(
                                  ExtensionBinding.Target.Scope.ResourceType.AI_APPLICATION)
                              .build())
                      .build())
              .build();

      // Extension binding creation is a long-running operation that requires waiting for completion.
      ExtensionBinding response =
          client
              .createExtensionBindingAsync(parent, extensionBinding, extensionBindingId)
              .get(5, TimeUnit.MINUTES);

      System.out.println("Created ExtensionBinding: " + response.getName());
      System.out.println("Create Time: " + response.getCreateTime().getSeconds());
      System.out.println("Producer Extension: " + response.getProducerExtension());
    }
  }
}
// [END networkservices_v1beta1_depservice_extensionbinding_create]