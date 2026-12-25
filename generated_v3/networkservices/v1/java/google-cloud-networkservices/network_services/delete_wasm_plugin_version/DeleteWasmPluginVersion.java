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

package com.google.cloud.networkservices.v1;

// [START networkservices_v1_networkservices_wasmpluginversion_delete]
import com.google.cloud.networkservices.v1.NetworkServicesClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class DeleteWasmPluginVersion {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String wasmPluginId = "example-wasm-plugin-id";
    // WasmPlugin and WasmPluginVersion resources are supported in the global location.
    String locationId = "global";
    String wasmPluginVersionId = "example-wasm-plugin-version-id";
    deleteWasmPluginVersion(projectId, wasmPluginId, locationId, wasmPluginVersionId);
  }

  public static void deleteWasmPluginVersion(
      String projectId, String wasmPluginId, String locationId, String wasmPluginVersionId)
      throws Exception {
    try (NetworkServicesClient client = NetworkServicesClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/wasmPlugins/%s/versions/%s",
              projectId, locationId, wasmPluginId, wasmPluginVersionId);

      // DeleteWasmPluginVersion is a long-running operation; wait for it to complete.
      client.deleteWasmPluginVersionAsync(name).get(5, TimeUnit.MINUTES);
      System.out.println("Deleted Wasm plugin version: " + name);
    }
  }
}
// [END networkservices_v1_networkservices_wasmpluginversion_delete]